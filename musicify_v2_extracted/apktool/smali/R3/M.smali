.class public final LR3/M;
.super Lz3/M;
.source "MusicApp"


# static fields
.field public static final s:Ljava/lang/Object;


# instance fields
.field public final e:J

.field public final f:J

.field public final g:J

.field public final h:J

.field public final i:J

.field public final j:J

.field public final k:J

.field public final l:Z

.field public final m:Z

.field public final n:Z

.field public final o:LBd/c;

.field public final p:Lz3/w;

.field public final q:Lz3/w$f;

.field public final r:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "Lz3/n;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LR3/M;->s:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v0, Lz3/w$c$a;

    .line 9
    .line 10
    invoke-direct {v0}, Lz3/w$c$a;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lz3/w$e$a;

    .line 14
    .line 15
    invoke-direct {v1}, Lz3/w$e$a;-><init>()V

    .line 16
    .line 17
    .line 18
    sget-object v7, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 19
    .line 20
    sget-object v9, LUf/l0;->e:LUf/l0;

    .line 21
    .line 22
    new-instance v12, Lz3/w$f$a;

    .line 23
    .line 24
    invoke-direct {v12}, Lz3/w$f$a;-><init>()V

    .line 25
    .line 26
    .line 27
    sget-object v2, Lz3/w$h;->d:Lz3/w$h;

    .line 28
    .line 29
    sget-object v3, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 30
    .line 31
    iget-object v2, v1, Lz3/w$e$a;->b:Landroid/net/Uri;

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    iget-object v2, v1, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 36
    .line 37
    if-eqz v2, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v2, 0x0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    :goto_0
    const/4 v2, 0x1

    .line 43
    :goto_1
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 44
    .line 45
    .line 46
    if-eqz v3, :cond_3

    .line 47
    .line 48
    new-instance v2, Lz3/w$g;

    .line 49
    .line 50
    iget-object v4, v1, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 51
    .line 52
    if-eqz v4, :cond_2

    .line 53
    .line 54
    new-instance v4, Lz3/w$e;

    .line 55
    .line 56
    invoke-direct {v4, v1}, Lz3/w$e;-><init>(Lz3/w$e$a;)V

    .line 57
    .line 58
    .line 59
    :goto_2
    move-object v5, v4

    .line 60
    goto :goto_3

    .line 61
    :cond_2
    const/4 v4, 0x0

    .line 62
    goto :goto_2

    .line 63
    :goto_3
    const/4 v8, 0x0

    .line 64
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    const/4 v4, 0x0

    .line 70
    const/4 v6, 0x0

    .line 71
    invoke-direct/range {v2 .. v11}, Lz3/w$g;-><init>(Landroid/net/Uri;Ljava/lang/String;Lz3/w$e;Lz3/w$a;Ljava/util/List;Ljava/lang/String;LUf/E;J)V

    .line 72
    .line 73
    .line 74
    :cond_3
    new-instance v1, Lz3/w;

    .line 75
    .line 76
    new-instance v1, Lz3/w$d;

    .line 77
    .line 78
    invoke-direct {v1, v0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 79
    .line 80
    .line 81
    new-instance v0, Lz3/w$f;

    .line 82
    .line 83
    invoke-direct {v0, v12}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 84
    .line 85
    .line 86
    sget-object v0, Lz3/y;->L:Lz3/y;

    .line 87
    .line 88
    return-void
.end method

.method public constructor <init>(JJJJJJZZZLBd/c;Lz3/w;Lz3/w$f;LUf/E;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Lz3/M;-><init>()V

    .line 6
    iput-wide p1, p0, LR3/M;->e:J

    .line 7
    iput-wide p3, p0, LR3/M;->f:J

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    iput-wide p1, p0, LR3/M;->g:J

    .line 9
    iput-wide p5, p0, LR3/M;->h:J

    .line 10
    iput-wide p7, p0, LR3/M;->i:J

    .line 11
    iput-wide p9, p0, LR3/M;->j:J

    .line 12
    iput-wide p11, p0, LR3/M;->k:J

    .line 13
    iput-boolean p13, p0, LR3/M;->l:Z

    .line 14
    iput-boolean p14, p0, LR3/M;->m:Z

    .line 15
    iput-boolean p15, p0, LR3/M;->n:Z

    move-object/from16 p1, p16

    .line 16
    iput-object p1, p0, LR3/M;->o:LBd/c;

    .line 17
    invoke-virtual/range {p17 .. p17}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 p1, p17

    .line 18
    iput-object p1, p0, LR3/M;->p:Lz3/w;

    move-object/from16 p1, p18

    .line 19
    iput-object p1, p0, LR3/M;->q:Lz3/w$f;

    move-object/from16 p1, p19

    .line 20
    iput-object p1, p0, LR3/M;->r:LUf/E;

    return-void
.end method

.method public constructor <init>(JZZLz3/w;)V
    .locals 20

    move-object/from16 v0, p5

    if-eqz p4, :cond_0

    .line 1
    iget-object v1, v0, Lz3/w;->c:Lz3/w$f;

    :goto_0
    move-object/from16 v18, v1

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    goto :goto_0

    .line 2
    :goto_1
    sget-object v1, LUf/E;->b:LUf/E$b;

    .line 3
    sget-object v19, LUf/l0;->e:LUf/l0;

    const-wide/16 v9, 0x0

    const-wide/16 v11, 0x0

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    move-wide/from16 v7, p1

    move-wide/from16 v5, p1

    move/from16 v13, p3

    move-object/from16 v17, v0

    move-object/from16 v0, p0

    .line 4
    invoke-direct/range {v0 .. v19}, LR3/M;-><init>(JJJJJJZZZLBd/c;Lz3/w;Lz3/w$f;LUf/E;)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)I
    .locals 0

    .line 1
    sget-object p0, LR3/M;->s:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, -0x1

    .line 12
    return p0
.end method

.method public final f(ILz3/M$b;Z)Lz3/M$b;
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p1, v0}, LF3/m;->s(II)V

    .line 3
    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    sget-object p1, LR3/M;->s:Ljava/lang/Object;

    .line 8
    .line 9
    :goto_0
    move-object v2, p1

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    goto :goto_0

    .line 13
    :goto_1
    iget-wide v0, p0, LR3/M;->j:J

    .line 14
    .line 15
    neg-long v6, v0

    .line 16
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    sget-object v8, Lz3/a;->f:Lz3/a;

    .line 20
    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v1, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    iget-wide v4, p0, LR3/M;->h:J

    .line 25
    .line 26
    move-object v0, p2

    .line 27
    invoke-virtual/range {v0 .. v9}, Lz3/M$b;->i(Ljava/lang/Object;Ljava/lang/Object;IJJLz3/a;Z)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public final h()I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final l(I)Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    invoke-static {p1, p0}, LF3/m;->s(II)V

    .line 3
    .line 4
    .line 5
    sget-object p0, LR3/M;->s:Ljava/lang/Object;

    .line 6
    .line 7
    return-object p0
.end method

.method public final m(ILz3/M$d;J)Lz3/M$d;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    move/from16 v2, p1

    .line 5
    .line 6
    invoke-static {v2, v1}, LF3/m;->s(II)V

    .line 7
    .line 8
    .line 9
    iget-wide v1, v0, LR3/M;->k:J

    .line 10
    .line 11
    iget-boolean v14, v0, LR3/M;->m:Z

    .line 12
    .line 13
    if-eqz v14, :cond_1

    .line 14
    .line 15
    iget-boolean v3, v0, LR3/M;->n:Z

    .line 16
    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    const-wide/16 v3, 0x0

    .line 20
    .line 21
    cmp-long v3, p3, v3

    .line 22
    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    iget-wide v3, v0, LR3/M;->i:J

    .line 26
    .line 27
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    cmp-long v7, v3, v5

    .line 33
    .line 34
    if-nez v7, :cond_0

    .line 35
    .line 36
    :goto_0
    move-wide/from16 v16, v5

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    add-long v1, v1, p3

    .line 40
    .line 41
    cmp-long v3, v1, v3

    .line 42
    .line 43
    if-lez v3, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move-wide/from16 v16, v1

    .line 47
    .line 48
    :goto_1
    sget-object v4, Lz3/M$d;->r:Ljava/lang/Object;

    .line 49
    .line 50
    const/16 v20, 0x0

    .line 51
    .line 52
    const/16 v21, 0x0

    .line 53
    .line 54
    iget-object v5, v0, LR3/M;->p:Lz3/w;

    .line 55
    .line 56
    iget-object v6, v0, LR3/M;->o:LBd/c;

    .line 57
    .line 58
    iget-wide v7, v0, LR3/M;->e:J

    .line 59
    .line 60
    iget-wide v9, v0, LR3/M;->f:J

    .line 61
    .line 62
    iget-wide v11, v0, LR3/M;->g:J

    .line 63
    .line 64
    iget-boolean v13, v0, LR3/M;->l:Z

    .line 65
    .line 66
    iget-object v15, v0, LR3/M;->q:Lz3/w$f;

    .line 67
    .line 68
    iget-wide v1, v0, LR3/M;->i:J

    .line 69
    .line 70
    move-wide/from16 v18, v1

    .line 71
    .line 72
    iget-wide v1, v0, LR3/M;->j:J

    .line 73
    .line 74
    iget-object v0, v0, LR3/M;->r:LUf/E;

    .line 75
    .line 76
    move-object/from16 v3, p2

    .line 77
    .line 78
    move-object/from16 v24, v0

    .line 79
    .line 80
    move-wide/from16 v22, v1

    .line 81
    .line 82
    invoke-virtual/range {v3 .. v24}, Lz3/M$d;->c(Ljava/lang/Object;Lz3/w;LBd/c;JJJZZLz3/w$f;JJIIJLUf/E;)V

    .line 83
    .line 84
    .line 85
    return-object p2
.end method

.method public final o()I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method
