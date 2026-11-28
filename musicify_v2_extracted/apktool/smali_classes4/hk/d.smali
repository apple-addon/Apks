.class public final Lhk/d;
.super Lde/f;
.source "MusicApp"


# instance fields
.field public final b:Lik/c;

.field public final synthetic c:Lhk/e;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lhk/e;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lde/f;-><init>(I)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lhk/d;->c:Lhk/e;

    .line 7
    .line 8
    iput-object p2, p0, Lhk/d;->d:Ljava/lang/String;

    .line 9
    .line 10
    iget-object p1, p1, Lhk/e;->b:Lgk/c;

    .line 11
    .line 12
    iget-object p1, p1, Lgk/c;->b:Lik/c;

    .line 13
    .line 14
    iput-object p1, p0, Lhk/d;->b:Lik/c;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final T(J)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->toUnsignedString(J)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lhk/d;->h1(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final a()Lde/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lhk/d;->b:Lik/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f0(S)V
    .locals 1

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lhk/d;->h1(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final h1(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "s"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lgk/t;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, p1, v2, v1}, Lgk/t;-><init>(Ljava/io/Serializable;ZLdk/e;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lhk/d;->c:Lhk/e;

    .line 14
    .line 15
    iget-object p0, p0, Lhk/d;->d:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p1, v0, p0}, Lhk/e;->F(Lgk/l;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final w(B)V
    .locals 0

    .line 1
    and-int/lit16 p1, p1, 0xff

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lhk/d;->h1(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final x0(I)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->toUnsignedString(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lhk/d;->h1(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
