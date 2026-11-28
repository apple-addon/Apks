.class public abstract LEi/p;
.super LEi/r;
.source "MusicApp"


# instance fields
.field public final a:LEi/q0;


# direct methods
.method public constructor <init>(LEi/q0;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LEi/r;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LEi/p;->a:LEi/q0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()LEi/q0;
    .locals 0

    .line 1
    iget-object p0, p0, LEi/p;->a:LEi/q0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LEi/p;->a:LEi/q0;

    .line 2
    .line 3
    invoke-virtual {p0}, LEi/q0;->s()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final d()LEi/r;
    .locals 0

    .line 1
    iget-object p0, p0, LEi/p;->a:LEi/q0;

    .line 2
    .line 3
    invoke-virtual {p0}, LEi/q0;->u()LEi/q0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, LEi/q;->g(LEi/q0;)LEi/r;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
