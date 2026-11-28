.class public LJ4/o1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/B$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/o1$d;,
        LJ4/o1$c;,
        LJ4/o1$b;,
        LJ4/o1$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LJ4/B;

.field public final c:LJ4/w4;

.field public final d:LC3/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC3/w<",
            "Lz3/F$c;",
            ">;"
        }
    .end annotation
.end field

.field public final e:LJ4/o1$b;

.field public final f:LJ4/e;

.field public final g:Landroid/os/Bundle;

.field public final h:J

.field public i:LK4/x;

.field public j:LK4/d;

.field public k:Z

.field public l:Z

.field public m:LJ4/o1$d;

.field public n:LJ4/o1$d;

.field public o:Z

.field public p:LJ4/o1$c;

.field public q:J

.field public r:J

.field public s:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;LJ4/B;LJ4/w4;Landroid/os/Bundle;Landroid/os/Looper;LJ4/e;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LJ4/o1$d;

    .line 5
    .line 6
    invoke-direct {v0}, LJ4/o1$d;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LJ4/o1;->m:LJ4/o1$d;

    .line 10
    .line 11
    new-instance v0, LJ4/o1$d;

    .line 12
    .line 13
    invoke-direct {v0}, LJ4/o1$d;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LJ4/o1;->n:LJ4/o1$d;

    .line 17
    .line 18
    new-instance v0, LJ4/o1$c;

    .line 19
    .line 20
    invoke-direct {v0}, LJ4/o1$c;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 24
    .line 25
    new-instance v0, LC3/w;

    .line 26
    .line 27
    sget-object v1, LC3/j;->a:LC3/Q;

    .line 28
    .line 29
    new-instance v2, LC2/e;

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    invoke-direct {v2, p0, v3}, LC2/e;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    invoke-direct {v0, p5, v1, v2}, LC3/w;-><init>(Landroid/os/Looper;LC3/Q;LC3/w$b;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, LJ4/o1;->d:LC3/w;

    .line 39
    .line 40
    iput-object p1, p0, LJ4/o1;->a:Landroid/content/Context;

    .line 41
    .line 42
    iput-object p2, p0, LJ4/o1;->b:LJ4/B;

    .line 43
    .line 44
    new-instance p1, LJ4/o1$b;

    .line 45
    .line 46
    invoke-direct {p1, p0, p5}, LJ4/o1$b;-><init>(LJ4/o1;Landroid/os/Looper;)V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, LJ4/o1;->e:LJ4/o1$b;

    .line 50
    .line 51
    iput-object p3, p0, LJ4/o1;->c:LJ4/w4;

    .line 52
    .line 53
    iput-object p4, p0, LJ4/o1;->g:Landroid/os/Bundle;

    .line 54
    .line 55
    iput-object p6, p0, LJ4/o1;->f:LJ4/e;

    .line 56
    .line 57
    const-wide/16 p1, 0x64

    .line 58
    .line 59
    iput-wide p1, p0, LJ4/o1;->h:J

    .line 60
    .line 61
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    iput-wide p1, p0, LJ4/o1;->q:J

    .line 67
    .line 68
    iput-wide p1, p0, LJ4/o1;->r:J

    .line 69
    .line 70
    sget-object p0, LUf/l0;->e:LUf/l0;

    .line 71
    .line 72
    return-void
.end method

.method public static d(LJ4/o1$c;)Z
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 2
    .line 3
    iget v1, v0, LJ4/m4;->A:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eq v1, v2, :cond_1

    .line 7
    .line 8
    iget-object v0, v0, LJ4/m4;->j:Lz3/M;

    .line 9
    .line 10
    invoke-virtual {v0}, Lz3/M;->p()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, LJ4/o1$c;->c:Lz3/F$a;

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    invoke-virtual {v0, v1}, Lz3/F$a;->a(I)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 26
    .line 27
    iget-boolean p0, p0, LJ4/m4;->v:Z

    .line 28
    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    :cond_0
    return v2

    .line 32
    :cond_1
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public static e(Ljava/util/ArrayList;)Ljava/util/List;
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    sget-object v0, LJ4/k4;->a:LK4/g$b;

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    return-object v0
.end method

.method public static f(LK4/C;)LK4/C;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    iget v2, v0, LK4/C;->d:F

    .line 9
    .line 10
    cmpg-float v1, v2, v1

    .line 11
    .line 12
    if-gtz v1, :cond_2

    .line 13
    .line 14
    const-string v1, "Adjusting playback speed to 1.0f because negative playback speed isn\'t supported."

    .line 15
    .line 16
    invoke-static {v1}, LC3/x;->g(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance v15, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iget-object v1, v0, LK4/C;->j:Ljava/util/AbstractCollection;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v15, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    new-instance v2, LK4/C;

    .line 32
    .line 33
    iget-wide v3, v0, LK4/C;->k:J

    .line 34
    .line 35
    iget-object v1, v0, LK4/C;->l:Landroid/os/Bundle;

    .line 36
    .line 37
    move-wide/from16 v16, v3

    .line 38
    .line 39
    iget v3, v0, LK4/C;->a:I

    .line 40
    .line 41
    iget-wide v4, v0, LK4/C;->b:J

    .line 42
    .line 43
    iget-wide v6, v0, LK4/C;->c:J

    .line 44
    .line 45
    const/high16 v8, 0x3f800000    # 1.0f

    .line 46
    .line 47
    iget-wide v9, v0, LK4/C;->e:J

    .line 48
    .line 49
    iget v11, v0, LK4/C;->f:I

    .line 50
    .line 51
    iget-object v12, v0, LK4/C;->g:Ljava/lang/CharSequence;

    .line 52
    .line 53
    iget-wide v13, v0, LK4/C;->h:J

    .line 54
    .line 55
    move-object/from16 v18, v1

    .line 56
    .line 57
    invoke-direct/range {v2 .. v18}, LK4/C;-><init>(IJJFJILjava/lang/CharSequence;JLjava/util/ArrayList;JLandroid/os/Bundle;)V

    .line 58
    .line 59
    .line 60
    return-object v2

    .line 61
    :cond_2
    return-object v0
.end method

.method public static g(ILz3/w;JZ)Lz3/F$d;
    .locals 12

    .line 1
    new-instance v0, Lz3/F$d;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    move v10, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v10, v1

    .line 10
    :goto_0
    if-eqz p4, :cond_1

    .line 11
    .line 12
    move v11, v2

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    move v11, v1

    .line 15
    :goto_1
    const/4 v1, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    move v5, p0

    .line 18
    move-wide v8, p2

    .line 19
    move v2, p0

    .line 20
    move-object v3, p1

    .line 21
    move-wide v6, p2

    .line 22
    invoke-direct/range {v0 .. v11}, Lz3/F$d;-><init>(Ljava/lang/Object;ILz3/w;Ljava/lang/Object;IJJII)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method


# virtual methods
.method public final A()Lz3/Q;
    .locals 0

    .line 1
    sget-object p0, Lz3/Q;->b:Lz3/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public final B()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LJ4/o1;->l:Z

    .line 2
    .line 3
    return p0
.end method

.method public final C()LB3/c;
    .locals 0

    .line 1
    const-string p0, "Session doesn\'t support getting Cue"

    .line 2
    .line 3
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, LB3/c;->d:LB3/c;

    .line 7
    .line 8
    return-object p0
.end method

.method public final D(Z)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p1}, LJ4/o1;->o(IZ)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final E(Lz3/y;)V
    .locals 0

    .line 1
    const-string p0, "Session doesn\'t support setting playlist metadata"

    .line 2
    .line 3
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final F()V
    .locals 0

    .line 1
    const-string p0, "Session doesn\'t support muting the player"

    .line 2
    .line 3
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final G()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LJ4/o1;->q(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final H()Lz3/P;
    .locals 0

    .line 1
    sget-object p0, Lz3/P;->J:Lz3/P;

    .line 2
    .line 3
    return-object p0
.end method

.method public final I()V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 2
    .line 3
    invoke-virtual {p0}, LK4/x;->d()LK4/x$h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p0, p0, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/media/session/MediaController$TransportControls;->skipToNext()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final J()I
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-object v1, v0, LJ4/m4;->s:Lz3/o;

    .line 6
    .line 7
    iget v1, v1, Lz3/o;->a:I

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iget p0, v0, LJ4/m4;->t:I

    .line 13
    .line 14
    return p0

    .line 15
    :cond_0
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    if-eqz p0, :cond_2

    .line 19
    .line 20
    invoke-virtual {p0}, LK4/x;->b()LK4/x$d;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    sget-object v1, LJ4/t;->a:LUf/L;

    .line 25
    .line 26
    if-nez p0, :cond_1

    .line 27
    .line 28
    return v0

    .line 29
    :cond_1
    iget p0, p0, LK4/x$d;->e:I

    .line 30
    .line 31
    return p0

    .line 32
    :cond_2
    return v0
.end method

.method public final K()J
    .locals 2

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    return-wide v0
.end method

.method public final L()Lz3/F$a;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->c:Lz3/F$a;

    .line 4
    .line 5
    return-object p0
.end method

.method public final M(Lz3/P;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final N()J
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-wide v0, p0, LJ4/m4;->E:J

    .line 6
    .line 7
    return-wide v0
.end method

.method public final O()Lz3/W;
    .locals 0

    .line 1
    const-string p0, "Session doesn\'t support getting VideoSize"

    .line 2
    .line 3
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lz3/W;->d:Lz3/W;

    .line 7
    .line 8
    return-object p0
.end method

.method public final P(Lz3/w;I)V
    .locals 1

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    invoke-static {p1}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2, v0, p1}, LJ4/o1;->s(IILjava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final Q()Lz3/o;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/m4;->s:Lz3/o;

    .line 6
    .line 7
    return-object p0
.end method

.method public final R(II)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LJ4/o1;->Q()Lz3/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, v0, Lz3/o;->b:I

    .line 6
    .line 7
    if-gt v1, p1, :cond_1

    .line 8
    .line 9
    iget v0, v0, Lz3/o;->c:I

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    if-gt p1, v0, :cond_1

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, LJ4/o1;->d0()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    new-instance v1, LJ4/o1$c;

    .line 20
    .line 21
    iget-object v2, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 22
    .line 23
    iget-object v2, v2, LJ4/o1$c;->a:LJ4/m4;

    .line 24
    .line 25
    invoke-virtual {v2, p1, v0}, LJ4/m4;->c(IZ)LJ4/m4;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 30
    .line 31
    iget-object v3, v0, LJ4/o1$c;->b:LJ4/s4;

    .line 32
    .line 33
    iget-object v6, v0, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    iget-object v4, v0, LJ4/o1$c;->c:Lz3/F$a;

    .line 37
    .line 38
    iget-object v5, v0, LJ4/o1$c;->d:LUf/E;

    .line 39
    .line 40
    invoke-direct/range {v1 .. v7}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 41
    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-virtual {p0, v1, v0, v0}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 48
    .line 49
    iget-object p0, p0, LK4/x;->a:LK4/x$c;

    .line 50
    .line 51
    iget-object p0, p0, LK4/x$b;->a:Landroid/media/session/MediaController;

    .line 52
    .line 53
    invoke-virtual {p0, p1, p2}, Landroid/media/session/MediaController;->setVolumeTo(II)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final S(Lz3/w;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LJ4/o1;->r(Lz3/w;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final T(Ljava/util/List;IJ)V
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;IJ)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, LJ4/o1;->l()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    sget-object v1, LJ4/o4;->g:LJ4/o4;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    move-object/from16 v3, p1

    .line 17
    .line 18
    invoke-virtual {v1, v2, v3}, LJ4/o4;->q(ILjava/util/List;)LJ4/o4;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    cmp-long v4, p3, v4

    .line 28
    .line 29
    if-nez v4, :cond_1

    .line 30
    .line 31
    const-wide/16 v4, 0x0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move-wide/from16 v4, p3

    .line 35
    .line 36
    :goto_0
    iget-object v6, v0, LJ4/o1;->p:LJ4/o1$c;

    .line 37
    .line 38
    iget-object v6, v6, LJ4/o1$c;->a:LJ4/m4;

    .line 39
    .line 40
    invoke-interface/range {p1 .. p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Lz3/w;

    .line 45
    .line 46
    move/from16 v7, p2

    .line 47
    .line 48
    invoke-static {v7, v3, v4, v5, v2}, LJ4/o1;->g(ILz3/w;JZ)Lz3/F$d;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    new-instance v7, LJ4/u4;

    .line 53
    .line 54
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 55
    .line 56
    .line 57
    move-result-wide v10

    .line 58
    const-wide v19, -0x7fffffffffffffffL    # -4.9E-324

    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    const/4 v9, 0x0

    .line 64
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    const-wide/16 v14, 0x0

    .line 70
    .line 71
    const/16 v16, 0x0

    .line 72
    .line 73
    const-wide/16 v17, 0x0

    .line 74
    .line 75
    move-wide/from16 v21, v12

    .line 76
    .line 77
    move-wide/from16 v23, v14

    .line 78
    .line 79
    invoke-direct/range {v7 .. v24}, LJ4/u4;-><init>(Lz3/F$d;ZJJJIJJJJ)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v6, v1, v7, v2}, LJ4/m4;->n(Lz3/M;LJ4/u4;I)LJ4/m4;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    new-instance v8, LJ4/o1$c;

    .line 87
    .line 88
    iget-object v1, v0, LJ4/o1;->p:LJ4/o1$c;

    .line 89
    .line 90
    iget-object v10, v1, LJ4/o1$c;->b:LJ4/s4;

    .line 91
    .line 92
    iget-object v13, v1, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 93
    .line 94
    const/4 v14, 0x0

    .line 95
    iget-object v11, v1, LJ4/o1$c;->c:Lz3/F$a;

    .line 96
    .line 97
    iget-object v12, v1, LJ4/o1$c;->d:LUf/E;

    .line 98
    .line 99
    invoke-direct/range {v8 .. v14}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 100
    .line 101
    .line 102
    const/4 v1, 0x0

    .line 103
    invoke-virtual {v0, v8, v1, v1}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 104
    .line 105
    .line 106
    iget-object v1, v0, LJ4/o1;->p:LJ4/o1$c;

    .line 107
    .line 108
    invoke-static {v1}, LJ4/o1;->d(LJ4/o1$c;)Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    if-eqz v1, :cond_2

    .line 113
    .line 114
    invoke-virtual {v0}, LJ4/o1;->r0()V

    .line 115
    .line 116
    .line 117
    :cond_2
    return-void
.end method

.method public final U()J
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-wide v0, p0, LJ4/m4;->D:J

    .line 6
    .line 7
    return-wide v0
.end method

.method public final V(ILjava/util/List;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p1, :cond_0

    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    move v1, v0

    .line 7
    :goto_0
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_1
    iget-object v1, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 18
    .line 19
    iget-object v1, v1, LJ4/o1$c;->a:LJ4/m4;

    .line 20
    .line 21
    iget-object v1, v1, LJ4/m4;->j:Lz3/M;

    .line 22
    .line 23
    check-cast v1, LJ4/o4;

    .line 24
    .line 25
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p2, v0, v1, v2}, LJ4/o1;->T(Ljava/util/List;IJ)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    invoke-virtual {p0}, LJ4/o1;->getCurrentTimeline()Lz3/M;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Lz3/M;->o()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-virtual {v1, p1, p2}, LJ4/o4;->q(ILjava/util/List;)LJ4/o4;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p0}, LJ4/o1;->Z()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-ge v1, p1, :cond_3

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    add-int/2addr v1, v2

    .line 68
    :goto_1
    iget-object v2, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 69
    .line 70
    iget-object v2, v2, LJ4/o1$c;->a:LJ4/m4;

    .line 71
    .line 72
    invoke-virtual {v2, v0, v1}, LJ4/m4;->m(LJ4/o4;I)LJ4/m4;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    new-instance v3, LJ4/o1$c;

    .line 77
    .line 78
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 79
    .line 80
    iget-object v5, v0, LJ4/o1$c;->b:LJ4/s4;

    .line 81
    .line 82
    iget-object v8, v0, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 83
    .line 84
    const/4 v9, 0x0

    .line 85
    iget-object v6, v0, LJ4/o1$c;->c:Lz3/F$a;

    .line 86
    .line 87
    iget-object v7, v0, LJ4/o1$c;->d:LUf/E;

    .line 88
    .line 89
    invoke-direct/range {v3 .. v9}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 90
    .line 91
    .line 92
    const/4 v0, 0x0

    .line 93
    invoke-virtual {p0, v3, v0, v0}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 94
    .line 95
    .line 96
    iget-boolean v0, p0, LJ4/o1;->s:Z

    .line 97
    .line 98
    if-eqz v0, :cond_4

    .line 99
    .line 100
    invoke-virtual {p0, p1, p2}, LJ4/o1;->c(ILjava/util/List;)V

    .line 101
    .line 102
    .line 103
    :cond_4
    :goto_2
    return-void
.end method

.method public final W(Lz3/w;J)V
    .locals 1

    .line 1
    invoke-static {p1}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, p1, v0, p2, p3}, LJ4/o1;->T(Ljava/util/List;IJ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final X()Lz3/y;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/m4;->m:Lz3/y;

    .line 6
    .line 7
    return-object p0
.end method

.method public final Y(Lz3/F$c;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->d:LC3/w;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LC3/w;->a(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Z()I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/u4;->a:Lz3/F$d;

    .line 8
    .line 9
    iget p0, p0, Lz3/F$d;->b:I

    .line 10
    .line 11
    return p0
.end method

.method public final a()Lz3/D;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/m4;->a:Lz3/D;

    .line 6
    .line 7
    return-object p0
.end method

.method public final a0(II)V
    .locals 1

    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, LJ4/o1;->b0(III)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(Lz3/E;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LJ4/o1;->getPlaybackParameters()Lz3/E;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Lz3/E;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v1, LJ4/o1$c;

    .line 12
    .line 13
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 14
    .line 15
    iget-object v0, v0, LJ4/o1$c;->a:LJ4/m4;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, LJ4/m4;->e(Lz3/E;)LJ4/m4;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 22
    .line 23
    iget-object v3, v0, LJ4/o1$c;->b:LJ4/s4;

    .line 24
    .line 25
    iget-object v6, v0, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 26
    .line 27
    const/4 v7, 0x0

    .line 28
    iget-object v4, v0, LJ4/o1$c;->c:Lz3/F$a;

    .line 29
    .line 30
    iget-object v5, v0, LJ4/o1$c;->d:LUf/E;

    .line 31
    .line 32
    invoke-direct/range {v1 .. v7}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p0, v1, v0, v0}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 40
    .line 41
    invoke-virtual {p0}, LK4/x;->d()LK4/x$h;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    const/4 v0, 0x0

    .line 46
    iget p1, p1, Lz3/E;->a:F

    .line 47
    .line 48
    cmpl-float v0, p1, v0

    .line 49
    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    iget-object p0, p0, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Landroid/media/session/MediaController$TransportControls;->setPlaybackSpeed(F)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 59
    .line 60
    const-string p1, "speed must not be zero"

    .line 61
    .line 62
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0
.end method

.method public final b0(III)V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p1, :cond_0

    .line 3
    .line 4
    if-gt p1, p2, :cond_0

    .line 5
    .line 6
    if-ltz p3, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v1, v0

    .line 11
    :goto_0
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 15
    .line 16
    iget-object v1, v1, LJ4/o1$c;->a:LJ4/m4;

    .line 17
    .line 18
    iget-object v1, v1, LJ4/m4;->j:Lz3/M;

    .line 19
    .line 20
    check-cast v1, LJ4/o4;

    .line 21
    .line 22
    invoke-virtual {v1}, LJ4/o4;->o()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-static {p2, v2}, Ljava/lang/Math;->min(II)I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    sub-int v3, p2, p1

    .line 31
    .line 32
    sub-int v4, v2, v3

    .line 33
    .line 34
    add-int/lit8 v5, v4, -0x1

    .line 35
    .line 36
    invoke-static {p3, v4}, Ljava/lang/Math;->min(II)I

    .line 37
    .line 38
    .line 39
    move-result p3

    .line 40
    if-ge p1, v2, :cond_7

    .line 41
    .line 42
    if-eq p1, p2, :cond_7

    .line 43
    .line 44
    if-ne p1, p3, :cond_1

    .line 45
    .line 46
    goto/16 :goto_5

    .line 47
    .line 48
    :cond_1
    invoke-virtual {p0}, LJ4/o1;->Z()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    const/4 v4, -0x1

    .line 53
    if-ge v2, p1, :cond_2

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    if-ge v2, p2, :cond_3

    .line 57
    .line 58
    move v2, v4

    .line 59
    goto :goto_1

    .line 60
    :cond_3
    sub-int/2addr v2, v3

    .line 61
    :goto_1
    if-ne v2, v4, :cond_4

    .line 62
    .line 63
    invoke-static {p1, v0, v5}, LC3/d0;->j(III)I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    new-instance v4, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string v5, "Currently playing item will be removed and added back to mimic move. Assumes item at "

    .line 70
    .line 71
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v5, " would be the new current item"

    .line 78
    .line 79
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-static {v4}, LC3/x;->g(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :cond_4
    if-ge v2, p3, :cond_5

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_5
    add-int/2addr v2, v3

    .line 93
    :goto_2
    new-instance v4, Ljava/util/ArrayList;

    .line 94
    .line 95
    iget-object v5, v1, LJ4/o4;->e:LUf/E;

    .line 96
    .line 97
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 98
    .line 99
    .line 100
    invoke-static {p1, p2, p3, v4}, LC3/d0;->M(IIILjava/util/ArrayList;)V

    .line 101
    .line 102
    .line 103
    new-instance p2, LJ4/o4;

    .line 104
    .line 105
    invoke-static {v4}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    iget-object v1, v1, LJ4/o4;->f:LJ4/o4$a;

    .line 110
    .line 111
    invoke-direct {p2, v4, v1}, LJ4/o4;-><init>(LUf/E;LJ4/o4$a;)V

    .line 112
    .line 113
    .line 114
    iget-object v1, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 115
    .line 116
    iget-object v1, v1, LJ4/o1$c;->a:LJ4/m4;

    .line 117
    .line 118
    invoke-virtual {v1, p2, v2}, LJ4/m4;->m(LJ4/o4;I)LJ4/m4;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    new-instance v4, LJ4/o1$c;

    .line 123
    .line 124
    iget-object p2, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 125
    .line 126
    iget-object v6, p2, LJ4/o1$c;->b:LJ4/s4;

    .line 127
    .line 128
    iget-object v9, p2, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 129
    .line 130
    const/4 v10, 0x0

    .line 131
    iget-object v7, p2, LJ4/o1$c;->c:Lz3/F$a;

    .line 132
    .line 133
    iget-object v8, p2, LJ4/o1$c;->d:LUf/E;

    .line 134
    .line 135
    invoke-direct/range {v4 .. v10}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 136
    .line 137
    .line 138
    const/4 p2, 0x0

    .line 139
    invoke-virtual {p0, v4, p2, p2}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 140
    .line 141
    .line 142
    iget-boolean p2, p0, LJ4/o1;->s:Z

    .line 143
    .line 144
    if-eqz p2, :cond_7

    .line 145
    .line 146
    new-instance p2, Ljava/util/ArrayList;

    .line 147
    .line 148
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 149
    .line 150
    .line 151
    move v1, v0

    .line 152
    :goto_3
    if-ge v1, v3, :cond_6

    .line 153
    .line 154
    iget-object v2, p0, LJ4/o1;->m:LJ4/o1$d;

    .line 155
    .line 156
    iget-object v2, v2, LJ4/o1$d;->d:Ljava/util/List;

    .line 157
    .line 158
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    check-cast v2, LK4/A$g;

    .line 163
    .line 164
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    iget-object v2, p0, LJ4/o1;->i:LK4/x;

    .line 168
    .line 169
    iget-object v4, p0, LJ4/o1;->m:LJ4/o1$d;

    .line 170
    .line 171
    iget-object v4, v4, LJ4/o1$d;->d:Ljava/util/List;

    .line 172
    .line 173
    invoke-interface {v4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    check-cast v4, LK4/A$g;

    .line 178
    .line 179
    iget-object v4, v4, LK4/A$g;->a:LK4/y;

    .line 180
    .line 181
    invoke-virtual {v2, v4}, LK4/x;->e(LK4/y;)V

    .line 182
    .line 183
    .line 184
    add-int/lit8 v1, v1, 0x1

    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_6
    :goto_4
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    if-ge v0, p1, :cond_7

    .line 192
    .line 193
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    check-cast p1, LK4/A$g;

    .line 198
    .line 199
    iget-object v1, p0, LJ4/o1;->i:LK4/x;

    .line 200
    .line 201
    iget-object p1, p1, LK4/A$g;->a:LK4/y;

    .line 202
    .line 203
    add-int v2, v0, p3

    .line 204
    .line 205
    invoke-virtual {v1, p1, v2}, LK4/x;->a(LK4/y;I)V

    .line 206
    .line 207
    .line 208
    add-int/lit8 v0, v0, 0x1

    .line 209
    .line 210
    goto :goto_4

    .line 211
    :cond_7
    :goto_5
    return-void
.end method

.method public final c(ILjava/util/List;)V
    .locals 7

    .line 1
    new-instance v4, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    const/4 v6, 0x0

    .line 9
    invoke-direct {v2, v6}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 10
    .line 11
    .line 12
    new-instance v0, LJ4/l1;

    .line 13
    .line 14
    move-object v1, p0

    .line 15
    move v5, p1

    .line 16
    move-object v3, p2

    .line 17
    invoke-direct/range {v0 .. v5}, LJ4/l1;-><init>(LJ4/o1;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/List;Ljava/util/ArrayList;I)V

    .line 18
    .line 19
    .line 20
    :goto_0
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-ge v6, p0, :cond_1

    .line 25
    .line 26
    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lz3/w;

    .line 31
    .line 32
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    .line 33
    .line 34
    iget-object p0, p0, Lz3/y;->k:[B

    .line 35
    .line 36
    if-nez p0, :cond_0

    .line 37
    .line 38
    const/4 p0, 0x0

    .line 39
    invoke-virtual {v4, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, LJ4/l1;->run()V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    iget-object p1, v1, LJ4/o1;->f:LJ4/e;

    .line 47
    .line 48
    invoke-virtual {p1, p0}, LJ4/e;->c([B)LZf/q;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {v4, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, LJ4/o1;->h()LJ4/B;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget-object p1, p1, LJ4/B;->e:Landroid/os/Handler;

    .line 60
    .line 61
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    new-instance p2, LK3/A;

    .line 65
    .line 66
    invoke-direct {p2, p1}, LK3/A;-><init>(Landroid/os/Handler;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p0, v0, p2}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 70
    .line 71
    .line 72
    :goto_1
    add-int/lit8 v6, v6, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    return-void
.end method

.method public final c0(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0, p1}, LJ4/o1;->V(ILjava/util/List;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final d0()Z
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-object v1, v0, LJ4/m4;->s:Lz3/o;

    .line 6
    .line 7
    iget v1, v1, Lz3/o;->a:I

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iget-boolean p0, v0, LJ4/m4;->u:Z

    .line 13
    .line 14
    return p0

    .line 15
    :cond_0
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 16
    .line 17
    if-eqz p0, :cond_2

    .line 18
    .line 19
    invoke-virtual {p0}, LK4/x;->b()LK4/x$d;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object v0, LJ4/t;->a:LUf/L;

    .line 24
    .line 25
    if-nez p0, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget p0, p0, LK4/x$d;->e:I

    .line 29
    .line 30
    if-nez p0, :cond_2

    .line 31
    .line 32
    return v2

    .line 33
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 34
    return p0
.end method

.method public final e0(I)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, LJ4/o1;->R(II)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final f0(LJ4/i4$g;)V
    .locals 0

    .line 1
    const-string p0, "Session doesn\'t support setting SurfaceHolder"

    .line 2
    .line 3
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g0()V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 2
    .line 3
    invoke-virtual {p0}, LK4/x;->d()LK4/x$h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p0, p0, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/media/session/MediaController$TransportControls;->fastForward()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final getAudioAttributes()Lz3/f;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/m4;->q:Lz3/f;

    .line 6
    .line 7
    return-object p0
.end method

.method public final getBufferedPercentage()I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 6
    .line 7
    iget p0, p0, LJ4/u4;->f:I

    .line 8
    .line 9
    return p0
.end method

.method public final getBufferedPosition()J
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 6
    .line 7
    iget-wide v0, p0, LJ4/u4;->e:J

    .line 8
    .line 9
    return-wide v0
.end method

.method public final getContentBufferedPosition()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/o1;->getBufferedPosition()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final getContentDuration()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/o1;->getDuration()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final getContentPosition()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/o1;->getCurrentPosition()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final getCurrentAdGroupIndex()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public final getCurrentAdIndexInAdGroup()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public final getCurrentPeriodIndex()I
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ4/o1;->Z()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final getCurrentPosition()J
    .locals 8

    .line 1
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-wide v2, p0, LJ4/o1;->q:J

    .line 6
    .line 7
    iget-wide v4, p0, LJ4/o1;->r:J

    .line 8
    .line 9
    invoke-virtual {p0}, LJ4/o1;->h()LJ4/B;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-wide v6, v0, LJ4/B;->f:J

    .line 14
    .line 15
    invoke-static/range {v1 .. v7}, LJ4/k4;->c(LJ4/m4;JJJ)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    iput-wide v0, p0, LJ4/o1;->q:J

    .line 20
    .line 21
    return-wide v0
.end method

.method public final getCurrentTimeline()Lz3/M;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/m4;->j:Lz3/M;

    .line 6
    .line 7
    return-object p0
.end method

.method public final getDuration()J
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 6
    .line 7
    iget-wide v0, p0, LJ4/u4;->d:J

    .line 8
    .line 9
    return-wide v0
.end method

.method public final getPlayWhenReady()Z
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-boolean p0, p0, LJ4/m4;->v:Z

    .line 6
    .line 7
    return p0
.end method

.method public final getPlaybackParameters()Lz3/E;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/m4;->g:Lz3/E;

    .line 6
    .line 7
    return-object p0
.end method

.method public final getPlaybackState()I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget p0, p0, LJ4/m4;->A:I

    .line 6
    .line 7
    return p0
.end method

.method public final getPlaybackSuppressionReason()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getRepeatMode()I
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget p0, p0, LJ4/m4;->h:I

    .line 6
    .line 7
    return p0
.end method

.method public final getShuffleModeEnabled()Z
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-boolean p0, p0, LJ4/m4;->i:Z

    .line 6
    .line 7
    return p0
.end method

.method public final getTotalBufferedDuration()J
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 6
    .line 7
    iget-wide v0, p0, LJ4/u4;->g:J

    .line 8
    .line 9
    return-wide v0
.end method

.method public final getVolume()F
    .locals 0

    .line 1
    const/high16 p0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    return p0
.end method

.method public h()LJ4/B;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->b:LJ4/B;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h0()V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 2
    .line 3
    invoke-virtual {p0}, LK4/x;->d()LK4/x$h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p0, p0, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/media/session/MediaController$TransportControls;->rewind()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final i(ZLJ4/o1$d;)V
    .locals 75

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    iget-boolean v3, v0, LJ4/o1;->k:Z

    .line 6
    .line 7
    if-nez v3, :cond_78

    .line 8
    .line 9
    iget-boolean v3, v0, LJ4/o1;->l:Z

    .line 10
    .line 11
    if-nez v3, :cond_0

    .line 12
    .line 13
    goto/16 :goto_50

    .line 14
    .line 15
    :cond_0
    iget-object v3, v0, LJ4/o1;->m:LJ4/o1$d;

    .line 16
    .line 17
    iget-object v4, v0, LJ4/o1;->p:LJ4/o1$c;

    .line 18
    .line 19
    iget-object v5, v0, LJ4/o1;->i:LK4/x;

    .line 20
    .line 21
    iget-object v5, v5, LK4/x;->a:LK4/x$c;

    .line 22
    .line 23
    iget-object v5, v5, LK4/x$b;->a:Landroid/media/session/MediaController;

    .line 24
    .line 25
    invoke-virtual {v5}, Landroid/media/session/MediaController;->getPackageName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    iget-object v6, v0, LJ4/o1;->i:LK4/x;

    .line 30
    .line 31
    iget-object v6, v6, LK4/x;->a:LK4/x$c;

    .line 32
    .line 33
    iget-object v6, v6, LK4/x$b;->a:Landroid/media/session/MediaController;

    .line 34
    .line 35
    invoke-virtual {v6}, Landroid/media/session/MediaController;->getFlags()J

    .line 36
    .line 37
    .line 38
    move-result-wide v9

    .line 39
    iget-object v6, v0, LJ4/o1;->i:LK4/x;

    .line 40
    .line 41
    iget-object v6, v6, LK4/x;->a:LK4/x$c;

    .line 42
    .line 43
    iget-object v6, v6, LK4/x$b;->e:LK4/A$h;

    .line 44
    .line 45
    invoke-virtual {v6}, LK4/A$h;->a()LK4/b;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    if-eqz v6, :cond_1

    .line 50
    .line 51
    const/4 v6, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 v6, 0x0

    .line 54
    :goto_0
    iget-object v11, v0, LJ4/o1;->i:LK4/x;

    .line 55
    .line 56
    iget-object v11, v11, LK4/x;->a:LK4/x$c;

    .line 57
    .line 58
    iget-object v11, v11, LK4/x$b;->a:Landroid/media/session/MediaController;

    .line 59
    .line 60
    invoke-virtual {v11}, Landroid/media/session/MediaController;->getRatingType()I

    .line 61
    .line 62
    .line 63
    move-result v11

    .line 64
    invoke-virtual {v0}, LJ4/o1;->h()LJ4/B;

    .line 65
    .line 66
    .line 67
    move-result-object v12

    .line 68
    iget-wide v12, v12, LJ4/B;->f:J

    .line 69
    .line 70
    iget-boolean v14, v0, LJ4/o1;->o:Z

    .line 71
    .line 72
    iget-object v15, v3, LJ4/o1$d;->c:LK4/z;

    .line 73
    .line 74
    if-eqz v15, :cond_5

    .line 75
    .line 76
    iget-object v1, v2, LJ4/o1$d;->c:LK4/z;

    .line 77
    .line 78
    if-eqz v1, :cond_5

    .line 79
    .line 80
    const/16 v17, 0x1

    .line 81
    .line 82
    iget-object v8, v15, LK4/z;->c:[B

    .line 83
    .line 84
    if-nez v8, :cond_2

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_2
    invoke-virtual {v1}, LK4/z;->b()Landroid/graphics/Bitmap;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    if-nez v8, :cond_3

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    invoke-virtual {v15}, LK4/z;->b()Landroid/graphics/Bitmap;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    if-eqz v7, :cond_6

    .line 99
    .line 100
    invoke-virtual {v8, v7}, Landroid/graphics/Bitmap;->sameAs(Landroid/graphics/Bitmap;)Z

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    if-nez v7, :cond_4

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_4
    iget-object v7, v15, LK4/z;->c:[B

    .line 108
    .line 109
    iput-object v7, v1, LK4/z;->c:[B

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_5
    const/16 v17, 0x1

    .line 113
    .line 114
    :cond_6
    :goto_1
    iget-object v1, v2, LJ4/o1$d;->d:Ljava/util/List;

    .line 115
    .line 116
    iget-object v7, v3, LJ4/o1$d;->d:Ljava/util/List;

    .line 117
    .line 118
    if-eq v7, v1, :cond_e

    .line 119
    .line 120
    new-instance v8, Ljava/util/HashMap;

    .line 121
    .line 122
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 123
    .line 124
    .line 125
    move/from16 v19, v6

    .line 126
    .line 127
    const/4 v15, 0x0

    .line 128
    :goto_2
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 129
    .line 130
    .line 131
    move-result v6

    .line 132
    if-ge v15, v6, :cond_8

    .line 133
    .line 134
    invoke-interface {v7, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    check-cast v6, LK4/A$g;

    .line 139
    .line 140
    move-wide/from16 v20, v9

    .line 141
    .line 142
    iget-object v9, v6, LK4/A$g;->a:LK4/y;

    .line 143
    .line 144
    iget-object v9, v9, LK4/y;->e:Landroid/graphics/Bitmap;

    .line 145
    .line 146
    if-eqz v9, :cond_7

    .line 147
    .line 148
    iget-wide v9, v6, LK4/A$g;->b:J

    .line 149
    .line 150
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 151
    .line 152
    .line 153
    move-result-object v9

    .line 154
    invoke-virtual {v8, v9, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    :cond_7
    add-int/lit8 v15, v15, 0x1

    .line 158
    .line 159
    move-wide/from16 v9, v20

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_8
    move-wide/from16 v20, v9

    .line 163
    .line 164
    const/4 v6, 0x0

    .line 165
    :goto_3
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 166
    .line 167
    .line 168
    move-result v9

    .line 169
    if-ge v6, v9, :cond_d

    .line 170
    .line 171
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v9

    .line 175
    check-cast v9, LK4/A$g;

    .line 176
    .line 177
    iget-object v10, v9, LK4/A$g;->a:LK4/y;

    .line 178
    .line 179
    iget-object v10, v10, LK4/y;->e:Landroid/graphics/Bitmap;

    .line 180
    .line 181
    if-eqz v10, :cond_c

    .line 182
    .line 183
    move v10, v14

    .line 184
    iget-wide v14, v9, LK4/A$g;->b:J

    .line 185
    .line 186
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 187
    .line 188
    .line 189
    move-result-object v14

    .line 190
    invoke-virtual {v8, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v14

    .line 194
    check-cast v14, LK4/A$g;

    .line 195
    .line 196
    if-eqz v14, :cond_b

    .line 197
    .line 198
    iget-object v9, v9, LK4/A$g;->a:LK4/y;

    .line 199
    .line 200
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 201
    .line 202
    .line 203
    iget-object v14, v14, LK4/A$g;->a:LK4/y;

    .line 204
    .line 205
    iget-object v15, v14, LK4/y;->f:[B

    .line 206
    .line 207
    if-eqz v15, :cond_b

    .line 208
    .line 209
    iget-object v15, v9, LK4/y;->e:Landroid/graphics/Bitmap;

    .line 210
    .line 211
    if-eqz v15, :cond_b

    .line 212
    .line 213
    move/from16 v22, v6

    .line 214
    .line 215
    iget-object v6, v14, LK4/y;->e:Landroid/graphics/Bitmap;

    .line 216
    .line 217
    if-nez v6, :cond_9

    .line 218
    .line 219
    goto :goto_4

    .line 220
    :cond_9
    invoke-virtual {v15, v6}, Landroid/graphics/Bitmap;->sameAs(Landroid/graphics/Bitmap;)Z

    .line 221
    .line 222
    .line 223
    move-result v6

    .line 224
    if-nez v6, :cond_a

    .line 225
    .line 226
    goto :goto_4

    .line 227
    :cond_a
    iget-object v6, v14, LK4/y;->f:[B

    .line 228
    .line 229
    iput-object v6, v9, LK4/y;->f:[B

    .line 230
    .line 231
    goto :goto_4

    .line 232
    :cond_b
    move/from16 v22, v6

    .line 233
    .line 234
    goto :goto_4

    .line 235
    :cond_c
    move/from16 v22, v6

    .line 236
    .line 237
    move v10, v14

    .line 238
    :goto_4
    add-int/lit8 v6, v22, 0x1

    .line 239
    .line 240
    move v14, v10

    .line 241
    goto :goto_3

    .line 242
    :cond_d
    :goto_5
    move v10, v14

    .line 243
    goto :goto_6

    .line 244
    :cond_e
    move/from16 v19, v6

    .line 245
    .line 246
    move-wide/from16 v20, v9

    .line 247
    .line 248
    goto :goto_5

    .line 249
    :goto_6
    if-eq v7, v1, :cond_f

    .line 250
    .line 251
    move/from16 v6, v17

    .line 252
    .line 253
    goto :goto_7

    .line 254
    :cond_f
    const/4 v6, 0x0

    .line 255
    :goto_7
    const/4 v7, 0x0

    .line 256
    if-eqz v6, :cond_11

    .line 257
    .line 258
    sget-object v8, LJ4/o4;->g:LJ4/o4;

    .line 259
    .line 260
    new-instance v8, LUf/E$a;

    .line 261
    .line 262
    invoke-direct {v8}, LUf/E$a;-><init>()V

    .line 263
    .line 264
    .line 265
    const/4 v9, 0x0

    .line 266
    :goto_8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 267
    .line 268
    .line 269
    move-result v14

    .line 270
    if-ge v9, v14, :cond_10

    .line 271
    .line 272
    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v14

    .line 276
    check-cast v14, LK4/A$g;

    .line 277
    .line 278
    sget-object v15, LJ4/t;->a:LUf/L;

    .line 279
    .line 280
    iget-object v15, v14, LK4/A$g;->a:LK4/y;

    .line 281
    .line 282
    invoke-static {v15}, LJ4/t;->j(LK4/y;)Lz3/w;

    .line 283
    .line 284
    .line 285
    move-result-object v23

    .line 286
    new-instance v22, LJ4/o4$a;

    .line 287
    .line 288
    const-wide v26, -0x7fffffffffffffffL    # -4.9E-324

    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    iget-wide v14, v14, LK4/A$g;->b:J

    .line 294
    .line 295
    move-wide/from16 v24, v14

    .line 296
    .line 297
    invoke-direct/range {v22 .. v27}, LJ4/o4$a;-><init>(Lz3/w;JJ)V

    .line 298
    .line 299
    .line 300
    move-object/from16 v14, v22

    .line 301
    .line 302
    invoke-virtual {v8, v14}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 303
    .line 304
    .line 305
    add-int/lit8 v9, v9, 0x1

    .line 306
    .line 307
    goto :goto_8

    .line 308
    :cond_10
    new-instance v9, LJ4/o4;

    .line 309
    .line 310
    invoke-virtual {v8}, LUf/E$a;->g()LUf/l0;

    .line 311
    .line 312
    .line 313
    move-result-object v8

    .line 314
    invoke-direct {v9, v8, v7}, LJ4/o4;-><init>(LUf/E;LJ4/o4$a;)V

    .line 315
    .line 316
    .line 317
    goto :goto_9

    .line 318
    :cond_11
    iget-object v8, v4, LJ4/o1$c;->a:LJ4/m4;

    .line 319
    .line 320
    iget-object v8, v8, LJ4/m4;->j:Lz3/M;

    .line 321
    .line 322
    check-cast v8, LJ4/o4;

    .line 323
    .line 324
    new-instance v9, LJ4/o4;

    .line 325
    .line 326
    iget-object v14, v8, LJ4/o4;->e:LUf/E;

    .line 327
    .line 328
    iget-object v8, v8, LJ4/o4;->f:LJ4/o4$a;

    .line 329
    .line 330
    invoke-direct {v9, v14, v8}, LJ4/o4;-><init>(LUf/E;LJ4/o4$a;)V

    .line 331
    .line 332
    .line 333
    :goto_9
    iget-object v8, v3, LJ4/o1$d;->c:LK4/z;

    .line 334
    .line 335
    iget-object v14, v2, LJ4/o1$d;->c:LK4/z;

    .line 336
    .line 337
    if-ne v8, v14, :cond_13

    .line 338
    .line 339
    if-eqz p1, :cond_12

    .line 340
    .line 341
    goto :goto_a

    .line 342
    :cond_12
    const/4 v8, 0x0

    .line 343
    goto :goto_b

    .line 344
    :cond_13
    :goto_a
    move/from16 v8, v17

    .line 345
    .line 346
    :goto_b
    const-wide/16 v22, -0x1

    .line 347
    .line 348
    iget-object v15, v3, LJ4/o1$d;->b:LK4/C;

    .line 349
    .line 350
    move/from16 v25, v8

    .line 351
    .line 352
    if-nez v15, :cond_14

    .line 353
    .line 354
    move-wide/from16 v7, v22

    .line 355
    .line 356
    :goto_c
    move/from16 v26, v6

    .line 357
    .line 358
    goto :goto_d

    .line 359
    :cond_14
    iget-wide v7, v15, LK4/C;->k:J

    .line 360
    .line 361
    goto :goto_c

    .line 362
    :goto_d
    iget-object v6, v2, LJ4/o1$d;->b:LK4/C;

    .line 363
    .line 364
    move-wide/from16 v27, v7

    .line 365
    .line 366
    if-nez v6, :cond_15

    .line 367
    .line 368
    move-wide/from16 v7, v22

    .line 369
    .line 370
    goto :goto_e

    .line 371
    :cond_15
    iget-wide v7, v6, LK4/C;->k:J

    .line 372
    .line 373
    :goto_e
    cmp-long v27, v27, v7

    .line 374
    .line 375
    if-nez v27, :cond_17

    .line 376
    .line 377
    if-eqz p1, :cond_16

    .line 378
    .line 379
    goto :goto_f

    .line 380
    :cond_16
    const/16 v27, 0x0

    .line 381
    .line 382
    goto :goto_10

    .line 383
    :cond_17
    :goto_f
    move/from16 v27, v17

    .line 384
    .line 385
    :goto_10
    invoke-static {v14}, LJ4/t;->d(LK4/z;)J

    .line 386
    .line 387
    .line 388
    move-result-wide v32

    .line 389
    if-nez v25, :cond_18

    .line 390
    .line 391
    if-nez v27, :cond_18

    .line 392
    .line 393
    if-eqz v26, :cond_19

    .line 394
    .line 395
    :cond_18
    move-wide/from16 v28, v7

    .line 396
    .line 397
    goto :goto_11

    .line 398
    :cond_19
    iget-object v1, v4, LJ4/o1$c;->a:LJ4/m4;

    .line 399
    .line 400
    iget-object v7, v1, LJ4/m4;->c:LJ4/u4;

    .line 401
    .line 402
    iget-object v7, v7, LJ4/u4;->a:Lz3/F$d;

    .line 403
    .line 404
    iget v7, v7, Lz3/F$d;->b:I

    .line 405
    .line 406
    iget-object v1, v1, LJ4/m4;->B:Lz3/y;

    .line 407
    .line 408
    move-object/from16 v62, v1

    .line 409
    .line 410
    goto/16 :goto_1c

    .line 411
    .line 412
    :goto_11
    if-eqz v1, :cond_1c

    .line 413
    .line 414
    cmp-long v8, v28, v22

    .line 415
    .line 416
    if-nez v8, :cond_1a

    .line 417
    .line 418
    goto :goto_13

    .line 419
    :cond_1a
    const/4 v8, 0x0

    .line 420
    :goto_12
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 421
    .line 422
    .line 423
    move-result v7

    .line 424
    if-ge v8, v7, :cond_1c

    .line 425
    .line 426
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object v7

    .line 430
    check-cast v7, LK4/A$g;

    .line 431
    .line 432
    move/from16 v23, v8

    .line 433
    .line 434
    iget-wide v7, v7, LK4/A$g;->b:J

    .line 435
    .line 436
    cmp-long v7, v7, v28

    .line 437
    .line 438
    if-nez v7, :cond_1b

    .line 439
    .line 440
    move/from16 v7, v23

    .line 441
    .line 442
    goto :goto_14

    .line 443
    :cond_1b
    add-int/lit8 v8, v23, 0x1

    .line 444
    .line 445
    goto :goto_12

    .line 446
    :cond_1c
    :goto_13
    const/4 v7, -0x1

    .line 447
    :goto_14
    if-eqz v14, :cond_1d

    .line 448
    .line 449
    move/from16 v8, v17

    .line 450
    .line 451
    goto :goto_15

    .line 452
    :cond_1d
    const/4 v8, 0x0

    .line 453
    :goto_15
    if-eqz v8, :cond_1e

    .line 454
    .line 455
    if-eqz v25, :cond_1e

    .line 456
    .line 457
    invoke-static {v14, v11}, LJ4/t;->m(LK4/z;I)Lz3/y;

    .line 458
    .line 459
    .line 460
    move-result-object v1

    .line 461
    move/from16 v23, v8

    .line 462
    .line 463
    goto :goto_16

    .line 464
    :cond_1e
    if-nez v8, :cond_20

    .line 465
    .line 466
    if-eqz v27, :cond_20

    .line 467
    .line 468
    move/from16 v23, v8

    .line 469
    .line 470
    const/4 v8, -0x1

    .line 471
    if-ne v7, v8, :cond_1f

    .line 472
    .line 473
    sget-object v1, Lz3/y;->L:Lz3/y;

    .line 474
    .line 475
    goto :goto_16

    .line 476
    :cond_1f
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v1

    .line 480
    check-cast v1, LK4/A$g;

    .line 481
    .line 482
    iget-object v1, v1, LK4/A$g;->a:LK4/y;

    .line 483
    .line 484
    invoke-static {v1, v11}, LJ4/t;->l(LK4/y;I)Lz3/y;

    .line 485
    .line 486
    .line 487
    move-result-object v1

    .line 488
    goto :goto_16

    .line 489
    :cond_20
    move/from16 v23, v8

    .line 490
    .line 491
    iget-object v1, v4, LJ4/o1$c;->a:LJ4/m4;

    .line 492
    .line 493
    iget-object v1, v1, LJ4/m4;->B:Lz3/y;

    .line 494
    .line 495
    :goto_16
    iget-object v8, v9, LJ4/o4;->e:LUf/E;

    .line 496
    .line 497
    move-object/from16 v26, v1

    .line 498
    .line 499
    const/4 v1, -0x1

    .line 500
    if-ne v7, v1, :cond_25

    .line 501
    .line 502
    if-eqz v25, :cond_24

    .line 503
    .line 504
    if-eqz v23, :cond_22

    .line 505
    .line 506
    const-string v1, "Adding a fake MediaItem at the end of the list because there\'s no QueueItem with the active queue id and current Timeline should have currently playing MediaItem."

    .line 507
    .line 508
    invoke-static {v1}, LC3/x;->g(Ljava/lang/String;)V

    .line 509
    .line 510
    .line 511
    iget-object v1, v14, LK4/z;->a:Landroid/os/Bundle;

    .line 512
    .line 513
    const-string v7, "android.media.metadata.MEDIA_ID"

    .line 514
    .line 515
    invoke-virtual {v1, v7}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 516
    .line 517
    .line 518
    move-result-object v1

    .line 519
    if-eqz v1, :cond_21

    .line 520
    .line 521
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v1

    .line 525
    goto :goto_17

    .line 526
    :cond_21
    const/4 v1, 0x0

    .line 527
    :goto_17
    invoke-static {v1, v14, v11}, LJ4/t;->k(Ljava/lang/String;LK4/z;I)Lz3/w;

    .line 528
    .line 529
    .line 530
    move-result-object v29

    .line 531
    new-instance v9, LJ4/o4;

    .line 532
    .line 533
    new-instance v28, LJ4/o4$a;

    .line 534
    .line 535
    const-wide/16 v30, -0x1

    .line 536
    .line 537
    invoke-direct/range {v28 .. v33}, LJ4/o4$a;-><init>(Lz3/w;JJ)V

    .line 538
    .line 539
    .line 540
    move-object/from16 v1, v28

    .line 541
    .line 542
    invoke-direct {v9, v8, v1}, LJ4/o4;-><init>(LUf/E;LJ4/o4$a;)V

    .line 543
    .line 544
    .line 545
    invoke-virtual {v9}, LJ4/o4;->o()I

    .line 546
    .line 547
    .line 548
    move-result v1

    .line 549
    add-int/lit8 v1, v1, -0x1

    .line 550
    .line 551
    move v7, v1

    .line 552
    goto/16 :goto_1b

    .line 553
    .line 554
    :cond_22
    new-instance v9, LJ4/o4;

    .line 555
    .line 556
    const/4 v1, 0x0

    .line 557
    invoke-direct {v9, v8, v1}, LJ4/o4;-><init>(LUf/E;LJ4/o4$a;)V

    .line 558
    .line 559
    .line 560
    :cond_23
    const/4 v7, 0x0

    .line 561
    goto/16 :goto_1b

    .line 562
    .line 563
    :cond_24
    const/4 v1, -0x1

    .line 564
    :cond_25
    if-eq v7, v1, :cond_23

    .line 565
    .line 566
    new-instance v9, LJ4/o4;

    .line 567
    .line 568
    const/4 v1, 0x0

    .line 569
    invoke-direct {v9, v8, v1}, LJ4/o4;-><init>(LUf/E;LJ4/o4$a;)V

    .line 570
    .line 571
    .line 572
    if-eqz v23, :cond_2a

    .line 573
    .line 574
    invoke-virtual {v9}, LJ4/o4;->o()I

    .line 575
    .line 576
    .line 577
    move-result v8

    .line 578
    if-lt v7, v8, :cond_26

    .line 579
    .line 580
    move-object v8, v1

    .line 581
    goto :goto_18

    .line 582
    :cond_26
    invoke-virtual {v9, v7}, LJ4/o4;->s(I)LJ4/o4$a;

    .line 583
    .line 584
    .line 585
    move-result-object v8

    .line 586
    iget-object v8, v8, LJ4/o4$a;->a:Lz3/w;

    .line 587
    .line 588
    :goto_18
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 589
    .line 590
    .line 591
    iget-object v8, v8, Lz3/w;->a:Ljava/lang/String;

    .line 592
    .line 593
    invoke-static {v8, v14, v11}, LJ4/t;->k(Ljava/lang/String;LK4/z;I)Lz3/w;

    .line 594
    .line 595
    .line 596
    move-result-object v29

    .line 597
    iget-object v8, v9, LJ4/o4;->e:LUf/E;

    .line 598
    .line 599
    invoke-virtual {v8}, Ljava/util/AbstractCollection;->size()I

    .line 600
    .line 601
    .line 602
    move-result v11

    .line 603
    iget-object v9, v9, LJ4/o4;->f:LJ4/o4$a;

    .line 604
    .line 605
    if-lt v7, v11, :cond_28

    .line 606
    .line 607
    invoke-virtual {v8}, Ljava/util/AbstractCollection;->size()I

    .line 608
    .line 609
    .line 610
    move-result v11

    .line 611
    if-ne v7, v11, :cond_27

    .line 612
    .line 613
    if-eqz v9, :cond_27

    .line 614
    .line 615
    goto :goto_19

    .line 616
    :cond_27
    const/4 v11, 0x0

    .line 617
    goto :goto_1a

    .line 618
    :cond_28
    :goto_19
    move/from16 v11, v17

    .line 619
    .line 620
    :goto_1a
    invoke-static {v11}, LF3/m;->n(Z)V

    .line 621
    .line 622
    .line 623
    invoke-virtual {v8}, Ljava/util/AbstractCollection;->size()I

    .line 624
    .line 625
    .line 626
    move-result v11

    .line 627
    if-ne v7, v11, :cond_29

    .line 628
    .line 629
    new-instance v9, LJ4/o4;

    .line 630
    .line 631
    new-instance v28, LJ4/o4$a;

    .line 632
    .line 633
    const-wide/16 v30, -0x1

    .line 634
    .line 635
    invoke-direct/range {v28 .. v33}, LJ4/o4$a;-><init>(Lz3/w;JJ)V

    .line 636
    .line 637
    .line 638
    move-object/from16 v11, v28

    .line 639
    .line 640
    invoke-direct {v9, v8, v11}, LJ4/o4;-><init>(LUf/E;LJ4/o4$a;)V

    .line 641
    .line 642
    .line 643
    goto :goto_1b

    .line 644
    :cond_29
    invoke-interface {v8, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 645
    .line 646
    .line 647
    move-result-object v11

    .line 648
    check-cast v11, LJ4/o4$a;

    .line 649
    .line 650
    iget-wide v1, v11, LJ4/o4$a;->b:J

    .line 651
    .line 652
    new-instance v11, LUf/E$a;

    .line 653
    .line 654
    invoke-direct {v11}, LUf/E$a;-><init>()V

    .line 655
    .line 656
    .line 657
    move-wide/from16 v30, v1

    .line 658
    .line 659
    const/4 v1, 0x0

    .line 660
    invoke-virtual {v8, v1, v7}, LUf/E;->J(II)LUf/E;

    .line 661
    .line 662
    .line 663
    move-result-object v2

    .line 664
    invoke-virtual {v11, v2}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 665
    .line 666
    .line 667
    new-instance v28, LJ4/o4$a;

    .line 668
    .line 669
    invoke-direct/range {v28 .. v33}, LJ4/o4$a;-><init>(Lz3/w;JJ)V

    .line 670
    .line 671
    .line 672
    move-object/from16 v1, v28

    .line 673
    .line 674
    invoke-virtual {v11, v1}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 675
    .line 676
    .line 677
    add-int/lit8 v1, v7, 0x1

    .line 678
    .line 679
    invoke-virtual {v8}, Ljava/util/AbstractCollection;->size()I

    .line 680
    .line 681
    .line 682
    move-result v2

    .line 683
    invoke-virtual {v8, v1, v2}, LUf/E;->J(II)LUf/E;

    .line 684
    .line 685
    .line 686
    move-result-object v1

    .line 687
    invoke-virtual {v11, v1}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 688
    .line 689
    .line 690
    new-instance v1, LJ4/o4;

    .line 691
    .line 692
    invoke-virtual {v11}, LUf/E$a;->g()LUf/l0;

    .line 693
    .line 694
    .line 695
    move-result-object v2

    .line 696
    invoke-direct {v1, v2, v9}, LJ4/o4;-><init>(LUf/E;LJ4/o4$a;)V

    .line 697
    .line 698
    .line 699
    move-object v9, v1

    .line 700
    :cond_2a
    :goto_1b
    move-object/from16 v2, p2

    .line 701
    .line 702
    move-object/from16 v62, v26

    .line 703
    .line 704
    :goto_1c
    iget-object v1, v2, LJ4/o1$d;->a:LK4/x$d;

    .line 705
    .line 706
    if-eqz v1, :cond_2b

    .line 707
    .line 708
    iget v8, v1, LK4/x$d;->c:I

    .line 709
    .line 710
    goto :goto_1d

    .line 711
    :cond_2b
    const/4 v8, 0x0

    .line 712
    :goto_1d
    new-instance v11, Lz3/q$a;

    .line 713
    .line 714
    invoke-direct {v11}, Lz3/q$a;-><init>()V

    .line 715
    .line 716
    .line 717
    const-wide/16 v22, 0x0

    .line 718
    .line 719
    move-object/from16 v26, v9

    .line 720
    .line 721
    move/from16 v25, v10

    .line 722
    .line 723
    if-nez v6, :cond_2c

    .line 724
    .line 725
    move-wide/from16 v9, v22

    .line 726
    .line 727
    goto :goto_1e

    .line 728
    :cond_2c
    iget-wide v9, v6, LK4/C;->e:J

    .line 729
    .line 730
    :goto_1e
    if-nez v6, :cond_2d

    .line 731
    .line 732
    move/from16 v27, v7

    .line 733
    .line 734
    :goto_1f
    move-wide/from16 v28, v12

    .line 735
    .line 736
    const/4 v7, 0x0

    .line 737
    goto :goto_20

    .line 738
    :cond_2d
    move/from16 v27, v7

    .line 739
    .line 740
    iget v7, v6, LK4/C;->a:I

    .line 741
    .line 742
    packed-switch v7, :pswitch_data_0

    .line 743
    .line 744
    .line 745
    :pswitch_0
    goto :goto_1f

    .line 746
    :pswitch_1
    move-wide/from16 v28, v12

    .line 747
    .line 748
    move/from16 v7, v17

    .line 749
    .line 750
    :goto_20
    const-wide/16 v12, 0x4

    .line 751
    .line 752
    invoke-static {v9, v10, v12, v13}, LJ4/t;->y(JJ)Z

    .line 753
    .line 754
    .line 755
    move-result v30

    .line 756
    if-eqz v30, :cond_2e

    .line 757
    .line 758
    if-eqz v7, :cond_2f

    .line 759
    .line 760
    :cond_2e
    move-wide/from16 v30, v12

    .line 761
    .line 762
    goto :goto_22

    .line 763
    :cond_2f
    move-wide/from16 v30, v12

    .line 764
    .line 765
    :cond_30
    :goto_21
    move/from16 v7, v17

    .line 766
    .line 767
    goto :goto_23

    .line 768
    :goto_22
    const-wide/16 v12, 0x2

    .line 769
    .line 770
    invoke-static {v9, v10, v12, v13}, LJ4/t;->y(JJ)Z

    .line 771
    .line 772
    .line 773
    move-result v12

    .line 774
    if-eqz v12, :cond_31

    .line 775
    .line 776
    if-nez v7, :cond_30

    .line 777
    .line 778
    :cond_31
    const-wide/16 v12, 0x200

    .line 779
    .line 780
    invoke-static {v9, v10, v12, v13}, LJ4/t;->y(JJ)Z

    .line 781
    .line 782
    .line 783
    move-result v7

    .line 784
    if-eqz v7, :cond_32

    .line 785
    .line 786
    goto :goto_21

    .line 787
    :goto_23
    invoke-virtual {v11, v7}, Lz3/q$a;->a(I)V

    .line 788
    .line 789
    .line 790
    :cond_32
    const-wide/16 v12, 0x400

    .line 791
    .line 792
    invoke-static {v9, v10, v12, v13}, LJ4/t;->y(JJ)Z

    .line 793
    .line 794
    .line 795
    move-result v7

    .line 796
    if-nez v7, :cond_33

    .line 797
    .line 798
    const-wide/16 v12, 0x800

    .line 799
    .line 800
    invoke-static {v9, v10, v12, v13}, LJ4/t;->y(JJ)Z

    .line 801
    .line 802
    .line 803
    move-result v7

    .line 804
    if-nez v7, :cond_33

    .line 805
    .line 806
    const-wide/16 v12, 0x2000

    .line 807
    .line 808
    invoke-static {v9, v10, v12, v13}, LJ4/t;->y(JJ)Z

    .line 809
    .line 810
    .line 811
    move-result v7

    .line 812
    if-eqz v7, :cond_34

    .line 813
    .line 814
    :cond_33
    const/16 v7, 0x1f

    .line 815
    .line 816
    invoke-virtual {v11, v7}, Lz3/q$a;->a(I)V

    .line 817
    .line 818
    .line 819
    :cond_34
    const-wide/16 v12, 0x4000

    .line 820
    .line 821
    invoke-static {v9, v10, v12, v13}, LJ4/t;->y(JJ)Z

    .line 822
    .line 823
    .line 824
    move-result v7

    .line 825
    if-nez v7, :cond_35

    .line 826
    .line 827
    const-wide/32 v12, 0x8000

    .line 828
    .line 829
    .line 830
    invoke-static {v9, v10, v12, v13}, LJ4/t;->y(JJ)Z

    .line 831
    .line 832
    .line 833
    move-result v12

    .line 834
    if-nez v12, :cond_35

    .line 835
    .line 836
    const-wide/32 v12, 0x10000

    .line 837
    .line 838
    .line 839
    invoke-static {v9, v10, v12, v13}, LJ4/t;->y(JJ)Z

    .line 840
    .line 841
    .line 842
    move-result v12

    .line 843
    if-nez v12, :cond_35

    .line 844
    .line 845
    const-wide/32 v12, 0x20000

    .line 846
    .line 847
    .line 848
    invoke-static {v9, v10, v12, v13}, LJ4/t;->y(JJ)Z

    .line 849
    .line 850
    .line 851
    move-result v12

    .line 852
    if-eqz v12, :cond_36

    .line 853
    .line 854
    :cond_35
    const/4 v7, 0x2

    .line 855
    invoke-virtual {v11, v7}, Lz3/q$a;->a(I)V

    .line 856
    .line 857
    .line 858
    :cond_36
    const-wide/16 v12, 0x8

    .line 859
    .line 860
    invoke-static {v9, v10, v12, v13}, LJ4/t;->y(JJ)Z

    .line 861
    .line 862
    .line 863
    move-result v12

    .line 864
    if-eqz v12, :cond_37

    .line 865
    .line 866
    const/16 v12, 0xb

    .line 867
    .line 868
    invoke-virtual {v11, v12}, Lz3/q$a;->a(I)V

    .line 869
    .line 870
    .line 871
    :cond_37
    const-wide/16 v12, 0x40

    .line 872
    .line 873
    invoke-static {v9, v10, v12, v13}, LJ4/t;->y(JJ)Z

    .line 874
    .line 875
    .line 876
    move-result v12

    .line 877
    if-eqz v12, :cond_38

    .line 878
    .line 879
    const/16 v12, 0xc

    .line 880
    .line 881
    invoke-virtual {v11, v12}, Lz3/q$a;->a(I)V

    .line 882
    .line 883
    .line 884
    :cond_38
    const-wide/16 v12, 0x100

    .line 885
    .line 886
    invoke-static {v9, v10, v12, v13}, LJ4/t;->y(JJ)Z

    .line 887
    .line 888
    .line 889
    move-result v12

    .line 890
    const/4 v13, 0x5

    .line 891
    const/4 v7, 0x4

    .line 892
    if-eqz v12, :cond_39

    .line 893
    .line 894
    filled-new-array {v13, v7}, [I

    .line 895
    .line 896
    .line 897
    move-result-object v12

    .line 898
    invoke-virtual {v11, v12}, Lz3/q$a;->c([I)V

    .line 899
    .line 900
    .line 901
    :cond_39
    move/from16 v71, v13

    .line 902
    .line 903
    move-object v12, v14

    .line 904
    const-wide/16 v13, 0x20

    .line 905
    .line 906
    invoke-static {v9, v10, v13, v14}, LJ4/t;->y(JJ)Z

    .line 907
    .line 908
    .line 909
    move-result v13

    .line 910
    if-eqz v13, :cond_3a

    .line 911
    .line 912
    const/16 v13, 0x9

    .line 913
    .line 914
    const/16 v14, 0x8

    .line 915
    .line 916
    filled-new-array {v13, v14}, [I

    .line 917
    .line 918
    .line 919
    move-result-object v13

    .line 920
    invoke-virtual {v11, v13}, Lz3/q$a;->c([I)V

    .line 921
    .line 922
    .line 923
    :cond_3a
    const-wide/16 v13, 0x10

    .line 924
    .line 925
    invoke-static {v9, v10, v13, v14}, LJ4/t;->y(JJ)Z

    .line 926
    .line 927
    .line 928
    move-result v13

    .line 929
    const/4 v14, 0x7

    .line 930
    move/from16 v72, v7

    .line 931
    .line 932
    if-eqz v13, :cond_3b

    .line 933
    .line 934
    const/4 v13, 0x6

    .line 935
    filled-new-array {v14, v13}, [I

    .line 936
    .line 937
    .line 938
    move-result-object v7

    .line 939
    invoke-virtual {v11, v7}, Lz3/q$a;->c([I)V

    .line 940
    .line 941
    .line 942
    :cond_3b
    move-object v7, v15

    .line 943
    const-wide/32 v14, 0x400000

    .line 944
    .line 945
    .line 946
    invoke-static {v9, v10, v14, v15}, LJ4/t;->y(JJ)Z

    .line 947
    .line 948
    .line 949
    move-result v14

    .line 950
    if-eqz v14, :cond_3c

    .line 951
    .line 952
    const/16 v14, 0xd

    .line 953
    .line 954
    invoke-virtual {v11, v14}, Lz3/q$a;->a(I)V

    .line 955
    .line 956
    .line 957
    :cond_3c
    const-wide/16 v14, 0x1

    .line 958
    .line 959
    invoke-static {v9, v10, v14, v15}, LJ4/t;->y(JJ)Z

    .line 960
    .line 961
    .line 962
    move-result v14

    .line 963
    const/4 v15, 0x3

    .line 964
    if-eqz v14, :cond_3d

    .line 965
    .line 966
    invoke-virtual {v11, v15}, Lz3/q$a;->a(I)V

    .line 967
    .line 968
    .line 969
    :cond_3d
    const/16 v14, 0x22

    .line 970
    .line 971
    const/16 v13, 0x1a

    .line 972
    .line 973
    const/4 v15, 0x1

    .line 974
    if-ne v8, v15, :cond_3f

    .line 975
    .line 976
    filled-new-array {v13, v14}, [I

    .line 977
    .line 978
    .line 979
    move-result-object v8

    .line 980
    invoke-virtual {v11, v8}, Lz3/q$a;->c([I)V

    .line 981
    .line 982
    .line 983
    :cond_3e
    :goto_24
    const/4 v13, 0x6

    .line 984
    goto :goto_25

    .line 985
    :cond_3f
    const/4 v15, 0x2

    .line 986
    if-ne v8, v15, :cond_3e

    .line 987
    .line 988
    const/16 v8, 0x19

    .line 989
    .line 990
    const/16 v15, 0x21

    .line 991
    .line 992
    filled-new-array {v13, v14, v8, v15}, [I

    .line 993
    .line 994
    .line 995
    move-result-object v8

    .line 996
    invoke-virtual {v11, v8}, Lz3/q$a;->c([I)V

    .line 997
    .line 998
    .line 999
    goto :goto_24

    .line 1000
    :goto_25
    new-array v8, v13, [I

    .line 1001
    .line 1002
    fill-array-data v8, :array_0

    .line 1003
    .line 1004
    .line 1005
    invoke-virtual {v11, v8}, Lz3/q$a;->c([I)V

    .line 1006
    .line 1007
    .line 1008
    and-long v13, v20, v30

    .line 1009
    .line 1010
    cmp-long v8, v13, v22

    .line 1011
    .line 1012
    if-eqz v8, :cond_40

    .line 1013
    .line 1014
    const/16 v8, 0x14

    .line 1015
    .line 1016
    invoke-virtual {v11, v8}, Lz3/q$a;->a(I)V

    .line 1017
    .line 1018
    .line 1019
    :cond_40
    const-wide/16 v13, 0x1000

    .line 1020
    .line 1021
    invoke-static {v9, v10, v13, v14}, LJ4/t;->y(JJ)Z

    .line 1022
    .line 1023
    .line 1024
    move-result v8

    .line 1025
    if-eqz v8, :cond_41

    .line 1026
    .line 1027
    const/16 v8, 0xa

    .line 1028
    .line 1029
    invoke-virtual {v11, v8}, Lz3/q$a;->a(I)V

    .line 1030
    .line 1031
    .line 1032
    :cond_41
    if-eqz v19, :cond_43

    .line 1033
    .line 1034
    const-wide/32 v13, 0x40000

    .line 1035
    .line 1036
    .line 1037
    invoke-static {v9, v10, v13, v14}, LJ4/t;->y(JJ)Z

    .line 1038
    .line 1039
    .line 1040
    move-result v8

    .line 1041
    if-eqz v8, :cond_42

    .line 1042
    .line 1043
    const/16 v8, 0xf

    .line 1044
    .line 1045
    invoke-virtual {v11, v8}, Lz3/q$a;->a(I)V

    .line 1046
    .line 1047
    .line 1048
    :cond_42
    const-wide/32 v13, 0x200000

    .line 1049
    .line 1050
    .line 1051
    invoke-static {v9, v10, v13, v14}, LJ4/t;->y(JJ)Z

    .line 1052
    .line 1053
    .line 1054
    move-result v8

    .line 1055
    if-eqz v8, :cond_43

    .line 1056
    .line 1057
    const/16 v8, 0xe

    .line 1058
    .line 1059
    invoke-virtual {v11, v8}, Lz3/q$a;->a(I)V

    .line 1060
    .line 1061
    .line 1062
    :cond_43
    new-instance v8, Lz3/F$a;

    .line 1063
    .line 1064
    invoke-virtual {v11}, Lz3/q$a;->d()Lz3/q;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v9

    .line 1068
    invoke-direct {v8, v9}, Lz3/F$a;-><init>(Lz3/q;)V

    .line 1069
    .line 1070
    .line 1071
    iget-object v3, v3, LJ4/o1$d;->e:Ljava/lang/CharSequence;

    .line 1072
    .line 1073
    iget-object v9, v2, LJ4/o1$d;->e:Ljava/lang/CharSequence;

    .line 1074
    .line 1075
    if-ne v3, v9, :cond_44

    .line 1076
    .line 1077
    iget-object v3, v4, LJ4/o1$c;->a:LJ4/m4;

    .line 1078
    .line 1079
    iget-object v3, v3, LJ4/m4;->m:Lz3/y;

    .line 1080
    .line 1081
    :goto_26
    move-object/from16 v47, v3

    .line 1082
    .line 1083
    goto :goto_27

    .line 1084
    :cond_44
    if-nez v9, :cond_45

    .line 1085
    .line 1086
    sget-object v3, Lz3/y;->L:Lz3/y;

    .line 1087
    .line 1088
    goto :goto_26

    .line 1089
    :cond_45
    new-instance v3, Lz3/y$a;

    .line 1090
    .line 1091
    invoke-direct {v3}, Lz3/y$a;-><init>()V

    .line 1092
    .line 1093
    .line 1094
    iput-object v9, v3, Lz3/y$a;->a:Ljava/lang/CharSequence;

    .line 1095
    .line 1096
    new-instance v9, Lz3/y;

    .line 1097
    .line 1098
    invoke-direct {v9, v3}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 1099
    .line 1100
    .line 1101
    move-object v3, v9

    .line 1102
    goto :goto_26

    .line 1103
    :goto_27
    iget v3, v2, LJ4/o1$d;->f:I

    .line 1104
    .line 1105
    invoke-static {v3}, LJ4/t;->s(I)I

    .line 1106
    .line 1107
    .line 1108
    move-result v3

    .line 1109
    iget v9, v2, LJ4/o1$d;->g:I

    .line 1110
    .line 1111
    invoke-static {v9}, LJ4/t;->u(I)Z

    .line 1112
    .line 1113
    .line 1114
    move-result v9

    .line 1115
    iget-object v10, v2, LJ4/o1$d;->h:Landroid/os/Bundle;

    .line 1116
    .line 1117
    if-ne v7, v6, :cond_47

    .line 1118
    .line 1119
    if-eqz v25, :cond_46

    .line 1120
    .line 1121
    goto :goto_28

    .line 1122
    :cond_46
    iget-object v7, v4, LJ4/o1$c;->b:LJ4/s4;

    .line 1123
    .line 1124
    iget-object v11, v4, LJ4/o1$c;->d:LUf/E;

    .line 1125
    .line 1126
    move/from16 v16, v3

    .line 1127
    .line 1128
    move/from16 v20, v9

    .line 1129
    .line 1130
    goto/16 :goto_30

    .line 1131
    .line 1132
    :cond_47
    :goto_28
    new-instance v7, Ljava/util/HashSet;

    .line 1133
    .line 1134
    invoke-direct {v7}, Ljava/util/HashSet;-><init>()V

    .line 1135
    .line 1136
    .line 1137
    sget-object v11, LJ4/r4;->d:LUf/l0;

    .line 1138
    .line 1139
    const/4 v13, 0x0

    .line 1140
    :goto_29
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 1141
    .line 1142
    .line 1143
    move-result v14

    .line 1144
    if-ge v13, v14, :cond_48

    .line 1145
    .line 1146
    new-instance v14, LJ4/r4;

    .line 1147
    .line 1148
    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v15

    .line 1152
    check-cast v15, Ljava/lang/Integer;

    .line 1153
    .line 1154
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 1155
    .line 1156
    .line 1157
    move-result v15

    .line 1158
    invoke-direct {v14, v15}, LJ4/r4;-><init>(I)V

    .line 1159
    .line 1160
    .line 1161
    invoke-virtual {v7, v14}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 1162
    .line 1163
    .line 1164
    const/16 v17, 0x1

    .line 1165
    .line 1166
    add-int/lit8 v13, v13, 0x1

    .line 1167
    .line 1168
    goto :goto_29

    .line 1169
    :cond_48
    if-nez v19, :cond_4a

    .line 1170
    .line 1171
    invoke-virtual {v7}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v11

    .line 1175
    :cond_49
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 1176
    .line 1177
    .line 1178
    move-result v13

    .line 1179
    if-eqz v13, :cond_4a

    .line 1180
    .line 1181
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v13

    .line 1185
    check-cast v13, LJ4/r4;

    .line 1186
    .line 1187
    iget v14, v13, LJ4/r4;->a:I

    .line 1188
    .line 1189
    const v15, 0x9c4a

    .line 1190
    .line 1191
    .line 1192
    if-ne v14, v15, :cond_49

    .line 1193
    .line 1194
    invoke-virtual {v7, v13}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 1195
    .line 1196
    .line 1197
    :cond_4a
    if-eqz v6, :cond_4c

    .line 1198
    .line 1199
    iget-object v11, v6, LK4/C;->j:Ljava/util/AbstractCollection;

    .line 1200
    .line 1201
    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1202
    .line 1203
    .line 1204
    move-result-object v11

    .line 1205
    :goto_2a
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 1206
    .line 1207
    .line 1208
    move-result v13

    .line 1209
    if-eqz v13, :cond_4c

    .line 1210
    .line 1211
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1212
    .line 1213
    .line 1214
    move-result-object v13

    .line 1215
    check-cast v13, LK4/C$b;

    .line 1216
    .line 1217
    iget-object v14, v13, LK4/C$b;->a:Ljava/lang/String;

    .line 1218
    .line 1219
    new-instance v15, LJ4/r4;

    .line 1220
    .line 1221
    iget-object v13, v13, LK4/C$b;->d:Landroid/os/Bundle;

    .line 1222
    .line 1223
    if-nez v13, :cond_4b

    .line 1224
    .line 1225
    sget-object v13, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 1226
    .line 1227
    :cond_4b
    invoke-direct {v15, v14, v13}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 1228
    .line 1229
    .line 1230
    invoke-virtual {v7, v15}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 1231
    .line 1232
    .line 1233
    goto :goto_2a

    .line 1234
    :cond_4c
    new-instance v11, LJ4/s4;

    .line 1235
    .line 1236
    invoke-direct {v11, v7}, LJ4/s4;-><init>(Ljava/util/HashSet;)V

    .line 1237
    .line 1238
    .line 1239
    if-nez v6, :cond_4d

    .line 1240
    .line 1241
    sget-object v7, LUf/E;->b:LUf/E$b;

    .line 1242
    .line 1243
    sget-object v7, LUf/l0;->e:LUf/l0;

    .line 1244
    .line 1245
    move/from16 v16, v3

    .line 1246
    .line 1247
    move/from16 v20, v9

    .line 1248
    .line 1249
    move-object/from16 v21, v11

    .line 1250
    .line 1251
    move-object v11, v7

    .line 1252
    goto/16 :goto_2f

    .line 1253
    .line 1254
    :cond_4d
    iget-object v7, v6, LK4/C;->j:Ljava/util/AbstractCollection;

    .line 1255
    .line 1256
    new-instance v13, LUf/E$a;

    .line 1257
    .line 1258
    invoke-direct {v13}, LUf/E$a;-><init>()V

    .line 1259
    .line 1260
    .line 1261
    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1262
    .line 1263
    .line 1264
    move-result-object v7

    .line 1265
    :goto_2b
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 1266
    .line 1267
    .line 1268
    move-result v14

    .line 1269
    if-eqz v14, :cond_54

    .line 1270
    .line 1271
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1272
    .line 1273
    .line 1274
    move-result-object v14

    .line 1275
    check-cast v14, LK4/C$b;

    .line 1276
    .line 1277
    iget-object v15, v14, LK4/C$b;->a:Ljava/lang/String;

    .line 1278
    .line 1279
    move/from16 v16, v3

    .line 1280
    .line 1281
    iget-object v3, v14, LK4/C$b;->d:Landroid/os/Bundle;

    .line 1282
    .line 1283
    if-eqz v3, :cond_4e

    .line 1284
    .line 1285
    move-object/from16 v19, v7

    .line 1286
    .line 1287
    const-string v7, "androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT"

    .line 1288
    .line 1289
    move/from16 v20, v9

    .line 1290
    .line 1291
    const/4 v9, 0x0

    .line 1292
    invoke-virtual {v3, v7, v9}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 1293
    .line 1294
    .line 1295
    move-result v7

    .line 1296
    goto :goto_2c

    .line 1297
    :cond_4e
    move-object/from16 v19, v7

    .line 1298
    .line 1299
    move/from16 v20, v9

    .line 1300
    .line 1301
    const/4 v7, 0x0

    .line 1302
    :goto_2c
    new-instance v9, LJ4/f$a;

    .line 1303
    .line 1304
    move-object/from16 v21, v11

    .line 1305
    .line 1306
    iget v11, v14, LK4/C$b;->c:I

    .line 1307
    .line 1308
    invoke-direct {v9, v7, v11}, LJ4/f$a;-><init>(II)V

    .line 1309
    .line 1310
    .line 1311
    new-instance v7, LJ4/r4;

    .line 1312
    .line 1313
    if-nez v3, :cond_4f

    .line 1314
    .line 1315
    sget-object v11, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 1316
    .line 1317
    goto :goto_2d

    .line 1318
    :cond_4f
    move-object v11, v3

    .line 1319
    :goto_2d
    invoke-direct {v7, v15, v11}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 1320
    .line 1321
    .line 1322
    invoke-virtual {v9, v7}, LJ4/f$a;->d(LJ4/r4;)V

    .line 1323
    .line 1324
    .line 1325
    iget-object v7, v14, LK4/C$b;->b:Ljava/lang/CharSequence;

    .line 1326
    .line 1327
    iput-object v7, v9, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 1328
    .line 1329
    const/4 v15, 0x1

    .line 1330
    iput-boolean v15, v9, LJ4/f$a;->h:Z

    .line 1331
    .line 1332
    if-eqz v3, :cond_50

    .line 1333
    .line 1334
    new-instance v7, Landroid/os/Bundle;

    .line 1335
    .line 1336
    invoke-direct {v7, v3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 1337
    .line 1338
    .line 1339
    iput-object v7, v9, LJ4/f$a;->g:Landroid/os/Bundle;

    .line 1340
    .line 1341
    :cond_50
    if-eqz v3, :cond_51

    .line 1342
    .line 1343
    const-string v7, "androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT"

    .line 1344
    .line 1345
    invoke-virtual {v3, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 1346
    .line 1347
    .line 1348
    move-result-object v3

    .line 1349
    goto :goto_2e

    .line 1350
    :cond_51
    const/4 v3, 0x0

    .line 1351
    :goto_2e
    if-eqz v3, :cond_53

    .line 1352
    .line 1353
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 1354
    .line 1355
    .line 1356
    move-result-object v3

    .line 1357
    invoke-virtual {v3}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 1358
    .line 1359
    .line 1360
    move-result-object v7

    .line 1361
    const-string v11, "content"

    .line 1362
    .line 1363
    invoke-static {v7, v11}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1364
    .line 1365
    .line 1366
    move-result v11

    .line 1367
    if-nez v11, :cond_52

    .line 1368
    .line 1369
    const-string v11, "android.resource"

    .line 1370
    .line 1371
    invoke-static {v7, v11}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1372
    .line 1373
    .line 1374
    move-result v7

    .line 1375
    if-eqz v7, :cond_53

    .line 1376
    .line 1377
    :cond_52
    invoke-virtual {v9, v3}, LJ4/f$a;->b(Landroid/net/Uri;)V

    .line 1378
    .line 1379
    .line 1380
    :cond_53
    invoke-virtual {v9}, LJ4/f$a;->a()LJ4/f;

    .line 1381
    .line 1382
    .line 1383
    move-result-object v3

    .line 1384
    invoke-virtual {v13, v3}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 1385
    .line 1386
    .line 1387
    move/from16 v3, v16

    .line 1388
    .line 1389
    move-object/from16 v7, v19

    .line 1390
    .line 1391
    move/from16 v9, v20

    .line 1392
    .line 1393
    move-object/from16 v11, v21

    .line 1394
    .line 1395
    goto/16 :goto_2b

    .line 1396
    .line 1397
    :cond_54
    move/from16 v16, v3

    .line 1398
    .line 1399
    move/from16 v20, v9

    .line 1400
    .line 1401
    move-object/from16 v21, v11

    .line 1402
    .line 1403
    invoke-virtual {v13}, LUf/E$a;->g()LUf/l0;

    .line 1404
    .line 1405
    .line 1406
    move-result-object v3

    .line 1407
    invoke-static {v3, v8, v10}, LJ4/f;->k(Ljava/util/List;Lz3/F$a;Landroid/os/Bundle;)LUf/l0;

    .line 1408
    .line 1409
    .line 1410
    move-result-object v3

    .line 1411
    move-object v11, v3

    .line 1412
    :goto_2f
    move-object/from16 v7, v21

    .line 1413
    .line 1414
    :goto_30
    iget-object v3, v0, LJ4/o1;->a:Landroid/content/Context;

    .line 1415
    .line 1416
    invoke-static {v6, v3}, LJ4/t;->o(LK4/C;Landroid/content/Context;)Lz3/D;

    .line 1417
    .line 1418
    .line 1419
    move-result-object v9

    .line 1420
    if-nez v6, :cond_56

    .line 1421
    .line 1422
    :cond_55
    :goto_31
    move-object/from16 v19, v7

    .line 1423
    .line 1424
    move-object v15, v8

    .line 1425
    move-object v3, v12

    .line 1426
    move-wide/from16 v12, v28

    .line 1427
    .line 1428
    const/4 v14, 0x0

    .line 1429
    goto :goto_34

    .line 1430
    :cond_56
    iget v13, v6, LK4/C;->a:I

    .line 1431
    .line 1432
    const/4 v14, 0x7

    .line 1433
    if-eq v13, v14, :cond_55

    .line 1434
    .line 1435
    iget v13, v6, LK4/C;->f:I

    .line 1436
    .line 1437
    if-nez v13, :cond_57

    .line 1438
    .line 1439
    goto :goto_31

    .line 1440
    :cond_57
    invoke-static {v13}, LJ4/t;->t(I)I

    .line 1441
    .line 1442
    .line 1443
    move-result v13

    .line 1444
    new-instance v14, LJ4/t4;

    .line 1445
    .line 1446
    iget-object v15, v6, LK4/C;->g:Ljava/lang/CharSequence;

    .line 1447
    .line 1448
    if-eqz v15, :cond_58

    .line 1449
    .line 1450
    invoke-interface {v15}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 1451
    .line 1452
    .line 1453
    move-result-object v3

    .line 1454
    goto :goto_32

    .line 1455
    :cond_58
    invoke-static {v3, v13}, LJ4/t;->x(Landroid/content/Context;I)Ljava/lang/String;

    .line 1456
    .line 1457
    .line 1458
    move-result-object v3

    .line 1459
    :goto_32
    iget-object v15, v6, LK4/C;->l:Landroid/os/Bundle;

    .line 1460
    .line 1461
    if-eqz v15, :cond_59

    .line 1462
    .line 1463
    goto :goto_33

    .line 1464
    :cond_59
    sget-object v15, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 1465
    .line 1466
    :goto_33
    invoke-direct {v14, v3, v13, v15}, LJ4/t4;-><init>(Ljava/lang/String;ILandroid/os/Bundle;)V

    .line 1467
    .line 1468
    .line 1469
    move-object/from16 v19, v7

    .line 1470
    .line 1471
    move-object v15, v8

    .line 1472
    move-object v3, v12

    .line 1473
    move-wide/from16 v12, v28

    .line 1474
    .line 1475
    :goto_34
    invoke-static {v6, v3, v12, v13}, LJ4/t;->c(LK4/C;LK4/z;J)J

    .line 1476
    .line 1477
    .line 1478
    move-result-wide v7

    .line 1479
    invoke-static {v6, v3, v12, v13}, LJ4/t;->b(LK4/C;LK4/z;J)J

    .line 1480
    .line 1481
    .line 1482
    move-result-wide v35

    .line 1483
    move-object/from16 v21, v14

    .line 1484
    .line 1485
    move-object/from16 v25, v15

    .line 1486
    .line 1487
    invoke-static {v6, v3, v12, v13}, LJ4/t;->b(LK4/C;LK4/z;J)J

    .line 1488
    .line 1489
    .line 1490
    move-result-wide v14

    .line 1491
    move-object/from16 v46, v9

    .line 1492
    .line 1493
    move-object/from16 v74, v10

    .line 1494
    .line 1495
    invoke-static {v3}, LJ4/t;->d(LK4/z;)J

    .line 1496
    .line 1497
    .line 1498
    move-result-wide v9

    .line 1499
    invoke-static {v14, v15, v9, v10}, LJ4/k4;->b(JJ)I

    .line 1500
    .line 1501
    .line 1502
    move-result v37

    .line 1503
    invoke-static {v6, v3, v12, v13}, LJ4/t;->b(LK4/C;LK4/z;J)J

    .line 1504
    .line 1505
    .line 1506
    move-result-wide v9

    .line 1507
    invoke-static {v6, v3, v12, v13}, LJ4/t;->c(LK4/C;LK4/z;J)J

    .line 1508
    .line 1509
    .line 1510
    move-result-wide v14

    .line 1511
    sub-long v38, v9, v14

    .line 1512
    .line 1513
    if-nez v3, :cond_5b

    .line 1514
    .line 1515
    :cond_5a
    const/4 v9, 0x0

    .line 1516
    goto :goto_35

    .line 1517
    :cond_5b
    const-string v9, "android.media.metadata.ADVERTISEMENT"

    .line 1518
    .line 1519
    invoke-virtual {v3, v9}, LK4/z;->a(Ljava/lang/String;)J

    .line 1520
    .line 1521
    .line 1522
    move-result-wide v9

    .line 1523
    cmp-long v9, v9, v22

    .line 1524
    .line 1525
    if-eqz v9, :cond_5a

    .line 1526
    .line 1527
    const/4 v9, 0x1

    .line 1528
    :goto_35
    if-nez v6, :cond_5c

    .line 1529
    .line 1530
    sget-object v10, Lz3/E;->d:Lz3/E;

    .line 1531
    .line 1532
    goto :goto_36

    .line 1533
    :cond_5c
    new-instance v10, Lz3/E;

    .line 1534
    .line 1535
    iget v14, v6, LK4/C;->d:F

    .line 1536
    .line 1537
    invoke-direct {v10, v14}, Lz3/E;-><init>(F)V

    .line 1538
    .line 1539
    .line 1540
    :goto_36
    if-nez v1, :cond_5d

    .line 1541
    .line 1542
    sget-object v14, Lz3/f;->i:Lz3/f;

    .line 1543
    .line 1544
    :goto_37
    move-object/from16 v50, v14

    .line 1545
    .line 1546
    goto :goto_38

    .line 1547
    :cond_5d
    iget-object v14, v1, LK4/x$d;->b:Lz3/f;

    .line 1548
    .line 1549
    goto :goto_37

    .line 1550
    :goto_38
    if-nez v6, :cond_5e

    .line 1551
    .line 1552
    :goto_39
    const/16 v56, 0x0

    .line 1553
    .line 1554
    goto :goto_3a

    .line 1555
    :cond_5e
    iget v14, v6, LK4/C;->a:I

    .line 1556
    .line 1557
    packed-switch v14, :pswitch_data_1

    .line 1558
    .line 1559
    .line 1560
    :pswitch_2
    goto :goto_39

    .line 1561
    :pswitch_3
    const/16 v56, 0x1

    .line 1562
    .line 1563
    :goto_3a
    if-nez v6, :cond_60

    .line 1564
    .line 1565
    :cond_5f
    :pswitch_4
    const/4 v5, 0x1

    .line 1566
    goto :goto_3d

    .line 1567
    :cond_60
    :try_start_0
    invoke-static {v3}, LJ4/t;->d(LK4/z;)J

    .line 1568
    .line 1569
    .line 1570
    move-result-wide v14

    .line 1571
    const-wide v28, -0x7fffffffffffffffL    # -4.9E-324

    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    cmp-long v28, v14, v28

    .line 1577
    .line 1578
    if-nez v28, :cond_62

    .line 1579
    .line 1580
    :cond_61
    const/4 v12, 0x0

    .line 1581
    goto :goto_3b

    .line 1582
    :cond_62
    invoke-static {v6, v3, v12, v13}, LJ4/t;->c(LK4/C;LK4/z;J)J

    .line 1583
    .line 1584
    .line 1585
    move-result-wide v12

    .line 1586
    cmp-long v12, v12, v14

    .line 1587
    .line 1588
    if-ltz v12, :cond_61

    .line 1589
    .line 1590
    const/4 v12, 0x1

    .line 1591
    :goto_3b
    iget v13, v6, LK4/C;->a:I

    .line 1592
    .line 1593
    packed-switch v13, :pswitch_data_2

    .line 1594
    .line 1595
    .line 1596
    new-instance v12, LJ4/t$a;

    .line 1597
    .line 1598
    new-instance v14, Ljava/lang/StringBuilder;

    .line 1599
    .line 1600
    const-string v15, "Invalid state of PlaybackStateCompat: "

    .line 1601
    .line 1602
    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1603
    .line 1604
    .line 1605
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1606
    .line 1607
    .line 1608
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1609
    .line 1610
    .line 1611
    move-result-object v13

    .line 1612
    invoke-direct {v12, v13}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 1613
    .line 1614
    .line 1615
    throw v12
    :try_end_0
    .catch LJ4/t$a; {:try_start_0 .. :try_end_0} :catch_0

    .line 1616
    :pswitch_5
    const/4 v5, 0x2

    .line 1617
    goto :goto_3d

    .line 1618
    :cond_63
    :pswitch_6
    const/4 v5, 0x3

    .line 1619
    goto :goto_3d

    .line 1620
    :pswitch_7
    if-eqz v12, :cond_63

    .line 1621
    .line 1622
    :goto_3c
    move/from16 v5, v72

    .line 1623
    .line 1624
    goto :goto_3d

    .line 1625
    :pswitch_8
    if-eqz v12, :cond_5f

    .line 1626
    .line 1627
    goto :goto_3c

    .line 1628
    :goto_3d
    move/from16 v59, v5

    .line 1629
    .line 1630
    goto :goto_3e

    .line 1631
    :catch_0
    iget v12, v6, LK4/C;->a:I

    .line 1632
    .line 1633
    new-instance v13, Ljava/lang/StringBuilder;

    .line 1634
    .line 1635
    const-string v14, "Received invalid playback state "

    .line 1636
    .line 1637
    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1638
    .line 1639
    .line 1640
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1641
    .line 1642
    .line 1643
    const-string v12, " from package "

    .line 1644
    .line 1645
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1646
    .line 1647
    .line 1648
    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1649
    .line 1650
    .line 1651
    const-string v5, ". Keeping the previous state."

    .line 1652
    .line 1653
    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1654
    .line 1655
    .line 1656
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1657
    .line 1658
    .line 1659
    move-result-object v5

    .line 1660
    invoke-static {v5}, LC3/x;->d(Ljava/lang/String;)V

    .line 1661
    .line 1662
    .line 1663
    iget-object v5, v4, LJ4/o1$c;->a:LJ4/m4;

    .line 1664
    .line 1665
    iget v5, v5, LJ4/m4;->A:I

    .line 1666
    .line 1667
    goto :goto_3d

    .line 1668
    :goto_3e
    if-nez v6, :cond_65

    .line 1669
    .line 1670
    :cond_64
    const/16 v60, 0x0

    .line 1671
    .line 1672
    goto :goto_3f

    .line 1673
    :cond_65
    iget v5, v6, LK4/C;->a:I

    .line 1674
    .line 1675
    const/4 v12, 0x3

    .line 1676
    if-ne v5, v12, :cond_64

    .line 1677
    .line 1678
    const/16 v60, 0x1

    .line 1679
    .line 1680
    :goto_3f
    if-nez v1, :cond_66

    .line 1681
    .line 1682
    sget-object v5, Lz3/o;->e:Lz3/o;

    .line 1683
    .line 1684
    :goto_40
    move-object/from16 v53, v5

    .line 1685
    .line 1686
    goto :goto_44

    .line 1687
    :cond_66
    new-instance v5, Lz3/o$a;

    .line 1688
    .line 1689
    iget v12, v1, LK4/x$d;->a:I

    .line 1690
    .line 1691
    const/4 v15, 0x2

    .line 1692
    if-ne v12, v15, :cond_67

    .line 1693
    .line 1694
    const/4 v12, 0x1

    .line 1695
    goto :goto_41

    .line 1696
    :cond_67
    const/4 v12, 0x0

    .line 1697
    :goto_41
    invoke-direct {v5, v12}, Lz3/o$a;-><init>(I)V

    .line 1698
    .line 1699
    .line 1700
    iget v13, v1, LK4/x$d;->d:I

    .line 1701
    .line 1702
    iput v13, v5, Lz3/o$a;->c:I

    .line 1703
    .line 1704
    iget-object v13, v1, LK4/x$d;->f:Ljava/lang/String;

    .line 1705
    .line 1706
    if-nez v12, :cond_69

    .line 1707
    .line 1708
    if-nez v13, :cond_68

    .line 1709
    .line 1710
    goto :goto_42

    .line 1711
    :cond_68
    const/4 v12, 0x0

    .line 1712
    goto :goto_43

    .line 1713
    :cond_69
    :goto_42
    const/4 v12, 0x1

    .line 1714
    :goto_43
    invoke-static {v12}, LF3/m;->n(Z)V

    .line 1715
    .line 1716
    .line 1717
    iput-object v13, v5, Lz3/o$a;->d:Ljava/lang/String;

    .line 1718
    .line 1719
    invoke-virtual {v5}, Lz3/o$a;->a()Lz3/o;

    .line 1720
    .line 1721
    .line 1722
    move-result-object v5

    .line 1723
    goto :goto_40

    .line 1724
    :goto_44
    if-nez v1, :cond_6a

    .line 1725
    .line 1726
    const/16 v54, 0x0

    .line 1727
    .line 1728
    goto :goto_45

    .line 1729
    :cond_6a
    iget v5, v1, LK4/x$d;->e:I

    .line 1730
    .line 1731
    move/from16 v54, v5

    .line 1732
    .line 1733
    :goto_45
    if-nez v1, :cond_6c

    .line 1734
    .line 1735
    :cond_6b
    const/16 v55, 0x0

    .line 1736
    .line 1737
    goto :goto_46

    .line 1738
    :cond_6c
    iget v1, v1, LK4/x$d;->e:I

    .line 1739
    .line 1740
    if-nez v1, :cond_6b

    .line 1741
    .line 1742
    const/16 v55, 0x1

    .line 1743
    .line 1744
    :goto_46
    iget-object v1, v4, LJ4/o1$c;->a:LJ4/m4;

    .line 1745
    .line 1746
    iget-wide v4, v1, LJ4/m4;->C:J

    .line 1747
    .line 1748
    invoke-virtual/range {v26 .. v26}, LJ4/o4;->o()I

    .line 1749
    .line 1750
    .line 1751
    move-result v12

    .line 1752
    move/from16 v13, v27

    .line 1753
    .line 1754
    if-lt v13, v12, :cond_6d

    .line 1755
    .line 1756
    move-object/from16 v12, v26

    .line 1757
    .line 1758
    const/4 v14, 0x0

    .line 1759
    goto :goto_47

    .line 1760
    :cond_6d
    move-object/from16 v12, v26

    .line 1761
    .line 1762
    invoke-virtual {v12, v13}, LJ4/o4;->s(I)LJ4/o4$a;

    .line 1763
    .line 1764
    .line 1765
    move-result-object v14

    .line 1766
    iget-object v14, v14, LJ4/o4$a;->a:Lz3/w;

    .line 1767
    .line 1768
    :goto_47
    invoke-static {v13, v14, v7, v8, v9}, LJ4/o1;->g(ILz3/w;JZ)Lz3/F$d;

    .line 1769
    .line 1770
    .line 1771
    move-result-object v29

    .line 1772
    new-instance v28, LJ4/u4;

    .line 1773
    .line 1774
    move-wide/from16 v33, v32

    .line 1775
    .line 1776
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1777
    .line 1778
    .line 1779
    move-result-wide v31

    .line 1780
    const-wide v40, -0x7fffffffffffffffL    # -4.9E-324

    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    move-wide/from16 v42, v33

    .line 1786
    .line 1787
    move-wide/from16 v44, v35

    .line 1788
    .line 1789
    move/from16 v30, v9

    .line 1790
    .line 1791
    invoke-direct/range {v28 .. v45}, LJ4/u4;-><init>(Lz3/F$d;ZJJJIJJJJ)V

    .line 1792
    .line 1793
    .line 1794
    move-object/from16 v37, v28

    .line 1795
    .line 1796
    new-instance v34, LJ4/m4;

    .line 1797
    .line 1798
    sget-object v38, LJ4/u4;->k:Lz3/F$d;

    .line 1799
    .line 1800
    sget-object v44, Lz3/W;->d:Lz3/W;

    .line 1801
    .line 1802
    sget-object v52, LB3/c;->d:LB3/c;

    .line 1803
    .line 1804
    sget-object v69, Lz3/Q;->b:Lz3/Q;

    .line 1805
    .line 1806
    sget-object v70, Lz3/P;->J:Lz3/P;

    .line 1807
    .line 1808
    iget-wide v7, v1, LJ4/m4;->D:J

    .line 1809
    .line 1810
    iget-wide v13, v1, LJ4/m4;->E:J

    .line 1811
    .line 1812
    const/16 v36, 0x0

    .line 1813
    .line 1814
    const/16 v40, 0x0

    .line 1815
    .line 1816
    move-object/from16 v35, v46

    .line 1817
    .line 1818
    const/16 v46, 0x0

    .line 1819
    .line 1820
    const/high16 v48, 0x3f800000    # 1.0f

    .line 1821
    .line 1822
    const/high16 v49, 0x3f800000    # 1.0f

    .line 1823
    .line 1824
    const/16 v51, 0x0

    .line 1825
    .line 1826
    const/16 v57, 0x1

    .line 1827
    .line 1828
    const/16 v58, 0x0

    .line 1829
    .line 1830
    const/16 v61, 0x0

    .line 1831
    .line 1832
    move-object/from16 v39, v38

    .line 1833
    .line 1834
    move-wide/from16 v63, v4

    .line 1835
    .line 1836
    move-wide/from16 v65, v7

    .line 1837
    .line 1838
    move-object/from16 v41, v10

    .line 1839
    .line 1840
    move-object/from16 v45, v12

    .line 1841
    .line 1842
    move-wide/from16 v67, v13

    .line 1843
    .line 1844
    move/from16 v42, v16

    .line 1845
    .line 1846
    move/from16 v43, v20

    .line 1847
    .line 1848
    invoke-direct/range {v34 .. v70}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 1849
    .line 1850
    .line 1851
    move/from16 v1, v42

    .line 1852
    .line 1853
    new-instance v36, LJ4/o1$c;

    .line 1854
    .line 1855
    iget-object v4, v2, LJ4/o1$d;->h:Landroid/os/Bundle;

    .line 1856
    .line 1857
    move-object/from16 v41, v4

    .line 1858
    .line 1859
    move-object/from16 v40, v11

    .line 1860
    .line 1861
    move-object/from16 v38, v19

    .line 1862
    .line 1863
    move-object/from16 v42, v21

    .line 1864
    .line 1865
    move-object/from16 v39, v25

    .line 1866
    .line 1867
    move-object/from16 v37, v34

    .line 1868
    .line 1869
    invoke-direct/range {v36 .. v42}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 1870
    .line 1871
    .line 1872
    iget-object v4, v0, LJ4/o1;->m:LJ4/o1$d;

    .line 1873
    .line 1874
    iget-object v5, v0, LJ4/o1;->p:LJ4/o1$c;

    .line 1875
    .line 1876
    invoke-virtual {v0}, LJ4/o1;->h()LJ4/B;

    .line 1877
    .line 1878
    .line 1879
    move-result-object v7

    .line 1880
    iget-wide v7, v7, LJ4/B;->f:J

    .line 1881
    .line 1882
    iget-object v9, v5, LJ4/o1$c;->a:LJ4/m4;

    .line 1883
    .line 1884
    iget-object v9, v9, LJ4/m4;->j:Lz3/M;

    .line 1885
    .line 1886
    invoke-virtual {v9}, Lz3/M;->p()Z

    .line 1887
    .line 1888
    .line 1889
    move-result v9

    .line 1890
    invoke-virtual {v12}, Lz3/M;->p()Z

    .line 1891
    .line 1892
    .line 1893
    move-result v10

    .line 1894
    if-eqz v9, :cond_6e

    .line 1895
    .line 1896
    if-eqz v10, :cond_6e

    .line 1897
    .line 1898
    const/4 v1, 0x0

    .line 1899
    const/4 v7, 0x0

    .line 1900
    :goto_48
    const/16 v17, 0x1

    .line 1901
    .line 1902
    goto/16 :goto_4e

    .line 1903
    .line 1904
    :cond_6e
    if-eqz v9, :cond_6f

    .line 1905
    .line 1906
    if-nez v10, :cond_6f

    .line 1907
    .line 1908
    const/16 v18, 0x0

    .line 1909
    .line 1910
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1911
    .line 1912
    .line 1913
    move-result-object v7

    .line 1914
    const/16 v73, 0x3

    .line 1915
    .line 1916
    invoke-static/range {v73 .. v73}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1917
    .line 1918
    .line 1919
    move-result-object v1

    .line 1920
    goto :goto_48

    .line 1921
    :cond_6f
    iget-object v5, v5, LJ4/o1$c;->a:LJ4/m4;

    .line 1922
    .line 1923
    invoke-virtual {v5}, LJ4/m4;->s()Lz3/w;

    .line 1924
    .line 1925
    .line 1926
    move-result-object v5

    .line 1927
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1928
    .line 1929
    .line 1930
    iget-object v9, v12, LJ4/o4;->f:LJ4/o4$a;

    .line 1931
    .line 1932
    if-eqz v9, :cond_70

    .line 1933
    .line 1934
    iget-object v9, v9, LJ4/o4$a;->a:Lz3/w;

    .line 1935
    .line 1936
    invoke-virtual {v5, v9}, Lz3/w;->equals(Ljava/lang/Object;)Z

    .line 1937
    .line 1938
    .line 1939
    move-result v9

    .line 1940
    if-eqz v9, :cond_70

    .line 1941
    .line 1942
    goto :goto_4a

    .line 1943
    :cond_70
    const/4 v9, 0x0

    .line 1944
    :goto_49
    iget-object v10, v12, LJ4/o4;->e:LUf/E;

    .line 1945
    .line 1946
    invoke-virtual {v10}, Ljava/util/AbstractCollection;->size()I

    .line 1947
    .line 1948
    .line 1949
    move-result v11

    .line 1950
    if-ge v9, v11, :cond_72

    .line 1951
    .line 1952
    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1953
    .line 1954
    .line 1955
    move-result-object v10

    .line 1956
    check-cast v10, LJ4/o4$a;

    .line 1957
    .line 1958
    iget-object v10, v10, LJ4/o4$a;->a:Lz3/w;

    .line 1959
    .line 1960
    invoke-virtual {v5, v10}, Lz3/w;->equals(Ljava/lang/Object;)Z

    .line 1961
    .line 1962
    .line 1963
    move-result v10

    .line 1964
    if-eqz v10, :cond_71

    .line 1965
    .line 1966
    :goto_4a
    const/4 v9, 0x1

    .line 1967
    goto :goto_4b

    .line 1968
    :cond_71
    const/16 v17, 0x1

    .line 1969
    .line 1970
    add-int/lit8 v9, v9, 0x1

    .line 1971
    .line 1972
    goto :goto_49

    .line 1973
    :cond_72
    const/4 v9, 0x0

    .line 1974
    :goto_4b
    if-nez v9, :cond_73

    .line 1975
    .line 1976
    invoke-static/range {v72 .. v72}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1977
    .line 1978
    .line 1979
    move-result-object v7

    .line 1980
    const/16 v73, 0x3

    .line 1981
    .line 1982
    invoke-static/range {v73 .. v73}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1983
    .line 1984
    .line 1985
    move-result-object v1

    .line 1986
    goto :goto_48

    .line 1987
    :cond_73
    invoke-virtual/range {v34 .. v34}, LJ4/m4;->s()Lz3/w;

    .line 1988
    .line 1989
    .line 1990
    move-result-object v9

    .line 1991
    invoke-virtual {v5, v9}, Lz3/w;->equals(Ljava/lang/Object;)Z

    .line 1992
    .line 1993
    .line 1994
    move-result v5

    .line 1995
    if-eqz v5, :cond_76

    .line 1996
    .line 1997
    iget-object v5, v4, LJ4/o1$d;->b:LK4/C;

    .line 1998
    .line 1999
    iget-object v4, v4, LJ4/o1$d;->c:LK4/z;

    .line 2000
    .line 2001
    invoke-static {v5, v4, v7, v8}, LJ4/t;->c(LK4/C;LK4/z;J)J

    .line 2002
    .line 2003
    .line 2004
    move-result-wide v4

    .line 2005
    invoke-static {v6, v3, v7, v8}, LJ4/t;->c(LK4/C;LK4/z;J)J

    .line 2006
    .line 2007
    .line 2008
    move-result-wide v6

    .line 2009
    cmp-long v3, v6, v22

    .line 2010
    .line 2011
    if-nez v3, :cond_74

    .line 2012
    .line 2013
    const/4 v15, 0x1

    .line 2014
    if-ne v1, v15, :cond_74

    .line 2015
    .line 2016
    const/16 v18, 0x0

    .line 2017
    .line 2018
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2019
    .line 2020
    .line 2021
    move-result-object v7

    .line 2022
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2023
    .line 2024
    .line 2025
    move-result-object v1

    .line 2026
    move-object/from16 v24, v1

    .line 2027
    .line 2028
    goto :goto_4d

    .line 2029
    :cond_74
    sub-long/2addr v4, v6

    .line 2030
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(J)J

    .line 2031
    .line 2032
    .line 2033
    move-result-wide v3

    .line 2034
    const-wide/16 v5, 0x64

    .line 2035
    .line 2036
    cmp-long v1, v3, v5

    .line 2037
    .line 2038
    if-lez v1, :cond_75

    .line 2039
    .line 2040
    invoke-static/range {v71 .. v71}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2041
    .line 2042
    .line 2043
    move-result-object v1

    .line 2044
    move-object v7, v1

    .line 2045
    :goto_4c
    const/16 v24, 0x0

    .line 2046
    .line 2047
    goto :goto_4d

    .line 2048
    :cond_75
    const/4 v7, 0x0

    .line 2049
    goto :goto_4c

    .line 2050
    :goto_4d
    move-object/from16 v1, v24

    .line 2051
    .line 2052
    goto/16 :goto_48

    .line 2053
    .line 2054
    :cond_76
    const/16 v18, 0x0

    .line 2055
    .line 2056
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2057
    .line 2058
    .line 2059
    move-result-object v7

    .line 2060
    const/16 v17, 0x1

    .line 2061
    .line 2062
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2063
    .line 2064
    .line 2065
    move-result-object v1

    .line 2066
    :goto_4e
    invoke-static {v7, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 2067
    .line 2068
    .line 2069
    move-result-object v1

    .line 2070
    iget-object v3, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 2071
    .line 2072
    move-object v5, v3

    .line 2073
    check-cast v5, Ljava/lang/Integer;

    .line 2074
    .line 2075
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 2076
    .line 2077
    move-object v6, v1

    .line 2078
    check-cast v6, Ljava/lang/Integer;

    .line 2079
    .line 2080
    const/4 v3, 0x1

    .line 2081
    move/from16 v1, p1

    .line 2082
    .line 2083
    move-object/from16 v4, v36

    .line 2084
    .line 2085
    invoke-virtual/range {v0 .. v6}, LJ4/o1;->u0(ZLJ4/o1$d;ZLJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 2086
    .line 2087
    .line 2088
    iget-boolean v1, v0, LJ4/o1;->o:Z

    .line 2089
    .line 2090
    if-eqz v1, :cond_78

    .line 2091
    .line 2092
    const/4 v1, 0x0

    .line 2093
    iput-boolean v1, v0, LJ4/o1;->o:Z

    .line 2094
    .line 2095
    invoke-virtual {v0}, LJ4/o1;->h()LJ4/B;

    .line 2096
    .line 2097
    .line 2098
    move-result-object v2

    .line 2099
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2100
    .line 2101
    .line 2102
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2103
    .line 2104
    .line 2105
    move-result-object v3

    .line 2106
    iget-object v4, v2, LJ4/B;->e:Landroid/os/Handler;

    .line 2107
    .line 2108
    invoke-virtual {v4}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 2109
    .line 2110
    .line 2111
    move-result-object v4

    .line 2112
    if-ne v3, v4, :cond_77

    .line 2113
    .line 2114
    move/from16 v7, v17

    .line 2115
    .line 2116
    goto :goto_4f

    .line 2117
    :cond_77
    move v7, v1

    .line 2118
    :goto_4f
    invoke-static {v7}, LF3/m;->y(Z)V

    .line 2119
    .line 2120
    .line 2121
    invoke-virtual {v0}, LJ4/o1;->h()LJ4/B;

    .line 2122
    .line 2123
    .line 2124
    move-result-object v0

    .line 2125
    iget-object v1, v2, LJ4/B;->d:LJ4/B$a;

    .line 2126
    .line 2127
    move-object/from16 v2, v74

    .line 2128
    .line 2129
    invoke-interface {v1, v0, v2}, LJ4/B$a;->u(LJ4/B;Landroid/os/Bundle;)V

    .line 2130
    .line 2131
    .line 2132
    :cond_78
    :goto_50
    return-void

    .line 2133
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 2134
    .line 2135
    .line 2136
    .line 2137
    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    :pswitch_data_1
    .packed-switch 0x3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_3
        :pswitch_3
        :pswitch_3
    .end packed-switch

    .line 2156
    .line 2157
    .line 2158
    .line 2159
    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_4
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_5
        :pswitch_5
        :pswitch_5
    .end packed-switch

    .line 2178
    .line 2179
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    :array_0
    .array-data 4
        0x17
        0x11
        0x12
        0x10
        0x15
        0x20
    .end array-data
.end method

.method public final i0()Lz3/y;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    invoke-virtual {p0}, LJ4/m4;->s()Lz3/w;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Lz3/y;->L:Lz3/y;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    .line 15
    .line 16
    return-object p0
.end method

.method public final isLoading()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final isPlaying()Z
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-boolean p0, p0, LJ4/m4;->x:Z

    .line 6
    .line 7
    return p0
.end method

.method public final isPlayingAd()Z
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/m4;->c:LJ4/u4;

    .line 6
    .line 7
    iget-boolean p0, p0, LJ4/u4;->b:Z

    .line 8
    .line 9
    return p0
.end method

.method public final j(F)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LJ4/o1;->getPlaybackParameters()Lz3/E;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v0, v0, Lz3/E;->a:F

    .line 6
    .line 7
    cmpl-float v0, p1, v0

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v1, LJ4/o1$c;

    .line 12
    .line 13
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 14
    .line 15
    iget-object v0, v0, LJ4/o1$c;->a:LJ4/m4;

    .line 16
    .line 17
    new-instance v2, Lz3/E;

    .line 18
    .line 19
    invoke-direct {v2, p1}, Lz3/E;-><init>(F)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v2}, LJ4/m4;->e(Lz3/E;)LJ4/m4;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 27
    .line 28
    iget-object v3, v0, LJ4/o1$c;->b:LJ4/s4;

    .line 29
    .line 30
    iget-object v6, v0, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    iget-object v4, v0, LJ4/o1$c;->c:Lz3/F$a;

    .line 34
    .line 35
    iget-object v5, v0, LJ4/o1$c;->d:LUf/E;

    .line 36
    .line 37
    invoke-direct/range {v1 .. v7}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 38
    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    invoke-virtual {p0, v1, v0, v0}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 45
    .line 46
    invoke-virtual {p0}, LK4/x;->d()LK4/x$h;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    const/4 v0, 0x0

    .line 51
    cmpl-float v0, p1, v0

    .line 52
    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    iget-object p0, p0, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Landroid/media/session/MediaController$TransportControls;->setPlaybackSpeed(F)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 62
    .line 63
    const-string p1, "speed must not be zero"

    .line 64
    .line 65
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p0
.end method

.method public final j0(Ljava/util/List;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1, v0, v1, v2}, LJ4/o1;->T(Ljava/util/List;IJ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final k()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LJ4/o1;->l:Z

    .line 2
    .line 3
    return p0
.end method

.method public final k0()J
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-wide v0, p0, LJ4/m4;->C:J

    .line 6
    .line 7
    return-wide v0
.end method

.method public final l()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x7fffffff

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, LJ4/o1;->v(II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public l0()LJ4/s4;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->b:LJ4/s4;

    .line 4
    .line 5
    return-object p0
.end method

.method public final m(Lz3/F$c;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->d:LC3/w;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LC3/w;->e(Lz3/F$c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final m0()Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 4
    .line 5
    return-object p0
.end method

.method public final n()V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 2
    .line 3
    invoke-virtual {p0}, LK4/x;->d()LK4/x$h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p0, p0, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/media/session/MediaController$TransportControls;->skipToPrevious()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final n0()V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/o1;->c:LJ4/w4;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/w4;->a:LJ4/w4$a;

    .line 4
    .line 5
    invoke-interface {v1}, LJ4/w4$a;->getType()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, LJ4/w4;->a:LJ4/w4$a;

    .line 12
    .line 13
    invoke-interface {v0}, LJ4/w4$a;->w()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    check-cast v0, LK4/A$h;

    .line 21
    .line 22
    invoke-virtual {p0}, LJ4/o1;->h()LJ4/B;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    new-instance v2, LJ4/g1;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-direct {v2, p0, v3, v0}, LJ4/g1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v2}, LJ4/B;->p0(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, LJ4/o1;->h()LJ4/B;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object v0, v0, LJ4/B;->e:Landroid/os/Handler;

    .line 40
    .line 41
    new-instance v1, LJ4/c;

    .line 42
    .line 43
    const/4 v2, 0x1

    .line 44
    invoke-direct {v1, p0, v2}, LJ4/c;-><init>(Ljava/lang/Object;I)V

    .line 45
    .line 46
    .line 47
    const-wide/16 v2, 0x1f4

    .line 48
    .line 49
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_0
    invoke-virtual {p0}, LJ4/o1;->h()LJ4/B;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    new-instance v1, LJ4/k1;

    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    invoke-direct {v1, p0, v2}, LJ4/k1;-><init>(Ljava/lang/Object;I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, LJ4/B;->p0(Ljava/lang/Runnable;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final o(IZ)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LJ4/o1;->d0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eq p2, v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LJ4/o1;->J()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    new-instance v1, LJ4/o1$c;

    .line 12
    .line 13
    iget-object v2, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 14
    .line 15
    iget-object v2, v2, LJ4/o1$c;->a:LJ4/m4;

    .line 16
    .line 17
    invoke-virtual {v2, v0, p2}, LJ4/m4;->c(IZ)LJ4/m4;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 22
    .line 23
    iget-object v3, v0, LJ4/o1$c;->b:LJ4/s4;

    .line 24
    .line 25
    iget-object v6, v0, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 26
    .line 27
    const/4 v7, 0x0

    .line 28
    iget-object v4, v0, LJ4/o1$c;->c:Lz3/F$a;

    .line 29
    .line 30
    iget-object v5, v0, LJ4/o1$c;->d:LUf/E;

    .line 31
    .line 32
    invoke-direct/range {v1 .. v7}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p0, v1, v0, v0}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    if-eqz p2, :cond_1

    .line 40
    .line 41
    const/16 p2, -0x64

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/16 p2, 0x64

    .line 45
    .line 46
    :goto_0
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 47
    .line 48
    iget-object p0, p0, LK4/x;->a:LK4/x$c;

    .line 49
    .line 50
    iget-object p0, p0, LK4/x$b;->a:Landroid/media/session/MediaController;

    .line 51
    .line 52
    invoke-virtual {p0, p2, p1}, Landroid/media/session/MediaController;->adjustVolume(II)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final o0()LUf/E;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUf/E<",
            "LJ4/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o1$c;->d:LUf/E;

    .line 4
    .line 5
    return-object p0
.end method

.method public final p()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LJ4/o1;->z(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public p0(LJ4/r4;Landroid/os/Bundle;)LZf/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/r4;",
            "Landroid/os/Bundle;",
            ")",
            "LZf/q<",
            "LJ4/v4;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ4/o1;->i:LK4/x;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p2}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p1, LJ4/r4;->c:Landroid/os/Bundle;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    move-object p2, v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v1}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    new-instance v0, Landroid/os/Bundle;

    .line 23
    .line 24
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 28
    .line 29
    .line 30
    move-object p2, v0

    .line 31
    :goto_0
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 32
    .line 33
    invoke-virtual {p0}, LK4/x;->d()LK4/x$h;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    iget-object p1, p1, LJ4/r4;->b:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p0, p1, p2}, LK4/x$f;->a(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 40
    .line 41
    .line 42
    new-instance p0, LJ4/v4;

    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    invoke-direct {p0, p1}, LJ4/v4;-><init>(I)V

    .line 46
    .line 47
    .line 48
    invoke-static {p0}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :cond_2
    const/16 p0, -0x64

    .line 54
    .line 55
    invoke-static {p0}, LF9/i;->e(I)LZf/o;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0
.end method

.method public final pause()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LJ4/o1;->setPlayWhenReady(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final play()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LJ4/o1;->setPlayWhenReady(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final prepare()V
    .locals 10

    .line 1
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget v1, v0, LJ4/m4;->A:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    new-instance v3, LJ4/o1$c;

    .line 12
    .line 13
    iget-object v1, v0, LJ4/m4;->j:Lz3/M;

    .line 14
    .line 15
    invoke-virtual {v1}, Lz3/M;->p()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v1, 0x2

    .line 24
    :goto_0
    const/4 v2, 0x0

    .line 25
    invoke-virtual {v0, v1, v2}, LJ4/m4;->f(ILz3/D;)LJ4/m4;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 30
    .line 31
    iget-object v5, v0, LJ4/o1$c;->b:LJ4/s4;

    .line 32
    .line 33
    iget-object v6, v0, LJ4/o1$c;->c:Lz3/F$a;

    .line 34
    .line 35
    iget-object v7, v0, LJ4/o1$c;->d:LUf/E;

    .line 36
    .line 37
    iget-object v8, v0, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 38
    .line 39
    const/4 v9, 0x0

    .line 40
    invoke-direct/range {v3 .. v9}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v3, v2, v2}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 47
    .line 48
    invoke-static {v0}, LJ4/o1;->d(LJ4/o1$c;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0}, LJ4/o1;->r0()V

    .line 55
    .line 56
    .line 57
    :cond_2
    :goto_1
    return-void
.end method

.method public final q(I)V
    .locals 10

    .line 1
    invoke-virtual {p0}, LJ4/o1;->J()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, LJ4/o1;->Q()Lz3/o;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v1, v1, Lz3/o;->c:I

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    add-int/lit8 v3, v0, 0x1

    .line 15
    .line 16
    if-gt v3, v1, :cond_1

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, LJ4/o1;->d0()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    new-instance v3, LJ4/o1$c;

    .line 23
    .line 24
    iget-object v4, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 25
    .line 26
    iget-object v4, v4, LJ4/o1$c;->a:LJ4/m4;

    .line 27
    .line 28
    add-int/2addr v0, v2

    .line 29
    invoke-virtual {v4, v0, v1}, LJ4/m4;->c(IZ)LJ4/m4;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 34
    .line 35
    iget-object v5, v0, LJ4/o1$c;->b:LJ4/s4;

    .line 36
    .line 37
    iget-object v8, v0, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 38
    .line 39
    const/4 v9, 0x0

    .line 40
    iget-object v6, v0, LJ4/o1$c;->c:Lz3/F$a;

    .line 41
    .line 42
    iget-object v7, v0, LJ4/o1$c;->d:LUf/E;

    .line 43
    .line 44
    invoke-direct/range {v3 .. v9}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 45
    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    invoke-virtual {p0, v3, v0, v0}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 52
    .line 53
    iget-object p0, p0, LK4/x;->a:LK4/x$c;

    .line 54
    .line 55
    iget-object p0, p0, LK4/x$b;->a:Landroid/media/session/MediaController;

    .line 56
    .line 57
    invoke-virtual {p0, v2, p1}, Landroid/media/session/MediaController;->adjustVolume(II)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public final q0()Landroid/os/Bundle;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->g:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object p0
.end method

.method public final r(Lz3/w;)V
    .locals 2

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0, v1}, LJ4/o1;->W(Lz3/w;J)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final r0()V
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LJ4/o1;->s:Z

    .line 3
    .line 4
    new-instance v0, Lz3/M$d;

    .line 5
    .line 6
    invoke-direct {v0}, Lz3/M$d;-><init>()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 10
    .line 11
    iget-object v1, v1, LJ4/o1$c;->a:LJ4/m4;

    .line 12
    .line 13
    iget-object v2, v1, LJ4/m4;->j:Lz3/M;

    .line 14
    .line 15
    check-cast v2, LJ4/o4;

    .line 16
    .line 17
    iget-object v1, v1, LJ4/m4;->c:LJ4/u4;

    .line 18
    .line 19
    iget-object v1, v1, LJ4/u4;->a:Lz3/F$d;

    .line 20
    .line 21
    iget v1, v1, Lz3/F$d;->b:I

    .line 22
    .line 23
    const-wide/16 v3, 0x0

    .line 24
    .line 25
    invoke-virtual {v2, v1, v0, v3, v4}, LJ4/o4;->m(ILz3/M$d;J)Lz3/M$d;

    .line 26
    .line 27
    .line 28
    iget-object v5, v0, Lz3/M$d;->c:Lz3/w;

    .line 29
    .line 30
    invoke-virtual {v2, v1}, LJ4/o4;->r(I)J

    .line 31
    .line 32
    .line 33
    move-result-wide v6

    .line 34
    const-wide/16 v8, -0x1

    .line 35
    .line 36
    cmp-long v6, v6, v8

    .line 37
    .line 38
    if-eqz v6, :cond_1

    .line 39
    .line 40
    iget-object v5, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 41
    .line 42
    iget-object v5, v5, LJ4/o1$c;->a:LJ4/m4;

    .line 43
    .line 44
    iget-boolean v5, v5, LJ4/m4;->v:Z

    .line 45
    .line 46
    if-eqz v5, :cond_0

    .line 47
    .line 48
    iget-object v5, p0, LJ4/o1;->i:LK4/x;

    .line 49
    .line 50
    invoke-virtual {v5}, LK4/x;->d()LK4/x$h;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    iget-object v5, v5, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 55
    .line 56
    invoke-virtual {v5}, Landroid/media/session/MediaController$TransportControls;->play()V

    .line 57
    .line 58
    .line 59
    goto/16 :goto_0

    .line 60
    .line 61
    :cond_0
    iget-object v5, p0, LJ4/o1;->i:LK4/x;

    .line 62
    .line 63
    invoke-virtual {v5}, LK4/x;->d()LK4/x$h;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    iget-object v5, v5, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 68
    .line 69
    invoke-virtual {v5}, Landroid/media/session/MediaController$TransportControls;->prepare()V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_0

    .line 73
    .line 74
    :cond_1
    iget-object v6, v5, Lz3/w;->f:Lz3/w$h;

    .line 75
    .line 76
    iget-object v7, v6, Lz3/w$h;->a:Landroid/net/Uri;

    .line 77
    .line 78
    if-eqz v7, :cond_5

    .line 79
    .line 80
    iget-object v5, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 81
    .line 82
    iget-object v5, v5, LJ4/o1$c;->a:LJ4/m4;

    .line 83
    .line 84
    iget-boolean v5, v5, LJ4/m4;->v:Z

    .line 85
    .line 86
    if-eqz v5, :cond_3

    .line 87
    .line 88
    iget-object v5, p0, LJ4/o1;->i:LK4/x;

    .line 89
    .line 90
    invoke-virtual {v5}, LK4/x;->d()LK4/x$h;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    iget-object v7, v6, Lz3/w$h;->a:Landroid/net/Uri;

    .line 95
    .line 96
    iget-object v6, v6, Lz3/w$h;->c:Landroid/os/Bundle;

    .line 97
    .line 98
    if-nez v6, :cond_2

    .line 99
    .line 100
    sget-object v6, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 101
    .line 102
    :cond_2
    iget-object v5, v5, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 103
    .line 104
    invoke-virtual {v5, v7, v6}, Landroid/media/session/MediaController$TransportControls;->playFromUri(Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_0

    .line 108
    .line 109
    :cond_3
    iget-object v5, p0, LJ4/o1;->i:LK4/x;

    .line 110
    .line 111
    invoke-virtual {v5}, LK4/x;->d()LK4/x$h;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    iget-object v7, v6, Lz3/w$h;->a:Landroid/net/Uri;

    .line 116
    .line 117
    iget-object v6, v6, Lz3/w$h;->c:Landroid/os/Bundle;

    .line 118
    .line 119
    if-nez v6, :cond_4

    .line 120
    .line 121
    sget-object v6, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 122
    .line 123
    :cond_4
    iget-object v5, v5, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 124
    .line 125
    invoke-virtual {v5, v7, v6}, Landroid/media/session/MediaController$TransportControls;->prepareFromUri(Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_5
    iget-object v7, v6, Lz3/w$h;->b:Ljava/lang/String;

    .line 130
    .line 131
    if-eqz v7, :cond_9

    .line 132
    .line 133
    iget-object v5, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 134
    .line 135
    iget-object v5, v5, LJ4/o1$c;->a:LJ4/m4;

    .line 136
    .line 137
    iget-boolean v5, v5, LJ4/m4;->v:Z

    .line 138
    .line 139
    if-eqz v5, :cond_7

    .line 140
    .line 141
    iget-object v5, p0, LJ4/o1;->i:LK4/x;

    .line 142
    .line 143
    invoke-virtual {v5}, LK4/x;->d()LK4/x$h;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    iget-object v7, v6, Lz3/w$h;->b:Ljava/lang/String;

    .line 148
    .line 149
    iget-object v6, v6, Lz3/w$h;->c:Landroid/os/Bundle;

    .line 150
    .line 151
    if-nez v6, :cond_6

    .line 152
    .line 153
    sget-object v6, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 154
    .line 155
    :cond_6
    iget-object v5, v5, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 156
    .line 157
    invoke-virtual {v5, v7, v6}, Landroid/media/session/MediaController$TransportControls;->playFromSearch(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 158
    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_7
    iget-object v5, p0, LJ4/o1;->i:LK4/x;

    .line 162
    .line 163
    invoke-virtual {v5}, LK4/x;->d()LK4/x$h;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    iget-object v7, v6, Lz3/w$h;->b:Ljava/lang/String;

    .line 168
    .line 169
    iget-object v6, v6, Lz3/w$h;->c:Landroid/os/Bundle;

    .line 170
    .line 171
    if-nez v6, :cond_8

    .line 172
    .line 173
    sget-object v6, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 174
    .line 175
    :cond_8
    iget-object v5, v5, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 176
    .line 177
    invoke-virtual {v5, v7, v6}, Landroid/media/session/MediaController$TransportControls;->prepareFromSearch(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 178
    .line 179
    .line 180
    goto :goto_0

    .line 181
    :cond_9
    iget-object v7, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 182
    .line 183
    iget-object v7, v7, LJ4/o1$c;->a:LJ4/m4;

    .line 184
    .line 185
    iget-boolean v7, v7, LJ4/m4;->v:Z

    .line 186
    .line 187
    iget-object v5, v5, Lz3/w;->a:Ljava/lang/String;

    .line 188
    .line 189
    if-eqz v7, :cond_b

    .line 190
    .line 191
    iget-object v7, p0, LJ4/o1;->i:LK4/x;

    .line 192
    .line 193
    invoke-virtual {v7}, LK4/x;->d()LK4/x$h;

    .line 194
    .line 195
    .line 196
    move-result-object v7

    .line 197
    iget-object v6, v6, Lz3/w$h;->c:Landroid/os/Bundle;

    .line 198
    .line 199
    if-nez v6, :cond_a

    .line 200
    .line 201
    sget-object v6, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 202
    .line 203
    :cond_a
    iget-object v7, v7, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 204
    .line 205
    invoke-virtual {v7, v5, v6}, Landroid/media/session/MediaController$TransportControls;->playFromMediaId(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 206
    .line 207
    .line 208
    goto :goto_0

    .line 209
    :cond_b
    iget-object v7, p0, LJ4/o1;->i:LK4/x;

    .line 210
    .line 211
    invoke-virtual {v7}, LK4/x;->d()LK4/x$h;

    .line 212
    .line 213
    .line 214
    move-result-object v7

    .line 215
    iget-object v6, v6, Lz3/w$h;->c:Landroid/os/Bundle;

    .line 216
    .line 217
    if-nez v6, :cond_c

    .line 218
    .line 219
    sget-object v6, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 220
    .line 221
    :cond_c
    iget-object v7, v7, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 222
    .line 223
    invoke-virtual {v7, v5, v6}, Landroid/media/session/MediaController$TransportControls;->prepareFromMediaId(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 224
    .line 225
    .line 226
    :goto_0
    iget-object v5, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 227
    .line 228
    iget-object v5, v5, LJ4/o1$c;->a:LJ4/m4;

    .line 229
    .line 230
    iget-object v5, v5, LJ4/m4;->c:LJ4/u4;

    .line 231
    .line 232
    iget-object v5, v5, LJ4/u4;->a:Lz3/F$d;

    .line 233
    .line 234
    iget-wide v5, v5, Lz3/F$d;->f:J

    .line 235
    .line 236
    cmp-long v5, v5, v3

    .line 237
    .line 238
    if-eqz v5, :cond_d

    .line 239
    .line 240
    iget-object v5, p0, LJ4/o1;->i:LK4/x;

    .line 241
    .line 242
    invoke-virtual {v5}, LK4/x;->d()LK4/x$h;

    .line 243
    .line 244
    .line 245
    move-result-object v5

    .line 246
    iget-object v6, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 247
    .line 248
    iget-object v6, v6, LJ4/o1$c;->a:LJ4/m4;

    .line 249
    .line 250
    iget-object v6, v6, LJ4/m4;->c:LJ4/u4;

    .line 251
    .line 252
    iget-object v6, v6, LJ4/u4;->a:Lz3/F$d;

    .line 253
    .line 254
    iget-wide v6, v6, Lz3/F$d;->f:J

    .line 255
    .line 256
    iget-object v5, v5, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 257
    .line 258
    invoke-virtual {v5, v6, v7}, Landroid/media/session/MediaController$TransportControls;->seekTo(J)V

    .line 259
    .line 260
    .line 261
    :cond_d
    iget-object v5, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 262
    .line 263
    iget-object v5, v5, LJ4/o1$c;->c:Lz3/F$a;

    .line 264
    .line 265
    const/16 v6, 0x14

    .line 266
    .line 267
    invoke-virtual {v5, v6}, Lz3/F$a;->a(I)Z

    .line 268
    .line 269
    .line 270
    move-result v5

    .line 271
    if-eqz v5, :cond_11

    .line 272
    .line 273
    new-instance v5, Ljava/util/ArrayList;

    .line 274
    .line 275
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 276
    .line 277
    .line 278
    const/4 v6, 0x0

    .line 279
    move v7, v6

    .line 280
    :goto_1
    invoke-virtual {v2}, LJ4/o4;->o()I

    .line 281
    .line 282
    .line 283
    move-result v10

    .line 284
    if-ge v7, v10, :cond_10

    .line 285
    .line 286
    if-eq v7, v1, :cond_f

    .line 287
    .line 288
    invoke-virtual {v2, v7}, LJ4/o4;->r(I)J

    .line 289
    .line 290
    .line 291
    move-result-wide v10

    .line 292
    cmp-long v10, v10, v8

    .line 293
    .line 294
    if-eqz v10, :cond_e

    .line 295
    .line 296
    goto :goto_2

    .line 297
    :cond_e
    invoke-virtual {v2, v7, v0, v3, v4}, LJ4/o4;->m(ILz3/M$d;J)Lz3/M$d;

    .line 298
    .line 299
    .line 300
    iget-object v10, v0, Lz3/M$d;->c:Lz3/w;

    .line 301
    .line 302
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    :cond_f
    :goto_2
    add-int/lit8 v7, v7, 0x1

    .line 306
    .line 307
    goto :goto_1

    .line 308
    :cond_10
    invoke-virtual {p0, v6, v5}, LJ4/o1;->c(ILjava/util/List;)V

    .line 309
    .line 310
    .line 311
    :cond_11
    return-void
.end method

.method public release()V
    .locals 4

    .line 1
    iget-boolean v0, p0, LJ4/o1;->k:Z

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
    iput-boolean v0, p0, LJ4/o1;->k:Z

    .line 8
    .line 9
    iget-object v0, p0, LJ4/o1;->j:LK4/d;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, LK4/d;->a()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, LJ4/o1;->j:LK4/d;

    .line 18
    .line 19
    :cond_1
    iget-object v0, p0, LJ4/o1;->i:LK4/x;

    .line 20
    .line 21
    if-eqz v0, :cond_3

    .line 22
    .line 23
    iget-object v2, v0, LK4/x;->b:Ljava/util/Set;

    .line 24
    .line 25
    iget-object v3, p0, LJ4/o1;->e:LJ4/o1$b;

    .line 26
    .line 27
    invoke-interface {v2, v3}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_2

    .line 32
    .line 33
    const-string v0, "the callback has never been registered"

    .line 34
    .line 35
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    :try_start_0
    iget-object v0, v0, LK4/x;->a:LK4/x$c;

    .line 40
    .line 41
    invoke-virtual {v0, v3}, LK4/x$b;->b(LK4/x$a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, v1}, LK4/x$a;->n(Landroid/os/Handler;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    iget-object v0, v3, LJ4/o1$b;->d:Landroid/os/Handler;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iput-object v1, p0, LJ4/o1;->i:LK4/x;

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :catchall_0
    move-exception p0

    .line 56
    invoke-virtual {v3, v1}, LK4/x$a;->n(Landroid/os/Handler;)V

    .line 57
    .line 58
    .line 59
    throw p0

    .line 60
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 61
    iput-boolean v0, p0, LJ4/o1;->l:Z

    .line 62
    .line 63
    iget-object p0, p0, LJ4/o1;->d:LC3/w;

    .line 64
    .line 65
    invoke-virtual {p0}, LC3/w;->d()V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final s(IILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    if-gt p1, p2, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    invoke-static {v0}, LF3/m;->n(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 12
    .line 13
    iget-object v0, v0, LJ4/o1$c;->a:LJ4/m4;

    .line 14
    .line 15
    iget-object v0, v0, LJ4/m4;->j:Lz3/M;

    .line 16
    .line 17
    check-cast v0, LJ4/o4;

    .line 18
    .line 19
    invoke-virtual {v0}, LJ4/o4;->o()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-le p1, v0, :cond_1

    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    invoke-virtual {p0, p2, p3}, LJ4/o1;->V(ILjava/util/List;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1, p2}, LJ4/o1;->v(II)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final s0()V
    .locals 12

    .line 1
    iget-boolean v0, p0, LJ4/o1;->k:Z

    .line 2
    .line 3
    if-nez v0, :cond_5

    .line 4
    .line 5
    iget-boolean v0, p0, LJ4/o1;->l:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_3

    .line 10
    .line 11
    :cond_0
    const/4 v1, 0x1

    .line 12
    iput-boolean v1, p0, LJ4/o1;->l:Z

    .line 13
    .line 14
    new-instance v2, LJ4/o1$d;

    .line 15
    .line 16
    iget-object v0, p0, LJ4/o1;->i:LK4/x;

    .line 17
    .line 18
    invoke-virtual {v0}, LK4/x;->b()LK4/x$d;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    iget-object v0, p0, LJ4/o1;->i:LK4/x;

    .line 23
    .line 24
    invoke-virtual {v0}, LK4/x;->c()LK4/C;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, LJ4/o1;->f(LK4/C;)LK4/C;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    iget-object v0, p0, LJ4/o1;->i:LK4/x;

    .line 33
    .line 34
    iget-object v0, v0, LK4/x;->a:LK4/x$c;

    .line 35
    .line 36
    iget-object v0, v0, LK4/x$b;->a:Landroid/media/session/MediaController;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/media/session/MediaController;->getMetadata()Landroid/media/MediaMetadata;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const/4 v5, 0x0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    sget-object v6, LK4/z;->d:LF/a;

    .line 46
    .line 47
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    const/4 v7, 0x0

    .line 52
    invoke-virtual {v0, v6, v7}, Landroid/media/MediaMetadata;->writeToParcel(Landroid/os/Parcel;I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v6, v7}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 56
    .line 57
    .line 58
    sget-object v7, LK4/z;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 59
    .line 60
    invoke-interface {v7, v6}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    check-cast v7, LK4/z;

    .line 65
    .line 66
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 67
    .line 68
    .line 69
    iput-object v0, v7, LK4/z;->b:Landroid/media/MediaMetadata;

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    move-object v7, v5

    .line 73
    :goto_0
    iget-object v0, p0, LJ4/o1;->i:LK4/x;

    .line 74
    .line 75
    iget-object v0, v0, LK4/x;->a:LK4/x$c;

    .line 76
    .line 77
    iget-object v0, v0, LK4/x$b;->a:Landroid/media/session/MediaController;

    .line 78
    .line 79
    invoke-virtual {v0}, Landroid/media/session/MediaController;->getQueue()Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    if-eqz v0, :cond_2

    .line 84
    .line 85
    invoke-static {v0}, LK4/A$g;->a(Ljava/util/List;)Ljava/util/ArrayList;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    :cond_2
    invoke-static {v5}, LJ4/o1;->e(Ljava/util/ArrayList;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    iget-object v0, p0, LJ4/o1;->i:LK4/x;

    .line 94
    .line 95
    iget-object v0, v0, LK4/x;->a:LK4/x$c;

    .line 96
    .line 97
    iget-object v0, v0, LK4/x$b;->a:Landroid/media/session/MediaController;

    .line 98
    .line 99
    invoke-virtual {v0}, Landroid/media/session/MediaController;->getQueueTitle()Ljava/lang/CharSequence;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    iget-object v0, p0, LJ4/o1;->i:LK4/x;

    .line 104
    .line 105
    iget-object v0, v0, LK4/x;->a:LK4/x$c;

    .line 106
    .line 107
    iget-object v0, v0, LK4/x$b;->e:LK4/A$h;

    .line 108
    .line 109
    invoke-virtual {v0}, LK4/A$h;->a()LK4/b;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    const/4 v8, -0x1

    .line 114
    if-eqz v0, :cond_3

    .line 115
    .line 116
    :try_start_0
    invoke-interface {v0}, LK4/b;->getRepeatMode()I

    .line 117
    .line 118
    .line 119
    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 120
    move v9, v8

    .line 121
    move v8, v0

    .line 122
    goto :goto_1

    .line 123
    :catch_0
    move-exception v0

    .line 124
    const-string v9, "Dead object in getRepeatMode."

    .line 125
    .line 126
    invoke-static {v9, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 127
    .line 128
    .line 129
    :cond_3
    move v9, v8

    .line 130
    :goto_1
    iget-object v0, p0, LJ4/o1;->i:LK4/x;

    .line 131
    .line 132
    iget-object v0, v0, LK4/x;->a:LK4/x$c;

    .line 133
    .line 134
    iget-object v0, v0, LK4/x$b;->e:LK4/A$h;

    .line 135
    .line 136
    invoke-virtual {v0}, LK4/A$h;->a()LK4/b;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    if-eqz v0, :cond_4

    .line 141
    .line 142
    :try_start_1
    invoke-interface {v0}, LK4/b;->getShuffleMode()I

    .line 143
    .line 144
    .line 145
    move-result v0
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1

    .line 146
    move v9, v0

    .line 147
    goto :goto_2

    .line 148
    :catch_1
    move-exception v0

    .line 149
    const-string v10, "Dead object in getShuffleMode."

    .line 150
    .line 151
    invoke-static {v10, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 152
    .line 153
    .line 154
    :cond_4
    :goto_2
    iget-object v0, p0, LJ4/o1;->i:LK4/x;

    .line 155
    .line 156
    iget-object v0, v0, LK4/x;->a:LK4/x$c;

    .line 157
    .line 158
    iget-object v0, v0, LK4/x$b;->a:Landroid/media/session/MediaController;

    .line 159
    .line 160
    invoke-virtual {v0}, Landroid/media/session/MediaController;->getExtras()Landroid/os/Bundle;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-static {v0}, LC3/d0;->n(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    move-object v11, v7

    .line 169
    move-object v7, v5

    .line 170
    move-object v5, v11

    .line 171
    invoke-direct/range {v2 .. v10}, LJ4/o1$d;-><init>(LK4/x$d;LK4/C;LK4/z;Ljava/util/List;Ljava/lang/CharSequence;IILandroid/os/Bundle;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p0, v1, v2}, LJ4/o1;->i(ZLJ4/o1$d;)V

    .line 175
    .line 176
    .line 177
    :cond_5
    :goto_3
    return-void
.end method

.method public final seekTo(IJ)V
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, LJ4/o1;->t0(IJ)V

    return-void
.end method

.method public final seekTo(J)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/o1;->Z()I

    move-result v0

    invoke-virtual {p0, v0, p1, p2}, LJ4/o1;->t0(IJ)V

    return-void
.end method

.method public final seekToDefaultPosition()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LJ4/o1;->Z()I

    move-result v0

    const-wide/16 v1, 0x0

    invoke-virtual {p0, v0, v1, v2}, LJ4/o1;->t0(IJ)V

    return-void
.end method

.method public final seekToDefaultPosition(I)V
    .locals 2

    const-wide/16 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v1}, LJ4/o1;->t0(IJ)V

    return-void
.end method

.method public final setPlayWhenReady(Z)V
    .locals 9

    .line 1
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/o1$c;->a:LJ4/m4;

    .line 4
    .line 5
    iget-boolean v0, v1, LJ4/m4;->v:Z

    .line 6
    .line 7
    if-ne v0, p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-wide v2, p0, LJ4/o1;->q:J

    .line 11
    .line 12
    iget-wide v4, p0, LJ4/o1;->r:J

    .line 13
    .line 14
    invoke-virtual {p0}, LJ4/o1;->h()LJ4/B;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-wide v6, v0, LJ4/B;->f:J

    .line 19
    .line 20
    invoke-static/range {v1 .. v7}, LJ4/k4;->c(LJ4/m4;JJJ)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    iput-wide v0, p0, LJ4/o1;->q:J

    .line 25
    .line 26
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    iput-wide v0, p0, LJ4/o1;->r:J

    .line 31
    .line 32
    new-instance v2, LJ4/o1$c;

    .line 33
    .line 34
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 35
    .line 36
    iget-object v0, v0, LJ4/o1$c;->a:LJ4/m4;

    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    const/4 v3, 0x0

    .line 40
    invoke-virtual {v0, v1, v3, p1}, LJ4/m4;->d(IIZ)LJ4/m4;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 45
    .line 46
    iget-object v4, v0, LJ4/o1$c;->b:LJ4/s4;

    .line 47
    .line 48
    iget-object v7, v0, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 49
    .line 50
    const/4 v8, 0x0

    .line 51
    iget-object v5, v0, LJ4/o1$c;->c:Lz3/F$a;

    .line 52
    .line 53
    iget-object v6, v0, LJ4/o1$c;->d:LUf/E;

    .line 54
    .line 55
    invoke-direct/range {v2 .. v8}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 56
    .line 57
    .line 58
    const/4 v0, 0x0

    .line 59
    invoke-virtual {p0, v2, v0, v0}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 60
    .line 61
    .line 62
    iget-boolean v0, p0, LJ4/o1;->s:Z

    .line 63
    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    if-eqz p1, :cond_1

    .line 67
    .line 68
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 69
    .line 70
    invoke-virtual {p0}, LK4/x;->d()LK4/x$h;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    iget-object p0, p0, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 75
    .line 76
    invoke-virtual {p0}, Landroid/media/session/MediaController$TransportControls;->play()V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_1
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 81
    .line 82
    invoke-virtual {p0}, LK4/x;->d()LK4/x$h;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    iget-object p0, p0, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 87
    .line 88
    invoke-virtual {p0}, Landroid/media/session/MediaController$TransportControls;->pause()V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_2
    iget-object p1, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 93
    .line 94
    invoke-static {p1}, LJ4/o1;->d(LJ4/o1$c;)Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_3

    .line 99
    .line 100
    invoke-virtual {p0}, LJ4/o1;->r0()V

    .line 101
    .line 102
    .line 103
    :cond_3
    :goto_0
    return-void
.end method

.method public final setRepeatMode(I)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LJ4/o1;->getRepeatMode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    new-instance v1, LJ4/o1$c;

    .line 8
    .line 9
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 10
    .line 11
    iget-object v0, v0, LJ4/o1$c;->a:LJ4/m4;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LJ4/m4;->i(I)LJ4/m4;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 18
    .line 19
    iget-object v3, v0, LJ4/o1$c;->b:LJ4/s4;

    .line 20
    .line 21
    iget-object v6, v0, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 22
    .line 23
    const/4 v7, 0x0

    .line 24
    iget-object v4, v0, LJ4/o1$c;->c:Lz3/F$a;

    .line 25
    .line 26
    iget-object v5, v0, LJ4/o1$c;->d:LUf/E;

    .line 27
    .line 28
    invoke-direct/range {v1 .. v7}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-virtual {p0, v1, v0, v0}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 36
    .line 37
    invoke-virtual {p0}, LK4/x;->d()LK4/x$h;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p1}, LJ4/t;->p(I)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    new-instance v0, Landroid/os/Bundle;

    .line 46
    .line 47
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v1, "android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"

    .line 51
    .line 52
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    const-string p1, "android.support.v4.media.session.action.SET_REPEAT_MODE"

    .line 56
    .line 57
    invoke-virtual {p0, p1, v0}, LK4/x$f;->a(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public final setShuffleModeEnabled(Z)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LJ4/o1;->getShuffleModeEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    new-instance v1, LJ4/o1$c;

    .line 8
    .line 9
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 10
    .line 11
    iget-object v0, v0, LJ4/o1$c;->a:LJ4/m4;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LJ4/m4;->k(Z)LJ4/m4;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 18
    .line 19
    iget-object v3, v0, LJ4/o1$c;->b:LJ4/s4;

    .line 20
    .line 21
    iget-object v6, v0, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 22
    .line 23
    const/4 v7, 0x0

    .line 24
    iget-object v4, v0, LJ4/o1$c;->c:Lz3/F$a;

    .line 25
    .line 26
    iget-object v5, v0, LJ4/o1$c;->d:LUf/E;

    .line 27
    .line 28
    invoke-direct/range {v1 .. v7}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-virtual {p0, v1, v0, v0}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 36
    .line 37
    invoke-virtual {p0}, LK4/x;->d()LK4/x$h;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    sget-object v0, LJ4/t;->a:LUf/L;

    .line 42
    .line 43
    new-instance v0, Landroid/os/Bundle;

    .line 44
    .line 45
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 46
    .line 47
    .line 48
    const-string v1, "android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"

    .line 49
    .line 50
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 51
    .line 52
    .line 53
    const-string p1, "android.support.v4.media.session.action.SET_SHUFFLE_MODE"

    .line 54
    .line 55
    invoke-virtual {p0, p1, v0}, LK4/x$f;->a(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final setVideoSurface(Landroid/view/Surface;)V
    .locals 0

    .line 1
    const-string p0, "Session doesn\'t support setting Surface"

    .line 2
    .line 3
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setVolume(F)V
    .locals 0

    .line 1
    const-string p0, "Session doesn\'t support setting player volume"

    .line 2
    .line 3
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final stop()V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LJ4/o1;->p:LJ4/o1$c;

    .line 4
    .line 5
    iget-object v1, v1, LJ4/o1$c;->a:LJ4/m4;

    .line 6
    .line 7
    iget v2, v1, LJ4/m4;->A:I

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-ne v2, v3, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v2, v1, LJ4/m4;->c:LJ4/u4;

    .line 14
    .line 15
    iget-object v5, v2, LJ4/u4;->a:Lz3/F$d;

    .line 16
    .line 17
    iget-wide v11, v5, Lz3/F$d;->f:J

    .line 18
    .line 19
    iget-wide v9, v2, LJ4/u4;->d:J

    .line 20
    .line 21
    invoke-static {v11, v12, v9, v10}, LJ4/k4;->b(JJ)I

    .line 22
    .line 23
    .line 24
    move-result v13

    .line 25
    new-instance v4, LJ4/u4;

    .line 26
    .line 27
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 28
    .line 29
    .line 30
    move-result-wide v7

    .line 31
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    iget-boolean v6, v2, LJ4/u4;->b:Z

    .line 37
    .line 38
    const-wide/16 v14, 0x0

    .line 39
    .line 40
    move-wide/from16 v18, v9

    .line 41
    .line 42
    move-wide/from16 v20, v11

    .line 43
    .line 44
    invoke-direct/range {v4 .. v21}, LJ4/u4;-><init>(Lz3/F$d;ZJJJIJJJJ)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v4}, LJ4/m4;->j(LJ4/u4;)LJ4/m4;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iget-object v2, v0, LJ4/o1;->p:LJ4/o1$c;

    .line 52
    .line 53
    iget-object v2, v2, LJ4/o1$c;->a:LJ4/m4;

    .line 54
    .line 55
    iget v4, v2, LJ4/m4;->A:I

    .line 56
    .line 57
    if-eq v4, v3, :cond_1

    .line 58
    .line 59
    iget-object v2, v2, LJ4/m4;->a:Lz3/D;

    .line 60
    .line 61
    invoke-virtual {v1, v3, v2}, LJ4/m4;->f(ILz3/D;)LJ4/m4;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    :cond_1
    move-object v3, v1

    .line 66
    new-instance v2, LJ4/o1$c;

    .line 67
    .line 68
    iget-object v1, v0, LJ4/o1;->p:LJ4/o1$c;

    .line 69
    .line 70
    iget-object v4, v1, LJ4/o1$c;->b:LJ4/s4;

    .line 71
    .line 72
    iget-object v7, v1, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 73
    .line 74
    const/4 v8, 0x0

    .line 75
    iget-object v5, v1, LJ4/o1$c;->c:Lz3/F$a;

    .line 76
    .line 77
    iget-object v6, v1, LJ4/o1$c;->d:LUf/E;

    .line 78
    .line 79
    invoke-direct/range {v2 .. v8}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 80
    .line 81
    .line 82
    const/4 v1, 0x0

    .line 83
    invoke-virtual {v0, v2, v1, v1}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 84
    .line 85
    .line 86
    const/4 v1, 0x0

    .line 87
    iput-boolean v1, v0, LJ4/o1;->s:Z

    .line 88
    .line 89
    iget-object v0, v0, LJ4/o1;->i:LK4/x;

    .line 90
    .line 91
    invoke-virtual {v0}, LK4/x;->d()LK4/x$h;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iget-object v0, v0, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 96
    .line 97
    invoke-virtual {v0}, Landroid/media/session/MediaController$TransportControls;->stop()V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public final t(I)V
    .locals 1

    .line 1
    add-int/lit8 v0, p1, 0x1

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LJ4/o1;->v(II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final t0(IJ)V
    .locals 37

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-wide/from16 v2, p2

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    if-ltz v1, :cond_0

    .line 10
    .line 11
    move v6, v4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v6, v5

    .line 14
    :goto_0
    invoke-static {v6}, LF3/m;->n(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, LJ4/o1;->Z()I

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    iget-object v7, v0, LJ4/o1;->p:LJ4/o1$c;

    .line 22
    .line 23
    iget-object v7, v7, LJ4/o1$c;->a:LJ4/m4;

    .line 24
    .line 25
    iget-object v7, v7, LJ4/m4;->j:Lz3/M;

    .line 26
    .line 27
    invoke-virtual {v7}, Lz3/M;->p()Z

    .line 28
    .line 29
    .line 30
    move-result v8

    .line 31
    if-nez v8, :cond_1

    .line 32
    .line 33
    invoke-virtual {v7}, Lz3/M;->o()I

    .line 34
    .line 35
    .line 36
    move-result v8

    .line 37
    if-ge v1, v8, :cond_2

    .line 38
    .line 39
    :cond_1
    invoke-virtual {v0}, LJ4/o1;->isPlayingAd()Z

    .line 40
    .line 41
    .line 42
    move-result v8

    .line 43
    if-eqz v8, :cond_3

    .line 44
    .line 45
    :cond_2
    return-void

    .line 46
    :cond_3
    const/4 v8, 0x2

    .line 47
    if-eq v1, v6, :cond_5

    .line 48
    .line 49
    iget-object v10, v0, LJ4/o1;->p:LJ4/o1$c;

    .line 50
    .line 51
    iget-object v10, v10, LJ4/o1$c;->a:LJ4/m4;

    .line 52
    .line 53
    iget-object v10, v10, LJ4/m4;->j:Lz3/M;

    .line 54
    .line 55
    check-cast v10, LJ4/o4;

    .line 56
    .line 57
    invoke-virtual {v10, v1}, LJ4/o4;->r(I)J

    .line 58
    .line 59
    .line 60
    move-result-wide v10

    .line 61
    const-wide/16 v12, -0x1

    .line 62
    .line 63
    cmp-long v12, v10, v12

    .line 64
    .line 65
    if-eqz v12, :cond_4

    .line 66
    .line 67
    iget-object v6, v0, LJ4/o1;->i:LK4/x;

    .line 68
    .line 69
    invoke-virtual {v6}, LK4/x;->d()LK4/x$h;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    iget-object v6, v6, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 74
    .line 75
    invoke-virtual {v6, v10, v11}, Landroid/media/session/MediaController$TransportControls;->skipToQueueItem(J)V

    .line 76
    .line 77
    .line 78
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    goto :goto_1

    .line 83
    :cond_4
    const-string v10, "Cannot seek to new media item due to the missing queue Id at media item, mediaItemIndex="

    .line 84
    .line 85
    invoke-static {v1, v10}, LA3/f;->f(ILjava/lang/String;)V

    .line 86
    .line 87
    .line 88
    :cond_5
    move v1, v6

    .line 89
    const/4 v6, 0x0

    .line 90
    :goto_1
    invoke-virtual {v0}, LJ4/o1;->getCurrentPosition()J

    .line 91
    .line 92
    .line 93
    move-result-wide v10

    .line 94
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    cmp-long v14, v2, v12

    .line 100
    .line 101
    if-nez v14, :cond_6

    .line 102
    .line 103
    move-wide v2, v10

    .line 104
    const/4 v14, 0x0

    .line 105
    :goto_2
    move-wide v15, v12

    .line 106
    goto :goto_3

    .line 107
    :cond_6
    iget-object v14, v0, LJ4/o1;->i:LK4/x;

    .line 108
    .line 109
    invoke-virtual {v14}, LK4/x;->d()LK4/x$h;

    .line 110
    .line 111
    .line 112
    move-result-object v14

    .line 113
    iget-object v14, v14, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 114
    .line 115
    invoke-virtual {v14, v2, v3}, Landroid/media/session/MediaController$TransportControls;->seekTo(J)V

    .line 116
    .line 117
    .line 118
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v14

    .line 122
    goto :goto_2

    .line 123
    :goto_3
    const-wide/16 v12, 0x0

    .line 124
    .line 125
    if-nez v6, :cond_9

    .line 126
    .line 127
    invoke-virtual {v0}, LJ4/o1;->getBufferedPosition()J

    .line 128
    .line 129
    .line 130
    move-result-wide v8

    .line 131
    invoke-virtual {v0}, LJ4/o1;->getDuration()J

    .line 132
    .line 133
    .line 134
    move-result-wide v17

    .line 135
    cmp-long v10, v2, v10

    .line 136
    .line 137
    if-gez v10, :cond_7

    .line 138
    .line 139
    move-wide v8, v2

    .line 140
    goto :goto_4

    .line 141
    :cond_7
    invoke-static {v2, v3, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 142
    .line 143
    .line 144
    move-result-wide v8

    .line 145
    :goto_4
    cmp-long v10, v17, v15

    .line 146
    .line 147
    if-nez v10, :cond_8

    .line 148
    .line 149
    move v10, v5

    .line 150
    goto :goto_5

    .line 151
    :cond_8
    const-wide/16 v10, 0x64

    .line 152
    .line 153
    mul-long/2addr v10, v8

    .line 154
    div-long v10, v10, v17

    .line 155
    .line 156
    long-to-int v10, v10

    .line 157
    :goto_5
    sub-long v15, v8, v2

    .line 158
    .line 159
    move-wide/from16 v26, v8

    .line 160
    .line 161
    move/from16 v28, v10

    .line 162
    .line 163
    move-wide/from16 v29, v15

    .line 164
    .line 165
    move-wide/from16 v24, v17

    .line 166
    .line 167
    goto :goto_6

    .line 168
    :cond_9
    move/from16 v28, v5

    .line 169
    .line 170
    move-wide/from16 v26, v12

    .line 171
    .line 172
    move-wide/from16 v29, v26

    .line 173
    .line 174
    move-wide/from16 v24, v15

    .line 175
    .line 176
    :goto_6
    invoke-virtual {v7}, Lz3/M;->p()Z

    .line 177
    .line 178
    .line 179
    move-result v8

    .line 180
    if-nez v8, :cond_a

    .line 181
    .line 182
    new-instance v8, Lz3/M$d;

    .line 183
    .line 184
    invoke-direct {v8}, Lz3/M$d;-><init>()V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v7, v1, v8, v12, v13}, Lz3/M;->m(ILz3/M$d;J)Lz3/M$d;

    .line 188
    .line 189
    .line 190
    move-result-object v7

    .line 191
    iget-object v7, v7, Lz3/M$d;->c:Lz3/w;

    .line 192
    .line 193
    goto :goto_7

    .line 194
    :cond_a
    const/4 v7, 0x0

    .line 195
    :goto_7
    invoke-static {v1, v7, v2, v3, v5}, LJ4/o1;->g(ILz3/w;JZ)Lz3/F$d;

    .line 196
    .line 197
    .line 198
    move-result-object v20

    .line 199
    iget-object v1, v0, LJ4/o1;->p:LJ4/o1$c;

    .line 200
    .line 201
    iget-object v1, v1, LJ4/o1$c;->a:LJ4/m4;

    .line 202
    .line 203
    new-instance v19, LJ4/u4;

    .line 204
    .line 205
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 206
    .line 207
    .line 208
    move-result-wide v22

    .line 209
    const-wide v31, -0x7fffffffffffffffL    # -4.9E-324

    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    const/16 v21, 0x0

    .line 215
    .line 216
    move-wide/from16 v33, v24

    .line 217
    .line 218
    move-wide/from16 v35, v26

    .line 219
    .line 220
    invoke-direct/range {v19 .. v36}, LJ4/u4;-><init>(Lz3/F$d;ZJJJIJJJJ)V

    .line 221
    .line 222
    .line 223
    move-object/from16 v2, v19

    .line 224
    .line 225
    invoke-virtual {v1, v2}, LJ4/m4;->j(LJ4/u4;)LJ4/m4;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    iget v2, v1, LJ4/m4;->A:I

    .line 230
    .line 231
    if-eq v2, v4, :cond_b

    .line 232
    .line 233
    const/4 v2, 0x2

    .line 234
    const/4 v3, 0x0

    .line 235
    invoke-virtual {v1, v2, v3}, LJ4/m4;->f(ILz3/D;)LJ4/m4;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    :cond_b
    move-object v8, v1

    .line 240
    new-instance v7, LJ4/o1$c;

    .line 241
    .line 242
    iget-object v1, v0, LJ4/o1;->p:LJ4/o1$c;

    .line 243
    .line 244
    iget-object v9, v1, LJ4/o1$c;->b:LJ4/s4;

    .line 245
    .line 246
    iget-object v12, v1, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 247
    .line 248
    const/4 v13, 0x0

    .line 249
    iget-object v10, v1, LJ4/o1$c;->c:Lz3/F$a;

    .line 250
    .line 251
    iget-object v11, v1, LJ4/o1$c;->d:LUf/E;

    .line 252
    .line 253
    invoke-direct/range {v7 .. v13}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v0, v7, v14, v6}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 257
    .line 258
    .line 259
    return-void
.end method

.method public final u(Lz3/f;Z)V
    .locals 0

    .line 1
    const-string p0, "Legacy session doesn\'t support setting audio attributes remotely"

    .line 2
    .line 3
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final u0(ZLJ4/o1$d;ZLJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    move-object/from16 v3, p5

    .line 8
    .line 9
    move-object/from16 v4, p6

    .line 10
    .line 11
    const/4 v5, 0x3

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v7, 0x4

    .line 14
    const/4 v8, 0x2

    .line 15
    iget-object v9, v0, LJ4/o1;->m:LJ4/o1$d;

    .line 16
    .line 17
    iget-object v10, v0, LJ4/o1;->p:LJ4/o1$c;

    .line 18
    .line 19
    const/4 v11, 0x1

    .line 20
    if-eqz p3, :cond_0

    .line 21
    .line 22
    iput-object v1, v0, LJ4/o1;->m:LJ4/o1$d;

    .line 23
    .line 24
    iput-object v1, v0, LJ4/o1;->n:LJ4/o1$d;

    .line 25
    .line 26
    invoke-static {v2}, LJ4/o1;->d(LJ4/o1$c;)Z

    .line 27
    .line 28
    .line 29
    move-result v12

    .line 30
    if-eqz v12, :cond_0

    .line 31
    .line 32
    iput-boolean v11, v0, LJ4/o1;->s:Z

    .line 33
    .line 34
    :cond_0
    iput-object v2, v0, LJ4/o1;->p:LJ4/o1$c;

    .line 35
    .line 36
    iget-object v12, v2, LJ4/o1$c;->d:LUf/E;

    .line 37
    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    invoke-virtual {v0}, LJ4/o1;->h()LJ4/B;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, LJ4/B;->m0()V

    .line 45
    .line 46
    .line 47
    iget-object v1, v10, LJ4/o1$c;->d:LUf/E;

    .line 48
    .line 49
    invoke-virtual {v1, v12}, LUf/E;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_1

    .line 54
    .line 55
    invoke-virtual {v0}, LJ4/o1;->h()LJ4/B;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iget-object v1, v1, LJ4/B;->e:Landroid/os/Handler;

    .line 60
    .line 61
    new-instance v3, LGf/A;

    .line 62
    .line 63
    invoke-direct {v3, v0, v2}, LGf/A;-><init>(LJ4/o1;LJ4/o1$c;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 67
    .line 68
    .line 69
    :cond_1
    return-void

    .line 70
    :cond_2
    iget-object v13, v10, LJ4/o1$c;->a:LJ4/m4;

    .line 71
    .line 72
    iget-object v13, v13, LJ4/m4;->j:Lz3/M;

    .line 73
    .line 74
    iget-object v14, v2, LJ4/o1$c;->a:LJ4/m4;

    .line 75
    .line 76
    iget-object v15, v14, LJ4/m4;->j:Lz3/M;

    .line 77
    .line 78
    invoke-virtual {v13, v15}, Lz3/M;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v13

    .line 82
    iget-object v15, v0, LJ4/o1;->d:LC3/w;

    .line 83
    .line 84
    if-nez v13, :cond_3

    .line 85
    .line 86
    new-instance v13, LA6/k;

    .line 87
    .line 88
    invoke-direct {v13, v2}, LA6/k;-><init>(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v15, v6, v13}, LC3/w;->c(ILC3/w$a;)V

    .line 92
    .line 93
    .line 94
    :cond_3
    iget-object v13, v9, LJ4/o1$d;->e:Ljava/lang/CharSequence;

    .line 95
    .line 96
    iget-object v6, v1, LJ4/o1$d;->e:Ljava/lang/CharSequence;

    .line 97
    .line 98
    invoke-static {v13, v6}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    if-nez v6, :cond_4

    .line 103
    .line 104
    new-instance v6, LG4/E;

    .line 105
    .line 106
    invoke-direct {v6, v2, v8}, LG4/E;-><init>(Ljava/lang/Object;I)V

    .line 107
    .line 108
    .line 109
    const/16 v13, 0xf

    .line 110
    .line 111
    invoke-virtual {v15, v13, v6}, LC3/w;->c(ILC3/w$a;)V

    .line 112
    .line 113
    .line 114
    :cond_4
    if-eqz v3, :cond_5

    .line 115
    .line 116
    new-instance v6, LJ4/h1;

    .line 117
    .line 118
    invoke-direct {v6, v10, v2, v3}, LJ4/h1;-><init>(LJ4/o1$c;LJ4/o1$c;Ljava/lang/Integer;)V

    .line 119
    .line 120
    .line 121
    const/16 v3, 0xb

    .line 122
    .line 123
    invoke-virtual {v15, v3, v6}, LC3/w;->c(ILC3/w$a;)V

    .line 124
    .line 125
    .line 126
    :cond_5
    if-eqz v4, :cond_6

    .line 127
    .line 128
    new-instance v3, LJ4/i1;

    .line 129
    .line 130
    invoke-direct {v3, v4, v2}, LJ4/i1;-><init>(Ljava/io/Serializable;Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v15, v11, v3}, LC3/w;->c(ILC3/w$a;)V

    .line 134
    .line 135
    .line 136
    :cond_6
    sget-object v3, LJ4/k4;->a:LK4/g$b;

    .line 137
    .line 138
    const/4 v3, 0x7

    .line 139
    iget-object v4, v9, LJ4/o1$d;->b:LK4/C;

    .line 140
    .line 141
    if-eqz v4, :cond_7

    .line 142
    .line 143
    iget v6, v4, LK4/C;->a:I

    .line 144
    .line 145
    if-ne v6, v3, :cond_7

    .line 146
    .line 147
    move v6, v11

    .line 148
    goto :goto_0

    .line 149
    :cond_7
    const/4 v6, 0x0

    .line 150
    :goto_0
    iget-object v13, v1, LJ4/o1$d;->b:LK4/C;

    .line 151
    .line 152
    if-eqz v13, :cond_8

    .line 153
    .line 154
    iget v11, v13, LK4/C;->a:I

    .line 155
    .line 156
    if-ne v11, v3, :cond_8

    .line 157
    .line 158
    const/4 v11, 0x1

    .line 159
    goto :goto_1

    .line 160
    :cond_8
    const/4 v11, 0x0

    .line 161
    :goto_1
    if-eqz v6, :cond_9

    .line 162
    .line 163
    if-eqz v11, :cond_9

    .line 164
    .line 165
    sget v6, LC3/d0;->a:I

    .line 166
    .line 167
    iget v6, v4, LK4/C;->f:I

    .line 168
    .line 169
    iget v11, v13, LK4/C;->f:I

    .line 170
    .line 171
    if-ne v6, v11, :cond_a

    .line 172
    .line 173
    iget-object v4, v4, LK4/C;->g:Ljava/lang/CharSequence;

    .line 174
    .line 175
    iget-object v6, v13, LK4/C;->g:Ljava/lang/CharSequence;

    .line 176
    .line 177
    invoke-static {v4, v6}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    if-eqz v4, :cond_a

    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_9
    if-ne v6, v11, :cond_a

    .line 185
    .line 186
    goto :goto_2

    .line 187
    :cond_a
    iget-object v4, v0, LJ4/o1;->a:Landroid/content/Context;

    .line 188
    .line 189
    invoke-static {v13, v4}, LJ4/t;->o(LK4/C;Landroid/content/Context;)Lz3/D;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    new-instance v6, LJ4/j1;

    .line 194
    .line 195
    invoke-direct {v6, v4}, LJ4/j1;-><init>(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    const/16 v11, 0xa

    .line 199
    .line 200
    invoke-virtual {v15, v11, v6}, LC3/w;->c(ILC3/w$a;)V

    .line 201
    .line 202
    .line 203
    if-eqz v4, :cond_b

    .line 204
    .line 205
    new-instance v6, LG4/M;

    .line 206
    .line 207
    invoke-direct {v6, v4, v8}, LG4/M;-><init>(Ljava/lang/Object;I)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v15, v11, v6}, LC3/w;->c(ILC3/w$a;)V

    .line 211
    .line 212
    .line 213
    :cond_b
    :goto_2
    iget-object v4, v9, LJ4/o1$d;->c:LK4/z;

    .line 214
    .line 215
    iget-object v1, v1, LJ4/o1$d;->c:LK4/z;

    .line 216
    .line 217
    if-eq v4, v1, :cond_c

    .line 218
    .line 219
    new-instance v1, LC2/a;

    .line 220
    .line 221
    invoke-direct {v1, v0, v7}, LC2/a;-><init>(Ljava/lang/Object;I)V

    .line 222
    .line 223
    .line 224
    const/16 v4, 0xe

    .line 225
    .line 226
    invoke-virtual {v15, v4, v1}, LC3/w;->c(ILC3/w$a;)V

    .line 227
    .line 228
    .line 229
    :cond_c
    iget-object v1, v10, LJ4/o1$c;->a:LJ4/m4;

    .line 230
    .line 231
    iget v4, v1, LJ4/m4;->A:I

    .line 232
    .line 233
    iget v6, v14, LJ4/m4;->A:I

    .line 234
    .line 235
    if-eq v4, v6, :cond_d

    .line 236
    .line 237
    new-instance v4, LC2/b;

    .line 238
    .line 239
    invoke-direct {v4, v2, v5}, LC2/b;-><init>(Ljava/lang/Object;I)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v15, v7, v4}, LC3/w;->c(ILC3/w$a;)V

    .line 243
    .line 244
    .line 245
    :cond_d
    iget-boolean v4, v1, LJ4/m4;->v:Z

    .line 246
    .line 247
    iget-boolean v6, v14, LJ4/m4;->v:Z

    .line 248
    .line 249
    if-eq v4, v6, :cond_e

    .line 250
    .line 251
    new-instance v4, LC2/c;

    .line 252
    .line 253
    invoke-direct {v4, v2, v7}, LC2/c;-><init>(Ljava/lang/Object;I)V

    .line 254
    .line 255
    .line 256
    const/4 v6, 0x5

    .line 257
    invoke-virtual {v15, v6, v4}, LC3/w;->c(ILC3/w$a;)V

    .line 258
    .line 259
    .line 260
    :cond_e
    iget-boolean v4, v1, LJ4/m4;->x:Z

    .line 261
    .line 262
    iget-boolean v6, v14, LJ4/m4;->x:Z

    .line 263
    .line 264
    if-eq v4, v6, :cond_f

    .line 265
    .line 266
    new-instance v4, LC2/h;

    .line 267
    .line 268
    invoke-direct {v4, v2}, LC2/h;-><init>(Ljava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v15, v3, v4}, LC3/w;->c(ILC3/w$a;)V

    .line 272
    .line 273
    .line 274
    :cond_f
    iget-object v3, v1, LJ4/m4;->g:Lz3/E;

    .line 275
    .line 276
    iget-object v4, v14, LJ4/m4;->g:Lz3/E;

    .line 277
    .line 278
    invoke-virtual {v3, v4}, Lz3/E;->equals(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v3

    .line 282
    if-nez v3, :cond_10

    .line 283
    .line 284
    new-instance v3, LD9/k;

    .line 285
    .line 286
    invoke-direct {v3, v2, v8}, LD9/k;-><init>(Ljava/lang/Object;I)V

    .line 287
    .line 288
    .line 289
    const/16 v4, 0xc

    .line 290
    .line 291
    invoke-virtual {v15, v4, v3}, LC3/w;->c(ILC3/w$a;)V

    .line 292
    .line 293
    .line 294
    :cond_10
    iget v3, v1, LJ4/m4;->h:I

    .line 295
    .line 296
    iget v4, v14, LJ4/m4;->h:I

    .line 297
    .line 298
    if-eq v3, v4, :cond_11

    .line 299
    .line 300
    new-instance v3, LJ4/m1;

    .line 301
    .line 302
    const/4 v4, 0x0

    .line 303
    invoke-direct {v3, v2, v4}, LJ4/m1;-><init>(Ljava/lang/Object;I)V

    .line 304
    .line 305
    .line 306
    const/16 v6, 0x8

    .line 307
    .line 308
    invoke-virtual {v15, v6, v3}, LC3/w;->c(ILC3/w$a;)V

    .line 309
    .line 310
    .line 311
    goto :goto_3

    .line 312
    :cond_11
    const/4 v4, 0x0

    .line 313
    :goto_3
    iget-boolean v3, v1, LJ4/m4;->i:Z

    .line 314
    .line 315
    iget-boolean v6, v14, LJ4/m4;->i:Z

    .line 316
    .line 317
    if-eq v3, v6, :cond_12

    .line 318
    .line 319
    new-instance v3, LJ4/n1;

    .line 320
    .line 321
    invoke-direct {v3, v2}, LJ4/n1;-><init>(Ljava/lang/Object;)V

    .line 322
    .line 323
    .line 324
    const/16 v6, 0x9

    .line 325
    .line 326
    invoke-virtual {v15, v6, v3}, LC3/w;->c(ILC3/w$a;)V

    .line 327
    .line 328
    .line 329
    :cond_12
    iget-object v3, v1, LJ4/m4;->q:Lz3/f;

    .line 330
    .line 331
    iget-object v6, v14, LJ4/m4;->q:Lz3/f;

    .line 332
    .line 333
    invoke-virtual {v3, v6}, Lz3/f;->equals(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    move-result v3

    .line 337
    if-nez v3, :cond_13

    .line 338
    .line 339
    new-instance v3, LD9/o;

    .line 340
    .line 341
    invoke-direct {v3, v2, v8}, LD9/o;-><init>(Ljava/lang/Object;I)V

    .line 342
    .line 343
    .line 344
    const/16 v6, 0x14

    .line 345
    .line 346
    invoke-virtual {v15, v6, v3}, LC3/w;->c(ILC3/w$a;)V

    .line 347
    .line 348
    .line 349
    :cond_13
    iget v3, v1, LJ4/m4;->p:I

    .line 350
    .line 351
    iget v6, v14, LJ4/m4;->p:I

    .line 352
    .line 353
    if-eq v3, v6, :cond_14

    .line 354
    .line 355
    new-instance v3, LA6/g;

    .line 356
    .line 357
    invoke-direct {v3, v2, v5}, LA6/g;-><init>(Ljava/lang/Object;I)V

    .line 358
    .line 359
    .line 360
    const/16 v5, 0x15

    .line 361
    .line 362
    invoke-virtual {v15, v5, v3}, LC3/w;->c(ILC3/w$a;)V

    .line 363
    .line 364
    .line 365
    :cond_14
    iget-object v3, v1, LJ4/m4;->s:Lz3/o;

    .line 366
    .line 367
    iget-object v5, v14, LJ4/m4;->s:Lz3/o;

    .line 368
    .line 369
    invoke-virtual {v3, v5}, Lz3/o;->equals(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v3

    .line 373
    if-nez v3, :cond_15

    .line 374
    .line 375
    new-instance v3, LI3/G;

    .line 376
    .line 377
    const/4 v5, 0x1

    .line 378
    invoke-direct {v3, v2, v5}, LI3/G;-><init>(Ljava/lang/Object;I)V

    .line 379
    .line 380
    .line 381
    const/16 v6, 0x1d

    .line 382
    .line 383
    invoke-virtual {v15, v6, v3}, LC3/w;->c(ILC3/w$a;)V

    .line 384
    .line 385
    .line 386
    goto :goto_4

    .line 387
    :cond_15
    const/4 v5, 0x1

    .line 388
    :goto_4
    iget v3, v1, LJ4/m4;->t:I

    .line 389
    .line 390
    iget v6, v14, LJ4/m4;->t:I

    .line 391
    .line 392
    if-ne v3, v6, :cond_16

    .line 393
    .line 394
    iget-boolean v1, v1, LJ4/m4;->u:Z

    .line 395
    .line 396
    iget-boolean v3, v14, LJ4/m4;->u:Z

    .line 397
    .line 398
    if-eq v1, v3, :cond_17

    .line 399
    .line 400
    :cond_16
    new-instance v1, LA6/i;

    .line 401
    .line 402
    invoke-direct {v1, v2, v8}, LA6/i;-><init>(Ljava/lang/Object;I)V

    .line 403
    .line 404
    .line 405
    const/16 v3, 0x1e

    .line 406
    .line 407
    invoke-virtual {v15, v3, v1}, LC3/w;->c(ILC3/w$a;)V

    .line 408
    .line 409
    .line 410
    :cond_17
    iget-object v1, v10, LJ4/o1$c;->c:Lz3/F$a;

    .line 411
    .line 412
    iget-object v3, v2, LJ4/o1$c;->c:Lz3/F$a;

    .line 413
    .line 414
    invoke-virtual {v1, v3}, Lz3/F$a;->equals(Ljava/lang/Object;)Z

    .line 415
    .line 416
    .line 417
    move-result v1

    .line 418
    if-nez v1, :cond_18

    .line 419
    .line 420
    new-instance v1, LA6/j;

    .line 421
    .line 422
    invoke-direct {v1, v2}, LA6/j;-><init>(Ljava/lang/Object;)V

    .line 423
    .line 424
    .line 425
    const/16 v3, 0xd

    .line 426
    .line 427
    invoke-virtual {v15, v3, v1}, LC3/w;->c(ILC3/w$a;)V

    .line 428
    .line 429
    .line 430
    :cond_18
    iget-object v1, v10, LJ4/o1$c;->b:LJ4/s4;

    .line 431
    .line 432
    iget-object v3, v2, LJ4/o1$c;->b:LJ4/s4;

    .line 433
    .line 434
    invoke-virtual {v1, v3}, LJ4/s4;->equals(Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    move-result v1

    .line 438
    if-nez v1, :cond_1a

    .line 439
    .line 440
    invoke-virtual {v0}, LJ4/o1;->h()LJ4/B;

    .line 441
    .line 442
    .line 443
    move-result-object v1

    .line 444
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 445
    .line 446
    .line 447
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 448
    .line 449
    .line 450
    move-result-object v3

    .line 451
    iget-object v6, v1, LJ4/B;->e:Landroid/os/Handler;

    .line 452
    .line 453
    invoke-virtual {v6}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 454
    .line 455
    .line 456
    move-result-object v6

    .line 457
    if-ne v3, v6, :cond_19

    .line 458
    .line 459
    move v3, v5

    .line 460
    goto :goto_5

    .line 461
    :cond_19
    move v3, v4

    .line 462
    :goto_5
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 463
    .line 464
    .line 465
    iget-object v1, v1, LJ4/B;->d:LJ4/B$a;

    .line 466
    .line 467
    invoke-interface {v1}, LJ4/B$a;->y()V

    .line 468
    .line 469
    .line 470
    :cond_1a
    iget-object v1, v10, LJ4/o1$c;->d:LUf/E;

    .line 471
    .line 472
    invoke-virtual {v1, v12}, LUf/E;->equals(Ljava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    move-result v1

    .line 476
    if-nez v1, :cond_1c

    .line 477
    .line 478
    invoke-virtual {v0}, LJ4/o1;->h()LJ4/B;

    .line 479
    .line 480
    .line 481
    move-result-object v1

    .line 482
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 483
    .line 484
    .line 485
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 486
    .line 487
    .line 488
    move-result-object v3

    .line 489
    iget-object v6, v1, LJ4/B;->e:Landroid/os/Handler;

    .line 490
    .line 491
    invoke-virtual {v6}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 492
    .line 493
    .line 494
    move-result-object v6

    .line 495
    if-ne v3, v6, :cond_1b

    .line 496
    .line 497
    move v3, v5

    .line 498
    goto :goto_6

    .line 499
    :cond_1b
    move v3, v4

    .line 500
    :goto_6
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 501
    .line 502
    .line 503
    iget-object v1, v1, LJ4/B;->d:LJ4/B$a;

    .line 504
    .line 505
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 506
    .line 507
    .line 508
    invoke-static {}, LJ4/B$a;->m()LZf/o;

    .line 509
    .line 510
    .line 511
    invoke-interface {v1}, LJ4/B$a;->j()V

    .line 512
    .line 513
    .line 514
    :cond_1c
    iget-object v1, v2, LJ4/o1$c;->f:LJ4/t4;

    .line 515
    .line 516
    if-eqz v1, :cond_1e

    .line 517
    .line 518
    invoke-virtual {v0}, LJ4/o1;->h()LJ4/B;

    .line 519
    .line 520
    .line 521
    move-result-object v0

    .line 522
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 523
    .line 524
    .line 525
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 526
    .line 527
    .line 528
    move-result-object v1

    .line 529
    iget-object v2, v0, LJ4/B;->e:Landroid/os/Handler;

    .line 530
    .line 531
    invoke-virtual {v2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 532
    .line 533
    .line 534
    move-result-object v2

    .line 535
    if-ne v1, v2, :cond_1d

    .line 536
    .line 537
    move v6, v5

    .line 538
    goto :goto_7

    .line 539
    :cond_1d
    move v6, v4

    .line 540
    :goto_7
    invoke-static {v6}, LF3/m;->y(Z)V

    .line 541
    .line 542
    .line 543
    iget-object v0, v0, LJ4/B;->d:LJ4/B$a;

    .line 544
    .line 545
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 546
    .line 547
    .line 548
    :cond_1e
    invoke-virtual {v15}, LC3/w;->b()V

    .line 549
    .line 550
    .line 551
    return-void
.end method

.method public final v(II)V
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-ltz p1, :cond_0

    .line 4
    .line 5
    if-lt p2, p1, :cond_0

    .line 6
    .line 7
    move v2, v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v2, v1

    .line 10
    :goto_0
    invoke-static {v2}, LF3/m;->n(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, LJ4/o1;->getCurrentTimeline()Lz3/M;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Lz3/M;->o()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-static {p2, v2}, Ljava/lang/Math;->min(II)I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-ge p1, v2, :cond_5

    .line 26
    .line 27
    if-ne p1, p2, :cond_1

    .line 28
    .line 29
    goto/16 :goto_3

    .line 30
    .line 31
    :cond_1
    iget-object v2, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 32
    .line 33
    iget-object v2, v2, LJ4/o1$c;->a:LJ4/m4;

    .line 34
    .line 35
    iget-object v2, v2, LJ4/m4;->j:Lz3/M;

    .line 36
    .line 37
    check-cast v2, LJ4/o4;

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    new-instance v3, LUf/E$a;

    .line 43
    .line 44
    invoke-direct {v3}, LUf/E$a;-><init>()V

    .line 45
    .line 46
    .line 47
    iget-object v4, v2, LJ4/o4;->e:LUf/E;

    .line 48
    .line 49
    invoke-virtual {v4, v1, p1}, LUf/E;->J(II)LUf/E;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-virtual {v3, v5}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4}, Ljava/util/AbstractCollection;->size()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    invoke-virtual {v4, p2, v5}, LUf/E;->J(II)LUf/E;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v3, v4}, LUf/C$a;->e(Ljava/lang/Iterable;)V

    .line 65
    .line 66
    .line 67
    new-instance v4, LJ4/o4;

    .line 68
    .line 69
    invoke-virtual {v3}, LUf/E$a;->g()LUf/l0;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    iget-object v2, v2, LJ4/o4;->f:LJ4/o4$a;

    .line 74
    .line 75
    invoke-direct {v4, v3, v2}, LJ4/o4;-><init>(LUf/E;LJ4/o4$a;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, LJ4/o1;->Z()I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    sub-int v3, p2, p1

    .line 83
    .line 84
    const/4 v5, -0x1

    .line 85
    if-ge v2, p1, :cond_2

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    if-ge v2, p2, :cond_3

    .line 89
    .line 90
    move v2, v5

    .line 91
    goto :goto_1

    .line 92
    :cond_3
    sub-int/2addr v2, v3

    .line 93
    :goto_1
    if-ne v2, v5, :cond_4

    .line 94
    .line 95
    invoke-virtual {v4}, LJ4/o4;->o()I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    sub-int/2addr v2, v0

    .line 100
    invoke-static {p1, v1, v2}, LC3/d0;->j(III)I

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    new-instance v0, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    const-string v1, "Currently playing item is removed. Assumes item at "

    .line 107
    .line 108
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string v1, " is the new current item"

    .line 115
    .line 116
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :cond_4
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 127
    .line 128
    iget-object v0, v0, LJ4/o1$c;->a:LJ4/m4;

    .line 129
    .line 130
    invoke-virtual {v0, v4, v2}, LJ4/m4;->m(LJ4/o4;I)LJ4/m4;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    new-instance v5, LJ4/o1$c;

    .line 135
    .line 136
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 137
    .line 138
    iget-object v7, v0, LJ4/o1$c;->b:LJ4/s4;

    .line 139
    .line 140
    iget-object v10, v0, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 141
    .line 142
    const/4 v11, 0x0

    .line 143
    iget-object v8, v0, LJ4/o1$c;->c:Lz3/F$a;

    .line 144
    .line 145
    iget-object v9, v0, LJ4/o1$c;->d:LUf/E;

    .line 146
    .line 147
    invoke-direct/range {v5 .. v11}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 148
    .line 149
    .line 150
    const/4 v0, 0x0

    .line 151
    invoke-virtual {p0, v5, v0, v0}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 152
    .line 153
    .line 154
    iget-boolean v0, p0, LJ4/o1;->s:Z

    .line 155
    .line 156
    if-eqz v0, :cond_5

    .line 157
    .line 158
    :goto_2
    if-ge p1, p2, :cond_5

    .line 159
    .line 160
    iget-object v0, p0, LJ4/o1;->m:LJ4/o1$d;

    .line 161
    .line 162
    iget-object v0, v0, LJ4/o1$d;->d:Ljava/util/List;

    .line 163
    .line 164
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-ge p1, v0, :cond_5

    .line 169
    .line 170
    iget-object v0, p0, LJ4/o1;->i:LK4/x;

    .line 171
    .line 172
    iget-object v1, p0, LJ4/o1;->m:LJ4/o1$d;

    .line 173
    .line 174
    iget-object v1, v1, LJ4/o1$d;->d:Ljava/util/List;

    .line 175
    .line 176
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    check-cast v1, LK4/A$g;

    .line 181
    .line 182
    iget-object v1, v1, LK4/A$g;->a:LK4/y;

    .line 183
    .line 184
    invoke-virtual {v0, v1}, LK4/x;->e(LK4/y;)V

    .line 185
    .line 186
    .line 187
    add-int/lit8 p1, p1, 0x1

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_5
    :goto_3
    return-void
.end method

.method public final v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 7

    .line 1
    iget-object v2, p0, LJ4/o1;->m:LJ4/o1$d;

    .line 2
    .line 3
    const/4 v3, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    move-object v0, p0

    .line 6
    move-object v4, p1

    .line 7
    move-object v5, p2

    .line 8
    move-object v6, p3

    .line 9
    invoke-virtual/range {v0 .. v6}, LJ4/o1;->u0(ZLJ4/o1$d;ZLJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final w()V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 2
    .line 3
    invoke-virtual {p0}, LK4/x;->d()LK4/x$h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p0, p0, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/media/session/MediaController$TransportControls;->skipToPrevious()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final x()V
    .locals 0

    .line 1
    const-string p0, "Session doesn\'t support unmuting the player"

    .line 2
    .line 3
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final y()V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 2
    .line 3
    invoke-virtual {p0}, LK4/x;->d()LK4/x$h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p0, p0, LK4/x$f;->a:Landroid/media/session/MediaController$TransportControls;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/media/session/MediaController$TransportControls;->skipToNext()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final z(I)V
    .locals 9

    .line 1
    invoke-virtual {p0}, LJ4/o1;->J()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, LJ4/o1;->Q()Lz3/o;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v1, v1, Lz3/o;->b:I

    .line 10
    .line 11
    add-int/lit8 v0, v0, -0x1

    .line 12
    .line 13
    if-lt v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, LJ4/o1;->d0()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    new-instance v2, LJ4/o1$c;

    .line 20
    .line 21
    iget-object v3, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 22
    .line 23
    iget-object v3, v3, LJ4/o1$c;->a:LJ4/m4;

    .line 24
    .line 25
    invoke-virtual {v3, v0, v1}, LJ4/m4;->c(IZ)LJ4/m4;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    iget-object v0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 30
    .line 31
    iget-object v4, v0, LJ4/o1$c;->b:LJ4/s4;

    .line 32
    .line 33
    iget-object v7, v0, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 34
    .line 35
    const/4 v8, 0x0

    .line 36
    iget-object v5, v0, LJ4/o1$c;->c:Lz3/F$a;

    .line 37
    .line 38
    iget-object v6, v0, LJ4/o1$c;->d:LUf/E;

    .line 39
    .line 40
    invoke-direct/range {v2 .. v8}, LJ4/o1$c;-><init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V

    .line 41
    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-virtual {p0, v2, v0, v0}, LJ4/o1;->v0(LJ4/o1$c;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    iget-object p0, p0, LJ4/o1;->i:LK4/x;

    .line 48
    .line 49
    iget-object p0, p0, LK4/x;->a:LK4/x$c;

    .line 50
    .line 51
    iget-object p0, p0, LK4/x$b;->a:Landroid/media/session/MediaController;

    .line 52
    .line 53
    const/4 v0, -0x1

    .line 54
    invoke-virtual {p0, v0, p1}, Landroid/media/session/MediaController;->adjustVolume(II)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
