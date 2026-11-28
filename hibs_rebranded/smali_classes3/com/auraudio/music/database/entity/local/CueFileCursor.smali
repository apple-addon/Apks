.class public final Lcom/auraudio/music/database/entity/local/CueFileCursor;
.super Lio/objectbox/Cursor;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/database/entity/local/CueFileCursor$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lio/objectbox/Cursor<",
        "Lcom/auraudio/music/database/entity/local/CueFile;",
        ">;"
    }
.end annotation


# static fields
.field public static final l:Lcom/auraudio/music/database/entity/local/e$a;

.field public static final m:I

.field public static final n:I

.field public static final o:I

.field public static final p:I

.field public static final q:I

.field public static final r:I

.field public static final s:I

.field public static final t:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/database/entity/local/e;->f:Lcom/auraudio/music/database/entity/local/e$a;

    .line 2
    .line 3
    sput-object v0, Lcom/auraudio/music/database/entity/local/CueFileCursor;->l:Lcom/auraudio/music/database/entity/local/e$a;

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/database/entity/local/e;->i:LS9/m;

    .line 6
    .line 7
    iget v0, v0, LS9/m;->c:I

    .line 8
    .line 9
    sput v0, Lcom/auraudio/music/database/entity/local/CueFileCursor;->m:I

    .line 10
    .line 11
    sget-object v0, Lcom/auraudio/music/database/entity/local/e;->j:LS9/m;

    .line 12
    .line 13
    iget v0, v0, LS9/m;->c:I

    .line 14
    .line 15
    sput v0, Lcom/auraudio/music/database/entity/local/CueFileCursor;->n:I

    .line 16
    .line 17
    sget-object v0, Lcom/auraudio/music/database/entity/local/e;->k:LS9/m;

    .line 18
    .line 19
    iget v0, v0, LS9/m;->c:I

    .line 20
    .line 21
    sput v0, Lcom/auraudio/music/database/entity/local/CueFileCursor;->o:I

    .line 22
    .line 23
    sget-object v0, Lcom/auraudio/music/database/entity/local/e;->l:LS9/m;

    .line 24
    .line 25
    iget v0, v0, LS9/m;->c:I

    .line 26
    .line 27
    sput v0, Lcom/auraudio/music/database/entity/local/CueFileCursor;->p:I

    .line 28
    .line 29
    sget-object v0, Lcom/auraudio/music/database/entity/local/e;->m:LS9/m;

    .line 30
    .line 31
    iget v0, v0, LS9/m;->c:I

    .line 32
    .line 33
    sput v0, Lcom/auraudio/music/database/entity/local/CueFileCursor;->q:I

    .line 34
    .line 35
    sget-object v0, Lcom/auraudio/music/database/entity/local/e;->n:LS9/m;

    .line 36
    .line 37
    iget v0, v0, LS9/m;->c:I

    .line 38
    .line 39
    sput v0, Lcom/auraudio/music/database/entity/local/CueFileCursor;->r:I

    .line 40
    .line 41
    sget-object v0, Lcom/auraudio/music/database/entity/local/e;->o:LS9/m;

    .line 42
    .line 43
    iget v0, v0, LS9/m;->c:I

    .line 44
    .line 45
    sput v0, Lcom/auraudio/music/database/entity/local/CueFileCursor;->s:I

    .line 46
    .line 47
    sget-object v0, Lcom/auraudio/music/database/entity/local/e;->p:LS9/m;

    .line 48
    .line 49
    iget v0, v0, LS9/m;->c:I

    .line 50
    .line 51
    sput v0, Lcom/auraudio/music/database/entity/local/CueFileCursor;->t:I

    .line 52
    .line 53
    return-void
.end method

.method public constructor <init>(Lio/objectbox/Transaction;JLio/objectbox/BoxStore;)V
    .locals 6

    .line 1
    sget-object v4, Lcom/auraudio/music/database/entity/local/e;->g:Lcom/auraudio/music/database/entity/local/e;

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-wide v2, p2

    .line 6
    move-object v5, p4

    .line 7
    invoke-direct/range {v0 .. v5}, Lio/objectbox/Cursor;-><init>(Lio/objectbox/Transaction;JLS9/h;Lio/objectbox/BoxStore;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic B0(Ljava/lang/Object;)J
    .locals 2

    .line 1
    check-cast p1, Lcom/auraudio/music/database/entity/local/CueFile;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/database/entity/local/CueFileCursor;->S0(Lcom/auraudio/music/database/entity/local/CueFile;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public P0(Lcom/auraudio/music/database/entity/local/CueFile;)J
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/database/entity/local/CueFileCursor;->l:Lcom/auraudio/music/database/entity/local/e$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/database/entity/local/e$a;->b(Lcom/auraudio/music/database/entity/local/CueFile;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public S0(Lcom/auraudio/music/database/entity/local/CueFile;)J
    .locals 54

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v8, v1, Lcom/auraudio/music/database/entity/BaseModel;->remark:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v8, :cond_0

    .line 9
    .line 10
    sget v3, Lcom/auraudio/music/database/entity/local/CueFileCursor;->n:I

    .line 11
    .line 12
    move v7, v3

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v7, 0x0

    .line 15
    :goto_0
    iget-object v10, v1, Lcom/auraudio/music/database/entity/local/CueFile;->path:Ljava/lang/String;

    .line 16
    .line 17
    if-eqz v10, :cond_1

    .line 18
    .line 19
    sget v2, Lcom/auraudio/music/database/entity/local/CueFileCursor;->s:I

    .line 20
    .line 21
    move v9, v2

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    const/4 v9, 0x0

    .line 24
    :goto_1
    iget-wide v2, v0, Lio/objectbox/Cursor;->b:J

    .line 25
    .line 26
    sget v15, Lcom/auraudio/music/database/entity/local/CueFileCursor;->o:I

    .line 27
    .line 28
    iget-wide v13, v1, Lcom/auraudio/music/database/entity/BaseModel;->created_at:J

    .line 29
    .line 30
    sget v18, Lcom/auraudio/music/database/entity/local/CueFileCursor;->p:I

    .line 31
    .line 32
    iget-wide v11, v1, Lcom/auraudio/music/database/entity/BaseModel;->updated_at:J

    .line 33
    .line 34
    sget v21, Lcom/auraudio/music/database/entity/local/CueFileCursor;->q:I

    .line 35
    .line 36
    iget-wide v4, v1, Lcom/auraudio/music/database/entity/BaseModel;->deleted_at:J

    .line 37
    .line 38
    sget v24, Lcom/auraudio/music/database/entity/local/CueFileCursor;->m:I

    .line 39
    .line 40
    iget-boolean v6, v1, Lcom/auraudio/music/database/entity/BaseModel;->enable:Z

    .line 41
    .line 42
    const/16 v32, 0x0

    .line 43
    .line 44
    const-wide/16 v33, 0x0

    .line 45
    .line 46
    const-wide/16 v16, 0x0

    .line 47
    .line 48
    move-wide/from16 v22, v4

    .line 49
    .line 50
    move-wide/from16 v4, v16

    .line 51
    .line 52
    const/16 v16, 0x1

    .line 53
    .line 54
    move/from16 v25, v6

    .line 55
    .line 56
    move/from16 v6, v16

    .line 57
    .line 58
    const/16 v16, 0x0

    .line 59
    .line 60
    move-wide/from16 v19, v11

    .line 61
    .line 62
    move/from16 v11, v16

    .line 63
    .line 64
    const/4 v12, 0x0

    .line 65
    move-wide/from16 v35, v13

    .line 66
    .line 67
    move/from16 v13, v16

    .line 68
    .line 69
    const/4 v14, 0x0

    .line 70
    const/16 v26, 0x0

    .line 71
    .line 72
    const/16 v27, 0x0

    .line 73
    .line 74
    const/16 v28, 0x0

    .line 75
    .line 76
    const/16 v29, 0x0

    .line 77
    .line 78
    const/16 v30, 0x0

    .line 79
    .line 80
    const/16 v31, 0x0

    .line 81
    .line 82
    move-wide/from16 v16, v35

    .line 83
    .line 84
    invoke-static/range {v2 .. v34}, Lio/objectbox/Cursor;->collect313311(JJIILjava/lang/String;ILjava/lang/String;ILjava/lang/String;I[BIJIJIJIIIIIIIFID)J

    .line 85
    .line 86
    .line 87
    iget-wide v2, v0, Lio/objectbox/Cursor;->b:J

    .line 88
    .line 89
    move-wide/from16 v37, v2

    .line 90
    .line 91
    iget-wide v2, v1, Lcom/auraudio/music/database/entity/BaseModel;->id:J

    .line 92
    .line 93
    move-wide/from16 v39, v2

    .line 94
    .line 95
    sget v42, Lcom/auraudio/music/database/entity/local/CueFileCursor;->r:I

    .line 96
    .line 97
    iget-wide v2, v1, Lcom/auraudio/music/database/entity/BaseModel;->create_by:J

    .line 98
    .line 99
    move-wide/from16 v43, v2

    .line 100
    .line 101
    sget v45, Lcom/auraudio/music/database/entity/local/CueFileCursor;->t:I

    .line 102
    .line 103
    iget-wide v2, v1, Lcom/auraudio/music/database/entity/local/CueFile;->expired_at:J

    .line 104
    .line 105
    move-wide/from16 v46, v2

    .line 106
    .line 107
    const/16 v51, 0x0

    .line 108
    .line 109
    const-wide/16 v52, 0x0

    .line 110
    .line 111
    const/16 v41, 0x2

    .line 112
    .line 113
    const/16 v48, 0x0

    .line 114
    .line 115
    const-wide/16 v49, 0x0

    .line 116
    .line 117
    invoke-static/range {v37 .. v53}, Lio/objectbox/Cursor;->collect004000(JJIIJIJIJIJ)J

    .line 118
    .line 119
    .line 120
    move-result-wide v2

    .line 121
    iput-wide v2, v1, Lcom/auraudio/music/database/entity/BaseModel;->id:J

    .line 122
    .line 123
    return-wide v2
.end method

.method public bridge synthetic u(Ljava/lang/Object;)J
    .locals 2

    .line 1
    check-cast p1, Lcom/auraudio/music/database/entity/local/CueFile;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/database/entity/local/CueFileCursor;->P0(Lcom/auraudio/music/database/entity/local/CueFile;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method
