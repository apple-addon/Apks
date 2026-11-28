.class public final Lvj/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lvj/n;


# instance fields
.field public final c:Lvj/g$a;

.field public final d:Lvj/e;

.field public final e:Lgj/l;


# direct methods
.method public constructor <init>(Lvj/g$a;)V
    .locals 3

    .line 1
    sget-object v0, Lvj/e$a;->b:Lvj/e$a;

    .line 2
    .line 3
    const-string v1, "kotlinTypeRefiner"

    .line 4
    .line 5
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "kotlinTypePreparator"

    .line 9
    .line 10
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lvj/o;->c:Lvj/g$a;

    .line 17
    .line 18
    iput-object v0, p0, Lvj/o;->d:Lvj/e;

    .line 19
    .line 20
    new-instance v1, Lgj/l;

    .line 21
    .line 22
    sget-object v2, Lgj/l;->f:Lgj/l$a;

    .line 23
    .line 24
    invoke-direct {v1, v2, p1, v0}, Lgj/l;-><init>(Lvj/d$a;Lvj/g$a;Lvj/e$a;)V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, Lvj/o;->e:Lgj/l;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final a()Lgj/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lvj/o;->e:Lgj/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Lvj/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lvj/o;->c:Lvj/g$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c(Luj/z;Luj/z;)Z
    .locals 3

    .line 1
    const-string v0, "a"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "b"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lvj/o;->d:Lvj/e;

    .line 12
    .line 13
    iget-object p0, p0, Lvj/o;->c:Lvj/g$a;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x6

    .line 17
    invoke-static {v1, v0, p0, v2}, Lvj/a;->a(ZLvj/e;Lvj/g$a;I)Luj/X;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p1}, Luj/z;->K0()Luj/o0;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p2}, Luj/z;->K0()Luj/o0;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-static {p0, p1, p2}, Luj/e;->e(Luj/X;Lxj/f;Lxj/f;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0
.end method

.method public final d(Luj/z;Luj/z;)Z
    .locals 3

    .line 1
    const-string v0, "subtype"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "supertype"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lvj/o;->d:Lvj/e;

    .line 12
    .line 13
    iget-object p0, p0, Lvj/o;->c:Lvj/g$a;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const/4 v2, 0x6

    .line 17
    invoke-static {v1, v0, p0, v2}, Lvj/a;->a(ZLvj/e;Lvj/g$a;I)Luj/X;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p1}, Luj/z;->K0()Luj/o0;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p2}, Luj/z;->K0()Luj/o0;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    sget-object v0, Luj/e;->a:Luj/e;

    .line 30
    .line 31
    invoke-static {v0, p0, p1, p2}, Luj/e;->i(Luj/e;Luj/X;Lxj/f;Lxj/f;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    return p0
.end method
