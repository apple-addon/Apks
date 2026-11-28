.class public final Lwk/o;
.super Lwk/J;
.source "MusicApp"


# instance fields
.field public e:Lwk/J;


# direct methods
.method public constructor <init>(Lwk/J;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lwk/J;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lwk/o;->e:Lwk/J;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lwk/J;
    .locals 0

    .line 1
    iget-object p0, p0, Lwk/o;->e:Lwk/J;

    .line 2
    .line 3
    invoke-virtual {p0}, Lwk/J;->a()Lwk/J;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final b()Lwk/J;
    .locals 0

    .line 1
    iget-object p0, p0, Lwk/o;->e:Lwk/J;

    .line 2
    .line 3
    invoke-virtual {p0}, Lwk/J;->b()Lwk/J;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final c()J
    .locals 2

    .line 1
    iget-object p0, p0, Lwk/o;->e:Lwk/J;

    .line 2
    .line 3
    invoke-virtual {p0}, Lwk/J;->c()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final d(J)Lwk/J;
    .locals 0

    .line 1
    iget-object p0, p0, Lwk/o;->e:Lwk/J;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lwk/J;->d(J)Lwk/J;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lwk/o;->e:Lwk/J;

    .line 2
    .line 3
    invoke-virtual {p0}, Lwk/J;->e()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final f()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lwk/o;->e:Lwk/J;

    .line 2
    .line 3
    invoke-virtual {p0}, Lwk/J;->f()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g(J)Lwk/J;
    .locals 2

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    const-string v1, "unit"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lwk/o;->e:Lwk/J;

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2}, Lwk/J;->g(J)Lwk/J;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method
