package tocutils.tm

type State = String
type Symbol = Char
type Tape = Vector[Symbol]

val BLANK: Symbol = '_'

case class Config(
    u: Vector[Symbol],
    q: State,
    v: Vector[Symbol]
)

enum Direction:
    case L, R

type Transition = PartialFunction[(State, Symbol), (State, Symbol, Direction)]
type NTransition = PartialFunction[(State, Symbol), Set[(State, Symbol, Direction)]]