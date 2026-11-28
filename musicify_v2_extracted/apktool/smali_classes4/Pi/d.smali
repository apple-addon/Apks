.class public final LPi/d;
.super LPi/f;
.source "MusicApp"


# instance fields
.field public final e0:LEi/a0;

.field public final f0:LEi/a0;

.field public final g0:LEi/U;


# direct methods
.method public constructor <init>(LEi/e;LEi/a0;LEi/a0;LEi/U;)V
    .locals 13

    .line 1
    move-object/from16 v12, p3

    .line 2
    .line 3
    const-string v0, "ownerDescriptor"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v2, LFi/g$a;->a:LFi/g$a$a;

    .line 9
    .line 10
    invoke-interface {p2}, LEi/A;->p()LEi/B;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    invoke-interface {p2}, LEi/A;->getVisibility()LEi/r;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    if-eqz v12, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    :goto_0
    move v5, v0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    goto :goto_0

    .line 25
    :goto_1
    invoke-interface/range {p4 .. p4}, LEi/k;->getName()Ldj/f;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    invoke-interface {p2}, LEi/n;->h()LEi/b0;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    sget-object v9, LEi/b$a;->DECLARATION:LEi/b$a;

    .line 34
    .line 35
    const/4 v11, 0x0

    .line 36
    const/4 v8, 0x0

    .line 37
    const/4 v10, 0x0

    .line 38
    move-object v0, p0

    .line 39
    move-object v1, p1

    .line 40
    invoke-direct/range {v0 .. v11}, LPi/f;-><init>(LEi/k;LFi/g;LEi/B;LEi/r;ZLdj/f;LEi/b0;LEi/U;LEi/b$a;ZLkotlin/Pair;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, LPi/d;->e0:LEi/a0;

    .line 44
    .line 45
    iput-object v12, p0, LPi/d;->f0:LEi/a0;

    .line 46
    .line 47
    move-object/from16 v1, p4

    .line 48
    .line 49
    iput-object v1, p0, LPi/d;->g0:LEi/U;

    .line 50
    .line 51
    return-void
.end method
