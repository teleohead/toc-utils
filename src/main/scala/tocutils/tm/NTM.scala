package tocutils.tm

class NTM(
           val states:       Set[State],
           val tapeAlphabet: Set[Symbol],
           val transitions:  Set[NTransition],
           val startState:   State,
           val acceptState:  State,
           val rejectState:  State
         ):

    require(states.contains(startState),  "startState must be in states")
    require(states.contains(acceptState), "acceptState must be in states")
    require(states.contains(rejectState), "rejectState must be in states")
    require(tapeAlphabet.contains(BLANK), "tapeAlphabet must contain BLANK")

    def step(c: Config): Set[Config] = {
        val symbol = c.v.headOption.getOrElse(BLANK)
        transitions.flatMap { delta =>
            if delta.isDefinedAt(c.q, symbol) then
                delta(c.q, symbol).map { (newState, writeSymbol, dir) =>
                    val newV = writeSymbol +: c.v.drop(1)
                    dir match
                        case Direction.R => Config(writeSymbol +: c.u, newState, if c.v.drop(1).isEmpty then Vector(BLANK) else c.v.drop(1))
                        case Direction.L => Config(c.u.drop(1), newState, c.u.headOption.getOrElse(BLANK) +: newV)
                }
            else Set.empty
        }
    }

    def isAccepting(c: Config): Boolean = c.q == acceptState
    def isRejecting(c: Config): Boolean = c.q == rejectState
    def isHalted(c: Config): Boolean = isAccepting(c) || isRejecting(c)