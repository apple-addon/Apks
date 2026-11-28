.class public final LBd/q;
.super Lud/p;
.source "MusicApp"


# instance fields
.field public final b:Lud/E;

.field public final c:Lod/q;

.field public final d:Lod/r;

.field public final e:Lhd/p$b;


# direct methods
.method public constructor <init>(Lod/a;Lud/E;Lod/r;Lod/q;Lhd/p$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lud/p;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LBd/q;->b:Lud/E;

    .line 5
    .line 6
    iput-object p3, p0, LBd/q;->d:Lod/r;

    .line 7
    .line 8
    if-nez p4, :cond_0

    .line 9
    .line 10
    sget-object p4, Lod/q;->j:Lod/q;

    .line 11
    .line 12
    :cond_0
    iput-object p4, p0, LBd/q;->c:Lod/q;

    .line 13
    .line 14
    iput-object p5, p0, LBd/q;->e:Lhd/p$b;

    .line 15
    .line 16
    return-void
.end method

.method public static z(Lqd/f;Lud/E;Lod/r;Lod/q;Lhd/p$a;)LBd/q;
    .locals 7

    .line 1
    if-eqz p4, :cond_2

    .line 2
    .line 3
    sget-object v0, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 4
    .line 5
    if-ne p4, v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    sget-object v1, Lhd/p$b;->e:Lhd/p$b;

    .line 9
    .line 10
    if-eq p4, v0, :cond_1

    .line 11
    .line 12
    new-instance v0, Lhd/p$b;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, p4, v1, v1, v1}, Lhd/p$b;-><init>(Lhd/p$a;Lhd/p$a;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    sget-object v0, Lhd/p$b;->e:Lhd/p$b;

    .line 20
    .line 21
    :goto_0
    move-object v6, v0

    .line 22
    goto :goto_2

    .line 23
    :cond_2
    :goto_1
    sget-object v0, Lud/p;->a:Lhd/p$b;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :goto_2
    new-instance v1, LBd/q;

    .line 27
    .line 28
    invoke-virtual {p0}, Lqd/f;->c()Lod/a;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    move-object v3, p1

    .line 33
    move-object v4, p2

    .line 34
    move-object v5, p3

    .line 35
    invoke-direct/range {v1 .. v6}, LBd/q;-><init>(Lod/a;Lud/E;Lod/r;Lod/q;Lhd/p$b;)V

    .line 36
    .line 37
    .line 38
    return-object v1
.end method


# virtual methods
.method public final e()Lhd/p$b;
    .locals 0

    .line 1
    iget-object p0, p0, LBd/q;->e:Lhd/p$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()Lud/k;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final q()Lud/e;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final r()Lud/h;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final s()Lod/q;
    .locals 0

    .line 1
    iget-object p0, p0, LBd/q;->c:Lod/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public final t()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LBd/q;->d:Lod/r;

    .line 2
    .line 3
    iget-object p0, p0, Lod/r;->a:Ljava/lang/String;

    .line 4
    .line 5
    return-object p0
.end method

.method public final u()Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LBd/q;->b:Lud/E;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const-class p0, Ljava/lang/Object;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-object p0, p0, Lud/E;->e:Lod/g;

    .line 9
    .line 10
    iget-object p0, p0, Lod/g;->b:Ljava/lang/Class;

    .line 11
    .line 12
    return-object p0
.end method

.method public final v()Lud/h;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final w()V
    .locals 0

    .line 1
    return-void
.end method

.method public final x()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
