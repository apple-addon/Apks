.class public final LN6/f;
.super LN6/h;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN6/f$a;,
        LN6/f$b;
    }
.end annotation


# instance fields
.field public final p:I

.field public final q:Z

.field public final r:LN6/f$b;

.field public final s:Z

.field public final t:LM6/c;

.field public final u:Z

.field public final v:I


# direct methods
.method public constructor <init>(LN6/f$a;)V
    .locals 14

    .line 1
    const-string v0, "builder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v2, p1, LN6/h$a;->a:LN6/l;

    .line 7
    .line 8
    iget-object v3, p1, LN6/h$a;->b:LN6/j;

    .line 9
    .line 10
    iget-object v4, p1, LN6/h$a;->c:LN6/g$a;

    .line 11
    .line 12
    iget-object v5, p1, LN6/h$a;->d:LN6/g$b;

    .line 13
    .line 14
    iget-object v6, p1, LN6/h$a;->e:LN6/d;

    .line 15
    .line 16
    iget-boolean v7, p1, LN6/h$a;->f:Z

    .line 17
    .line 18
    iget-boolean v8, p1, LN6/h$a;->g:Z

    .line 19
    .line 20
    iget v9, p1, LN6/h$a;->i:I

    .line 21
    .line 22
    iget-boolean v10, p1, LN6/h$a;->h:Z

    .line 23
    .line 24
    iget-boolean v11, p1, LN6/h$a;->j:Z

    .line 25
    .line 26
    iget-boolean v12, p1, LN6/h$a;->l:Z

    .line 27
    .line 28
    iget-boolean v13, p1, LN6/h$a;->k:Z

    .line 29
    .line 30
    move-object v1, p0

    .line 31
    invoke-direct/range {v1 .. v13}, LN6/h;-><init>(LN6/l;LN6/j;LN6/g$a;LN6/g$b;LN6/d;ZZIZZZZ)V

    .line 32
    .line 33
    .line 34
    iget p0, p1, LN6/f$a;->m:I

    .line 35
    .line 36
    iput p0, v1, LN6/f;->p:I

    .line 37
    .line 38
    iget-boolean p0, p1, LN6/f$a;->n:Z

    .line 39
    .line 40
    iput-boolean p0, v1, LN6/f;->q:Z

    .line 41
    .line 42
    iget-object p0, p1, LN6/f$a;->o:LN6/f$b;

    .line 43
    .line 44
    iput-object p0, v1, LN6/f;->r:LN6/f$b;

    .line 45
    .line 46
    iget-boolean p0, p1, LN6/f$a;->p:Z

    .line 47
    .line 48
    iput-boolean p0, v1, LN6/f;->s:Z

    .line 49
    .line 50
    iget-object p0, p1, LN6/f$a;->q:LM6/c;

    .line 51
    .line 52
    iput-object p0, v1, LN6/f;->t:LM6/c;

    .line 53
    .line 54
    iget-boolean p0, p1, LN6/f$a;->r:Z

    .line 55
    .line 56
    iput-boolean p0, v1, LN6/f;->u:Z

    .line 57
    .line 58
    iget p0, p1, LN6/f$a;->s:I

    .line 59
    .line 60
    iput p0, v1, LN6/f;->v:I

    .line 61
    .line 62
    return-void
.end method


# virtual methods
.method public final finalize()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    new-instance v2, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;

    .line 4
    .line 5
    invoke-direct {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;-><init>()V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget-object v0, v1, LN6/f;->t:LM6/c;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, v0, LM6/c;->a:Ljava/util/List;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    check-cast v0, Ljava/lang/Iterable;

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, LM6/d;

    .line 33
    .line 34
    iget-object v3, v3, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;->pushBack(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catch_0
    move-exception v0

    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    :cond_0
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;->size()J

    .line 45
    .line 46
    .line 47
    iget-object v3, v1, LN6/h;->a:LN6/l;

    .line 48
    .line 49
    iget-object v5, v1, LN6/h;->c:LN6/g$a;

    .line 50
    .line 51
    iget-object v7, v1, LN6/h;->e:LN6/d;

    .line 52
    .line 53
    iget-boolean v8, v1, LN6/h;->f:Z

    .line 54
    .line 55
    iget-object v0, v1, LN6/f;->r:LN6/f$b;

    .line 56
    .line 57
    invoke-virtual {v0}, LN6/f$b;->a()I

    .line 58
    .line 59
    .line 60
    move-result v10

    .line 61
    iget-boolean v0, v1, LN6/h;->l:Z

    .line 62
    .line 63
    iget-object v4, v1, LN6/h;->b:LN6/j;

    .line 64
    .line 65
    iget-object v6, v1, LN6/h;->d:LN6/g$b;

    .line 66
    .line 67
    iget-boolean v12, v1, LN6/h;->g:Z

    .line 68
    .line 69
    iget v15, v1, LN6/h;->h:I

    .line 70
    .line 71
    iget-boolean v9, v1, LN6/h;->i:Z

    .line 72
    .line 73
    iget-boolean v11, v1, LN6/h;->m:Z

    .line 74
    .line 75
    iget-boolean v13, v1, LN6/h;->n:Z

    .line 76
    .line 77
    move-object/from16 v17, v2

    .line 78
    .line 79
    iget v2, v1, LN6/f;->p:I

    .line 80
    .line 81
    move/from16 v16, v9

    .line 82
    .line 83
    iget-boolean v9, v1, LN6/f;->q:Z

    .line 84
    .line 85
    move/from16 v21, v11

    .line 86
    .line 87
    iget-boolean v11, v1, LN6/f;->s:Z

    .line 88
    .line 89
    move/from16 v22, v13

    .line 90
    .line 91
    iget-boolean v13, v1, LN6/f;->u:Z

    .line 92
    .line 93
    iget v14, v1, LN6/f;->v:I

    .line 94
    .line 95
    move/from16 v19, v0

    .line 96
    .line 97
    move/from16 v18, v13

    .line 98
    .line 99
    move/from16 v20, v14

    .line 100
    .line 101
    const/4 v13, 0x0

    .line 102
    const/4 v14, 0x0

    .line 103
    invoke-static/range {v2 .. v22}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVItemQueryParams$SVItemQueryParamsPtr;->create(ILN6/l;LN6/j;LN6/g$a;LN6/g$b;LN6/d;ZZIZZZZIZLcom/apple/android/medialibrary/javanative/medialibrary/query/ItemInfoVector$ItemInfoVectorNative;ZZIZZ)Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iget-object v2, v1, LN6/h;->k:LM6/d;

    .line 108
    .line 109
    if-eqz v2, :cond_1

    .line 110
    .line 111
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsNative;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    iget-object v1, v1, LN6/h;->k:LM6/d;

    .line 116
    .line 117
    iget-object v1, v1, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 118
    .line 119
    invoke-virtual {v2, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsNative;->setItemInfo(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;)V

    .line 120
    .line 121
    .line 122
    :cond_1
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    return-object v0
.end method
