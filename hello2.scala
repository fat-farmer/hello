object Main {
    def main(args: Array[String]): Unit = {
        hello(args(0).toInt)
    }

    def hello(pelle: Int): Unit =
        println(s"hello world, and $pelle")
}