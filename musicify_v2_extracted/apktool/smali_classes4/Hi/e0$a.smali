.class public final LHi/e0$a;
.super LHi/e0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LHi/e0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final x:Lai/t;


# direct methods
.method public constructor <init>(LEi/v;LEi/n0;ILFi/g;Ldj/f;Luj/z;ZZZLuj/z;LEi/b0;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p11}, LHi/e0;-><init>(LEi/a;LEi/n0;ILFi/g;Ldj/f;Luj/z;ZZZLuj/z;LEi/b0;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p12}, Lai/l;->b(Loi/a;)Lai/t;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LHi/e0$a;->x:Lai/t;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final r0(LCi/e;Ldj/f;I)LEi/n0;
    .locals 13

    .line 1
    new-instance v0, LHi/e0$a;

    .line 2
    .line 3
    invoke-virtual {p0}, LCk/b0;->getAnnotations()LFi/g;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    const-string v1, "<get-annotations>(...)"

    .line 8
    .line 9
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, LHi/f0;->getType()Luj/z;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    const-string v1, "getType(...)"

    .line 17
    .line 18
    invoke-static {v6, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LHi/e0;->z0()Z

    .line 22
    .line 23
    .line 24
    move-result v7

    .line 25
    sget-object v11, LEi/b0;->a:LEi/b0$a;

    .line 26
    .line 27
    new-instance v12, LHi/d0;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-direct {v12, p0, v1}, LHi/d0;-><init>(Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    iget-boolean v9, p0, LHi/e0;->j:Z

    .line 34
    .line 35
    iget-object v10, p0, LHi/e0;->k:Luj/z;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    iget-boolean v8, p0, LHi/e0;->h:Z

    .line 39
    .line 40
    move-object v1, p1

    .line 41
    move-object v5, p2

    .line 42
    move/from16 v3, p3

    .line 43
    .line 44
    invoke-direct/range {v0 .. v12}, LHi/e0$a;-><init>(LEi/v;LEi/n0;ILFi/g;Ldj/f;Luj/z;ZZZLuj/z;LEi/b0;Loi/a;)V

    .line 45
    .line 46
    .line 47
    return-object v0
.end method
