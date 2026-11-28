.class public final Lcom/auraudio/music/database/entity/local/AudioModelCursor;
.super Lio/objectbox/Cursor;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/database/entity/local/AudioModelCursor$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lio/objectbox/Cursor<",
        "Lcom/auraudio/music/database/entity/local/AudioModel;",
        ">;"
    }
.end annotation


# static fields
.field public static final l:Lcom/auraudio/music/database/entity/local/d$a;

.field public static final m:I

.field public static final n:I

.field public static final o:I

.field public static final p:I

.field public static final q:I

.field public static final r:I

.field public static final s:I

.field public static final t:I

.field public static final u:I

.field public static final v:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/database/entity/local/d;->f:Lcom/auraudio/music/database/entity/local/d$a;

    .line 2
    .line 3
    sput-object v0, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->l:Lcom/auraudio/music/database/entity/local/d$a;

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/database/entity/local/d;->i:LS9/m;

    .line 6
    .line 7
    iget v0, v0, LS9/m;->c:I

    .line 8
    .line 9
    sput v0, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->m:I

    .line 10
    .line 11
    sget-object v0, Lcom/auraudio/music/database/entity/local/d;->j:LS9/m;

    .line 12
    .line 13
    iget v0, v0, LS9/m;->c:I

    .line 14
    .line 15
    sput v0, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->n:I

    .line 16
    .line 17
    sget-object v0, Lcom/auraudio/music/database/entity/local/d;->k:LS9/m;

    .line 18
    .line 19
    iget v0, v0, LS9/m;->c:I

    .line 20
    .line 21
    sput v0, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->o:I

    .line 22
    .line 23
    sget-object v0, Lcom/auraudio/music/database/entity/local/d;->l:LS9/m;

    .line 24
    .line 25
    iget v0, v0, LS9/m;->c:I

    .line 26
    .line 27
    sput v0, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->p:I

    .line 28
    .line 29
    sget-object v0, Lcom/auraudio/music/database/entity/local/d;->m:LS9/m;

    .line 30
    .line 31
    iget v0, v0, LS9/m;->c:I

    .line 32
    .line 33
    sput v0, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->q:I

    .line 34
    .line 35
    sget-object v0, Lcom/auraudio/music/database/entity/local/d;->n:LS9/m;

    .line 36
    .line 37
    iget v0, v0, LS9/m;->c:I

    .line 38
    .line 39
    sput v0, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->r:I

    .line 40
    .line 41
    sget-object v0, Lcom/auraudio/music/database/entity/local/d;->o:LS9/m;

    .line 42
    .line 43
    iget v0, v0, LS9/m;->c:I

    .line 44
    .line 45
    sput v0, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->s:I

    .line 46
    .line 47
    sget-object v0, Lcom/auraudio/music/database/entity/local/d;->p:LS9/m;

    .line 48
    .line 49
    iget v0, v0, LS9/m;->c:I

    .line 50
    .line 51
    sput v0, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->t:I

    .line 52
    .line 53
    sget-object v0, Lcom/auraudio/music/database/entity/local/d;->q:LS9/m;

    .line 54
    .line 55
    iget v0, v0, LS9/m;->c:I

    .line 56
    .line 57
    sput v0, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->u:I

    .line 58
    .line 59
    sget-object v0, Lcom/auraudio/music/database/entity/local/d;->r:LS9/m;

    .line 60
    .line 61
    iget v0, v0, LS9/m;->c:I

    .line 62
    .line 63
    sput v0, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->v:I

    .line 64
    .line 65
    return-void
.end method

.method public constructor <init>(Lio/objectbox/Transaction;JLio/objectbox/BoxStore;)V
    .locals 6

    .line 1
    sget-object v4, Lcom/auraudio/music/database/entity/local/d;->g:Lcom/auraudio/music/database/entity/local/d;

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
    check-cast p1, Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->S0(Lcom/auraudio/music/database/entity/local/AudioModel;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public P0(Lcom/auraudio/music/database/entity/local/AudioModel;)J
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->l:Lcom/auraudio/music/database/entity/local/d$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/database/entity/local/d$a;->b(Lcom/auraudio/music/database/entity/local/AudioModel;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public S0(Lcom/auraudio/music/database/entity/local/AudioModel;)J
    .locals 66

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
    const/4 v15, 0x0

    .line 8
    if-eqz v8, :cond_0

    .line 9
    .line 10
    sget v2, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->n:I

    .line 11
    .line 12
    move v7, v2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v7, 0x0

    .line 15
    :goto_0
    iget-object v10, v1, Lcom/auraudio/music/database/entity/local/AudioModel;->uri:Ljava/lang/String;

    .line 16
    .line 17
    if-eqz v10, :cond_1

    .line 18
    .line 19
    sget v2, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->s:I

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
    iget-object v12, v1, Lcom/auraudio/music/database/entity/local/AudioModel;->lrcEncoding:Ljava/lang/String;

    .line 25
    .line 26
    if-eqz v12, :cond_2

    .line 27
    .line 28
    sget v2, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->t:I

    .line 29
    .line 30
    move v11, v2

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    const/4 v11, 0x0

    .line 33
    :goto_2
    iget-object v14, v1, Lcom/auraudio/music/database/entity/local/AudioModel;->lrcUri:Ljava/lang/String;

    .line 34
    .line 35
    if-eqz v14, :cond_3

    .line 36
    .line 37
    sget v2, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->u:I

    .line 38
    .line 39
    move v13, v2

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    const/4 v13, 0x0

    .line 42
    :goto_3
    iget-wide v2, v0, Lio/objectbox/Cursor;->b:J

    .line 43
    .line 44
    const-wide/16 v4, 0x0

    .line 45
    .line 46
    const/4 v6, 0x1

    .line 47
    invoke-static/range {v2 .. v14}, Lio/objectbox/Cursor;->collect400000(JJIILjava/lang/String;ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;)J

    .line 48
    .line 49
    .line 50
    iget-object v2, v1, Lcom/auraudio/music/database/entity/local/AudioModel;->metaEncoding:Ljava/lang/String;

    .line 51
    .line 52
    if-eqz v2, :cond_4

    .line 53
    .line 54
    sget v15, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->v:I

    .line 55
    .line 56
    move/from16 v21, v15

    .line 57
    .line 58
    goto :goto_4

    .line 59
    :cond_4
    const/16 v21, 0x0

    .line 60
    .line 61
    :goto_4
    iget-wide v3, v0, Lio/objectbox/Cursor;->b:J

    .line 62
    .line 63
    sget v29, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->o:I

    .line 64
    .line 65
    iget-wide v5, v1, Lcom/auraudio/music/database/entity/BaseModel;->created_at:J

    .line 66
    .line 67
    sget v32, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->p:I

    .line 68
    .line 69
    iget-wide v7, v1, Lcom/auraudio/music/database/entity/BaseModel;->updated_at:J

    .line 70
    .line 71
    sget v35, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->q:I

    .line 72
    .line 73
    iget-wide v9, v1, Lcom/auraudio/music/database/entity/BaseModel;->deleted_at:J

    .line 74
    .line 75
    sget v38, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->m:I

    .line 76
    .line 77
    iget-boolean v11, v1, Lcom/auraudio/music/database/entity/BaseModel;->enable:Z

    .line 78
    .line 79
    const/16 v46, 0x0

    .line 80
    .line 81
    const-wide/16 v47, 0x0

    .line 82
    .line 83
    const-wide/16 v18, 0x0

    .line 84
    .line 85
    const/16 v20, 0x0

    .line 86
    .line 87
    const/16 v23, 0x0

    .line 88
    .line 89
    const/16 v24, 0x0

    .line 90
    .line 91
    const/16 v25, 0x0

    .line 92
    .line 93
    const/16 v26, 0x0

    .line 94
    .line 95
    const/16 v27, 0x0

    .line 96
    .line 97
    const/16 v28, 0x0

    .line 98
    .line 99
    const/16 v40, 0x0

    .line 100
    .line 101
    const/16 v41, 0x0

    .line 102
    .line 103
    const/16 v42, 0x0

    .line 104
    .line 105
    const/16 v43, 0x0

    .line 106
    .line 107
    const/16 v44, 0x0

    .line 108
    .line 109
    const/16 v45, 0x0

    .line 110
    .line 111
    move-wide/from16 v16, v3

    .line 112
    .line 113
    move-object/from16 v22, v2

    .line 114
    .line 115
    move-wide/from16 v30, v5

    .line 116
    .line 117
    move-wide/from16 v33, v7

    .line 118
    .line 119
    move-wide/from16 v36, v9

    .line 120
    .line 121
    move/from16 v39, v11

    .line 122
    .line 123
    invoke-static/range {v16 .. v48}, Lio/objectbox/Cursor;->collect313311(JJIILjava/lang/String;ILjava/lang/String;ILjava/lang/String;I[BIJIJIJIIIIIIIFID)J

    .line 124
    .line 125
    .line 126
    iget-wide v2, v0, Lio/objectbox/Cursor;->b:J

    .line 127
    .line 128
    move-wide/from16 v49, v2

    .line 129
    .line 130
    iget-wide v2, v1, Lcom/auraudio/music/database/entity/BaseModel;->id:J

    .line 131
    .line 132
    move-wide/from16 v51, v2

    .line 133
    .line 134
    sget v54, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->r:I

    .line 135
    .line 136
    iget-wide v2, v1, Lcom/auraudio/music/database/entity/BaseModel;->create_by:J

    .line 137
    .line 138
    move-wide/from16 v55, v2

    .line 139
    .line 140
    const/16 v63, 0x0

    .line 141
    .line 142
    const-wide/16 v64, 0x0

    .line 143
    .line 144
    const/16 v53, 0x2

    .line 145
    .line 146
    const/16 v57, 0x0

    .line 147
    .line 148
    const-wide/16 v58, 0x0

    .line 149
    .line 150
    const/16 v60, 0x0

    .line 151
    .line 152
    const-wide/16 v61, 0x0

    .line 153
    .line 154
    invoke-static/range {v49 .. v65}, Lio/objectbox/Cursor;->collect004000(JJIIJIJIJIJ)J

    .line 155
    .line 156
    .line 157
    move-result-wide v2

    .line 158
    iput-wide v2, v1, Lcom/auraudio/music/database/entity/BaseModel;->id:J

    .line 159
    .line 160
    return-wide v2
.end method

.method public bridge synthetic u(Ljava/lang/Object;)J
    .locals 2

    .line 1
    check-cast p1, Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/database/entity/local/AudioModelCursor;->P0(Lcom/auraudio/music/database/entity/local/AudioModel;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method
