.class public LJ4/q2;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/q2$b;,
        LJ4/q2$e;,
        LJ4/q2$a;,
        LJ4/q2$d;,
        LJ4/q2$c;,
        LJ4/q2$f;
    }
.end annotation


# static fields
.field public static final b:Ljava/lang/Object;

.field public static final c:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "LJ4/q2;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:LJ4/G2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJ4/q2;->b:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v0, Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LJ4/q2;->c:Ljava/util/HashMap;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lz3/F;Landroid/app/PendingIntent;LUf/l0;LUf/l0;LUf/l0;LJ4/q2$b;Landroid/os/Bundle;Landroid/os/Bundle;LC3/g;ZZ)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p2

    .line 4
    .line 5
    const-string v1, "Session ID must be unique. ID="

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v2, LJ4/q2;->b:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter v2

    .line 13
    :try_start_0
    sget-object v3, LJ4/q2;->c:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    if-nez v5, :cond_0

    .line 20
    .line 21
    invoke-virtual {v3, v4, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    move-object v2, v0

    .line 26
    check-cast v2, LJ4/A1$b;

    .line 27
    .line 28
    new-instance v1, LJ4/b2;

    .line 29
    .line 30
    move-object/from16 v10, p8

    .line 31
    .line 32
    check-cast v10, LJ4/A1$b$b;

    .line 33
    .line 34
    move-object/from16 v3, p1

    .line 35
    .line 36
    move-object/from16 v5, p3

    .line 37
    .line 38
    move-object/from16 v6, p4

    .line 39
    .line 40
    move-object/from16 v7, p5

    .line 41
    .line 42
    move-object/from16 v8, p6

    .line 43
    .line 44
    move-object/from16 v9, p7

    .line 45
    .line 46
    move-object/from16 v11, p9

    .line 47
    .line 48
    move-object/from16 v12, p10

    .line 49
    .line 50
    move-object/from16 v13, p11

    .line 51
    .line 52
    move/from16 v14, p12

    .line 53
    .line 54
    move/from16 v15, p13

    .line 55
    .line 56
    invoke-direct/range {v1 .. v15}, LJ4/b2;-><init>(LJ4/A1$b;Landroid/content/Context;Ljava/lang/String;Lz3/F;Landroid/app/PendingIntent;LUf/l0;LUf/l0;LUf/l0;LJ4/A1$b$b;Landroid/os/Bundle;Landroid/os/Bundle;LC3/g;ZZ)V

    .line 57
    .line 58
    .line 59
    iput-object v1, v0, LJ4/q2;->a:LJ4/G2;

    .line 60
    .line 61
    return-void

    .line 62
    :catchall_0
    move-exception v0

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    :try_start_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 65
    .line 66
    new-instance v3, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw v0

    .line 82
    :goto_0
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 83
    throw v0
.end method


# virtual methods
.method public final a(LJ4/r4;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget v0, p1, LJ4/r4;->a:I

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    const-string v1, "command must be a custom command"

    .line 12
    .line 13
    invoke-static {v1, v0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LJ4/q2;->a:LJ4/G2;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    new-instance v0, LJ4/J0;

    .line 22
    .line 23
    invoke-direct {v0, p1, p2}, LJ4/J0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, LJ4/G2;->g(LJ4/G2$e;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public b()LJ4/G2;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/q2;->a:LJ4/G2;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Lz3/F;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/q2;->a:LJ4/G2;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/G2;->t:LJ4/n4;

    .line 4
    .line 5
    iget-object p0, p0, Lz3/s;->a:Lz3/F;

    .line 6
    .line 7
    return-object p0
.end method

.method public final d(LJ4/q2$e;LJ4/s4;Lz3/F$a;)V
    .locals 4

    .line 1
    const-string v0, "sessionCommands must not be null"

    .line 2
    .line 3
    invoke-static {p2, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ4/q2;->a:LJ4/G2;

    .line 7
    .line 8
    iget-object v0, p0, LJ4/G2;->g:LJ4/i4;

    .line 9
    .line 10
    iget-object v1, v0, LJ4/i4;->h:LJ4/k;

    .line 11
    .line 12
    invoke-virtual {v1, p1}, LJ4/k;->k(LJ4/q2$e;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, LJ4/G2;->h:LJ4/a3;

    .line 17
    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    invoke-virtual {p0, p1}, LJ4/G2;->o(LJ4/q2$e;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    iget-object v0, v0, LJ4/i4;->h:LJ4/k;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v2, p2, p3}, LJ4/a3;->J(LJ4/s4;Lz3/F$a;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, LJ4/G2;->k()LJ4/q2$e;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    iget v3, v1, LJ4/q2$e;->b:I

    .line 38
    .line 39
    if-nez v3, :cond_0

    .line 40
    .line 41
    iget-object v2, v2, LJ4/a3;->e:LJ4/k;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move-object v2, v0

    .line 45
    :goto_0
    invoke-virtual {v2, v1, p2, p3}, LJ4/k;->p(LJ4/q2$e;LJ4/s4;Lz3/F$a;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    invoke-virtual {v0, p1, p2, p3}, LJ4/k;->p(LJ4/q2$e;LJ4/s4;Lz3/F$a;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p1}, LJ4/k;->e(LJ4/q2$e;)Lz3/F$a;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    if-eqz p3, :cond_3

    .line 56
    .line 57
    new-instance v0, LJ4/x2;

    .line 58
    .line 59
    invoke-direct {v0, p2, p3}, LJ4/x2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, p1, v0}, LJ4/G2;->f(LJ4/q2$e;LJ4/G2$e;)V

    .line 63
    .line 64
    .line 65
    iget-object p0, p0, LJ4/G2;->c:LJ4/G2$c;

    .line 66
    .line 67
    const/4 p1, 0x0

    .line 68
    invoke-virtual {p0, p1, p1}, LJ4/G2$c;->a(ZZ)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_2
    iget p0, p1, LJ4/q2$e;->b:I

    .line 73
    .line 74
    if-nez p0, :cond_3

    .line 75
    .line 76
    iget-object p0, v2, LJ4/a3;->e:LJ4/k;

    .line 77
    .line 78
    invoke-virtual {p0, p1, p2, p3}, LJ4/k;->p(LJ4/q2$e;LJ4/s4;Lz3/F$a;)V

    .line 79
    .line 80
    .line 81
    :cond_3
    return-void
.end method

.method public final e(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LJ4/q2;->a:LJ4/G2;

    .line 7
    .line 8
    iput-object v0, p0, LJ4/G2;->D:Landroid/os/Bundle;

    .line 9
    .line 10
    new-instance p1, LJ4/G0;

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    invoke-direct {p1, v0, v1}, LJ4/G0;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, LJ4/G2;->g(LJ4/G2$e;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
