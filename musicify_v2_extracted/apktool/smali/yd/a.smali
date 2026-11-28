.class public final Lyd/a;
.super Lxd/n;
.source "MusicApp"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final V:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;LBd/q;LBd/a;Lod/g;)V
    .locals 11

    .line 1
    iget-object v0, p2, LBd/q;->e:Lhd/p$b;

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    :cond_0
    :goto_0
    move v8, v2

    .line 7
    goto :goto_1

    .line 8
    :cond_1
    sget-object v3, Lhd/p$a;->ALWAYS:Lhd/p$a;

    .line 9
    .line 10
    iget-object v4, v0, Lhd/p$b;->a:Lhd/p$a;

    .line 11
    .line 12
    if-eq v4, v3, :cond_0

    .line 13
    .line 14
    sget-object v3, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 15
    .line 16
    if-eq v4, v3, :cond_0

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    goto :goto_0

    .line 20
    :goto_1
    if-nez v0, :cond_2

    .line 21
    .line 22
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 23
    .line 24
    :goto_2
    move-object v9, v0

    .line 25
    goto :goto_4

    .line 26
    :cond_2
    sget-object v2, Lhd/p$a;->ALWAYS:Lhd/p$a;

    .line 27
    .line 28
    iget-object v0, v0, Lhd/p$b;->a:Lhd/p$a;

    .line 29
    .line 30
    if-eq v0, v2, :cond_4

    .line 31
    .line 32
    sget-object v2, Lhd/p$a;->NON_NULL:Lhd/p$a;

    .line 33
    .line 34
    if-eq v0, v2, :cond_4

    .line 35
    .line 36
    sget-object v2, Lhd/p$a;->USE_DEFAULTS:Lhd/p$a;

    .line 37
    .line 38
    if-ne v0, v2, :cond_3

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_3
    sget-object v0, Lxd/c;->U:Lhd/p$a;

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_4
    :goto_3
    const/4 v0, 0x0

    .line 45
    goto :goto_2

    .line 46
    :goto_4
    const/4 v5, 0x0

    .line 47
    const/4 v6, 0x0

    .line 48
    iget-object v2, p2, LBd/q;->b:Lud/E;

    .line 49
    .line 50
    const/4 v7, 0x0

    .line 51
    const/4 v10, 0x0

    .line 52
    move-object v0, p0

    .line 53
    move-object v1, p2

    .line 54
    move-object v3, p3

    .line 55
    move-object v4, p4

    .line 56
    invoke-direct/range {v0 .. v10}, Lxd/c;-><init>(Lud/p;Lud/g;LBd/a;Lod/g;Lod/l;Lvd/d;Lod/g;ZLjava/lang/Object;[Ljava/lang/Class;)V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lyd/a;->V:Ljava/lang/String;

    .line 60
    .line 61
    return-void
.end method


# virtual methods
.method public final l(Lod/w;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p1, Lod/w;->d:Lqd/e$a;

    .line 2
    .line 3
    iget-object p1, p1, Lqd/e$a;->b:Ljava/util/HashMap;

    .line 4
    .line 5
    iget-object p0, p0, Lyd/a;->V:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    sget-object p0, Lqd/e$a;->d:Ljava/lang/Object;

    .line 16
    .line 17
    if-ne p1, p0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    return-object p0

    .line 21
    :cond_0
    return-object p1

    .line 22
    :cond_1
    sget-object p1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 23
    .line 24
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public final m()Lxd/n;
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v0, "Should not be called on this type"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method
