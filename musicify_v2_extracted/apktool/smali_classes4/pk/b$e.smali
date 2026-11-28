.class public final Lpk/b$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lwk/G;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lpk/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation


# instance fields
.field public final a:Lwk/o;

.field public b:Z

.field public final synthetic c:Lpk/b;


# direct methods
.method public constructor <init>(Lpk/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpk/b$e;->c:Lpk/b;

    .line 5
    .line 6
    new-instance v0, Lwk/o;

    .line 7
    .line 8
    iget-object p1, p1, Lpk/b;->d:Lwk/B;

    .line 9
    .line 10
    iget-object p1, p1, Lwk/B;->a:Lwk/G;

    .line 11
    .line 12
    invoke-interface {p1}, Lwk/G;->q()Lwk/J;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-direct {v0, p1}, Lwk/o;-><init>(Lwk/J;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lpk/b$e;->a:Lwk/o;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a0(Lwk/f;J)V
    .locals 7

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lpk/b$e;->b:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-wide v1, p1, Lwk/f;->b:J

    .line 11
    .line 12
    const-wide/16 v3, 0x0

    .line 13
    .line 14
    move-wide v5, p2

    .line 15
    invoke-static/range {v1 .. v6}, Lkk/b;->c(JJJ)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lpk/b$e;->c:Lpk/b;

    .line 19
    .line 20
    iget-object p0, p0, Lpk/b;->d:Lwk/B;

    .line 21
    .line 22
    invoke-virtual {p0, p1, v5, v6}, Lwk/B;->a0(Lwk/f;J)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p1, "closed"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0
.end method

.method public final close()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lpk/b$e;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lpk/b$e;->b:Z

    .line 8
    .line 9
    iget-object v0, p0, Lpk/b$e;->c:Lpk/b;

    .line 10
    .line 11
    iget-object p0, p0, Lpk/b$e;->a:Lwk/o;

    .line 12
    .line 13
    invoke-static {v0, p0}, Lpk/b;->i(Lpk/b;Lwk/o;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x3

    .line 17
    iput p0, v0, Lpk/b;->e:I

    .line 18
    .line 19
    return-void
.end method

.method public final flush()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lpk/b$e;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object p0, p0, Lpk/b$e;->c:Lpk/b;

    .line 7
    .line 8
    iget-object p0, p0, Lpk/b;->d:Lwk/B;

    .line 9
    .line 10
    invoke-virtual {p0}, Lwk/B;->flush()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final q()Lwk/J;
    .locals 0

    .line 1
    iget-object p0, p0, Lpk/b$e;->a:Lwk/o;

    .line 2
    .line 3
    return-object p0
.end method
