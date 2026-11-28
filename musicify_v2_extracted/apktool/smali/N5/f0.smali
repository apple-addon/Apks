.class public final synthetic LN5/f0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/work/impl/WorkDatabase;

.field public final synthetic b:LU5/z;

.field public final synthetic c:LU5/z;

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/util/Set;

.field public final synthetic g:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/WorkDatabase;LU5/z;LU5/z;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN5/f0;->a:Landroidx/work/impl/WorkDatabase;

    .line 5
    .line 6
    iput-object p2, p0, LN5/f0;->b:LU5/z;

    .line 7
    .line 8
    iput-object p3, p0, LN5/f0;->c:LU5/z;

    .line 9
    .line 10
    iput-object p4, p0, LN5/f0;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, LN5/f0;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, LN5/f0;->f:Ljava/util/Set;

    .line 15
    .line 16
    iput-boolean p7, p0, LN5/f0;->g:Z

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LN5/f0;->a:Landroidx/work/impl/WorkDatabase;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->h()LU5/U;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iget-object v4, v0, LN5/f0;->b:LU5/z;

    .line 14
    .line 15
    iget-object v7, v4, LU5/z;->b:LM5/C$b;

    .line 16
    .line 17
    iget-wide v11, v4, LU5/z;->n:J

    .line 18
    .line 19
    iget v5, v4, LU5/z;->t:I

    .line 20
    .line 21
    const/4 v6, 0x1

    .line 22
    add-int/lit8 v14, v5, 0x1

    .line 23
    .line 24
    iget-wide v8, v4, LU5/z;->u:J

    .line 25
    .line 26
    iget v5, v4, LU5/z;->v:I

    .line 27
    .line 28
    move/from16 v17, v5

    .line 29
    .line 30
    iget-object v5, v0, LN5/f0;->c:LU5/z;

    .line 31
    .line 32
    iget v10, v4, LU5/z;->k:I

    .line 33
    .line 34
    iget v13, v4, LU5/z;->s:I

    .line 35
    .line 36
    move v4, v6

    .line 37
    const/4 v6, 0x0

    .line 38
    move-wide v15, v8

    .line 39
    const/4 v8, 0x0

    .line 40
    const/4 v9, 0x0

    .line 41
    const v18, 0x1c3dbfd

    .line 42
    .line 43
    .line 44
    invoke-static/range {v5 .. v18}, LU5/z;->b(LU5/z;Ljava/lang/String;LM5/C$b;Ljava/lang/String;Landroidx/work/b;IJIIJII)LU5/z;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    iget v7, v5, LU5/z;->v:I

    .line 49
    .line 50
    if-ne v7, v4, :cond_0

    .line 51
    .line 52
    iget-wide v7, v5, LU5/z;->u:J

    .line 53
    .line 54
    iput-wide v7, v6, LU5/z;->u:J

    .line 55
    .line 56
    iget v5, v6, LU5/z;->v:I

    .line 57
    .line 58
    add-int/2addr v5, v4

    .line 59
    iput v5, v6, LU5/z;->v:I

    .line 60
    .line 61
    :cond_0
    iget-object v4, v0, LN5/f0;->d:Ljava/util/List;

    .line 62
    .line 63
    invoke-static {v4, v6}, Landroidx/work/impl/utils/e;->b(Ljava/util/List;LU5/z;)LU5/z;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-interface {v2, v4}, LU5/A;->v(LU5/z;)V

    .line 68
    .line 69
    .line 70
    iget-object v4, v0, LN5/f0;->e:Ljava/lang/String;

    .line 71
    .line 72
    invoke-interface {v3, v4}, LU5/U;->c(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget-object v5, v0, LN5/f0;->f:Ljava/util/Set;

    .line 76
    .line 77
    invoke-interface {v3, v4, v5}, LU5/U;->d(Ljava/lang/String;Ljava/util/Set;)V

    .line 78
    .line 79
    .line 80
    iget-boolean v0, v0, LN5/f0;->g:Z

    .line 81
    .line 82
    if-nez v0, :cond_1

    .line 83
    .line 84
    const-wide/16 v5, -0x1

    .line 85
    .line 86
    invoke-interface {v2, v5, v6, v4}, LU5/A;->c(JLjava/lang/String;)I

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->f()LU5/w;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-interface {v0, v4}, LU5/w;->a(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :cond_1
    return-void
.end method
