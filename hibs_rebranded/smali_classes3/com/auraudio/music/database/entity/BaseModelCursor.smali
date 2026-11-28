.class public final Lcom/auraudio/music/database/entity/BaseModelCursor;
.super Lio/objectbox/Cursor;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/database/entity/BaseModelCursor$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lio/objectbox/Cursor<",
        "Lcom/auraudio/music/database/entity/BaseModel;",
        ">;"
    }
.end annotation


# static fields
.field public static final l:Lcom/auraudio/music/database/entity/a$a;

.field public static final m:I

.field public static final n:I

.field public static final o:I

.field public static final p:I

.field public static final q:I

.field public static final r:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/database/entity/a;->f:Lcom/auraudio/music/database/entity/a$a;

    .line 2
    .line 3
    sput-object v0, Lcom/auraudio/music/database/entity/BaseModelCursor;->l:Lcom/auraudio/music/database/entity/a$a;

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/database/entity/a;->i:LS9/m;

    .line 6
    .line 7
    iget v0, v0, LS9/m;->c:I

    .line 8
    .line 9
    sput v0, Lcom/auraudio/music/database/entity/BaseModelCursor;->m:I

    .line 10
    .line 11
    sget-object v0, Lcom/auraudio/music/database/entity/a;->j:LS9/m;

    .line 12
    .line 13
    iget v0, v0, LS9/m;->c:I

    .line 14
    .line 15
    sput v0, Lcom/auraudio/music/database/entity/BaseModelCursor;->n:I

    .line 16
    .line 17
    sget-object v0, Lcom/auraudio/music/database/entity/a;->k:LS9/m;

    .line 18
    .line 19
    iget v0, v0, LS9/m;->c:I

    .line 20
    .line 21
    sput v0, Lcom/auraudio/music/database/entity/BaseModelCursor;->o:I

    .line 22
    .line 23
    sget-object v0, Lcom/auraudio/music/database/entity/a;->l:LS9/m;

    .line 24
    .line 25
    iget v0, v0, LS9/m;->c:I

    .line 26
    .line 27
    sput v0, Lcom/auraudio/music/database/entity/BaseModelCursor;->p:I

    .line 28
    .line 29
    sget-object v0, Lcom/auraudio/music/database/entity/a;->m:LS9/m;

    .line 30
    .line 31
    iget v0, v0, LS9/m;->c:I

    .line 32
    .line 33
    sput v0, Lcom/auraudio/music/database/entity/BaseModelCursor;->q:I

    .line 34
    .line 35
    sget-object v0, Lcom/auraudio/music/database/entity/a;->n:LS9/m;

    .line 36
    .line 37
    iget v0, v0, LS9/m;->c:I

    .line 38
    .line 39
    sput v0, Lcom/auraudio/music/database/entity/BaseModelCursor;->r:I

    .line 40
    .line 41
    return-void
.end method

.method public constructor <init>(Lio/objectbox/Transaction;JLio/objectbox/BoxStore;)V
    .locals 6

    .line 1
    sget-object v4, Lcom/auraudio/music/database/entity/a;->g:Lcom/auraudio/music/database/entity/a;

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
    check-cast p1, Lcom/auraudio/music/database/entity/BaseModel;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/database/entity/BaseModelCursor;->S0(Lcom/auraudio/music/database/entity/BaseModel;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public P0(Lcom/auraudio/music/database/entity/BaseModel;)J
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/database/entity/BaseModelCursor;->l:Lcom/auraudio/music/database/entity/a$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/database/entity/a$a;->b(Lcom/auraudio/music/database/entity/BaseModel;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public S0(Lcom/auraudio/music/database/entity/BaseModel;)J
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
    if-eqz v8, :cond_0

    .line 8
    .line 9
    sget v2, Lcom/auraudio/music/database/entity/BaseModelCursor;->n:I

    .line 10
    .line 11
    move v7, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    const/4 v7, 0x0

    .line 15
    :goto_0
    iget-wide v2, v0, Lio/objectbox/Cursor;->b:J

    .line 16
    .line 17
    sget v15, Lcom/auraudio/music/database/entity/BaseModelCursor;->o:I

    .line 18
    .line 19
    iget-wide v13, v1, Lcom/auraudio/music/database/entity/BaseModel;->created_at:J

    .line 20
    .line 21
    sget v18, Lcom/auraudio/music/database/entity/BaseModelCursor;->p:I

    .line 22
    .line 23
    iget-wide v11, v1, Lcom/auraudio/music/database/entity/BaseModel;->updated_at:J

    .line 24
    .line 25
    sget v21, Lcom/auraudio/music/database/entity/BaseModelCursor;->q:I

    .line 26
    .line 27
    iget-wide v9, v1, Lcom/auraudio/music/database/entity/BaseModel;->deleted_at:J

    .line 28
    .line 29
    sget v24, Lcom/auraudio/music/database/entity/BaseModelCursor;->m:I

    .line 30
    .line 31
    iget-boolean v6, v1, Lcom/auraudio/music/database/entity/BaseModel;->enable:Z

    .line 32
    .line 33
    const/16 v32, 0x0

    .line 34
    .line 35
    const-wide/16 v33, 0x0

    .line 36
    .line 37
    const-wide/16 v4, 0x0

    .line 38
    .line 39
    const/16 v16, 0x1

    .line 40
    .line 41
    move/from16 v25, v6

    .line 42
    .line 43
    move/from16 v6, v16

    .line 44
    .line 45
    const/16 v16, 0x0

    .line 46
    .line 47
    move-wide/from16 v22, v9

    .line 48
    .line 49
    move/from16 v9, v16

    .line 50
    .line 51
    const/4 v10, 0x0

    .line 52
    move-wide/from16 v19, v11

    .line 53
    .line 54
    move/from16 v11, v16

    .line 55
    .line 56
    const/4 v12, 0x0

    .line 57
    move-wide/from16 v35, v13

    .line 58
    .line 59
    move/from16 v13, v16

    .line 60
    .line 61
    const/4 v14, 0x0

    .line 62
    const/16 v26, 0x0

    .line 63
    .line 64
    const/16 v27, 0x0

    .line 65
    .line 66
    const/16 v28, 0x0

    .line 67
    .line 68
    const/16 v29, 0x0

    .line 69
    .line 70
    const/16 v30, 0x0

    .line 71
    .line 72
    const/16 v31, 0x0

    .line 73
    .line 74
    move-wide/from16 v16, v35

    .line 75
    .line 76
    invoke-static/range {v2 .. v34}, Lio/objectbox/Cursor;->collect313311(JJIILjava/lang/String;ILjava/lang/String;ILjava/lang/String;I[BIJIJIJIIIIIIIFID)J

    .line 77
    .line 78
    .line 79
    iget-wide v2, v0, Lio/objectbox/Cursor;->b:J

    .line 80
    .line 81
    move-wide/from16 v37, v2

    .line 82
    .line 83
    iget-wide v2, v1, Lcom/auraudio/music/database/entity/BaseModel;->id:J

    .line 84
    .line 85
    move-wide/from16 v39, v2

    .line 86
    .line 87
    sget v42, Lcom/auraudio/music/database/entity/BaseModelCursor;->r:I

    .line 88
    .line 89
    iget-wide v2, v1, Lcom/auraudio/music/database/entity/BaseModel;->create_by:J

    .line 90
    .line 91
    move-wide/from16 v43, v2

    .line 92
    .line 93
    const/16 v51, 0x0

    .line 94
    .line 95
    const-wide/16 v52, 0x0

    .line 96
    .line 97
    const/16 v41, 0x2

    .line 98
    .line 99
    const/16 v45, 0x0

    .line 100
    .line 101
    const-wide/16 v46, 0x0

    .line 102
    .line 103
    const/16 v48, 0x0

    .line 104
    .line 105
    const-wide/16 v49, 0x0

    .line 106
    .line 107
    invoke-static/range {v37 .. v53}, Lio/objectbox/Cursor;->collect004000(JJIIJIJIJIJ)J

    .line 108
    .line 109
    .line 110
    move-result-wide v2

    .line 111
    iput-wide v2, v1, Lcom/auraudio/music/database/entity/BaseModel;->id:J

    .line 112
    .line 113
    return-wide v2
.end method

.method public bridge synthetic u(Ljava/lang/Object;)J
    .locals 2

    .line 1
    check-cast p1, Lcom/auraudio/music/database/entity/BaseModel;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/database/entity/BaseModelCursor;->P0(Lcom/auraudio/music/database/entity/BaseModel;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method
