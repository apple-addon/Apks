.class public Lׅ/vd;
.super Lׅ/cd;
.source "_"


# instance fields
.field public final a:Lׅ/j;

.field public final b:I

.field public final synthetic с:Lׅ/wd;


# direct methods
.method public constructor <init>(Lׅ/wd;Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;Lׅ/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/vd;->с:Lׅ/wd;

    .line 2
    .line 3
    const p1, 0x7f010148

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p2, p3, p4, p1}, Lׅ/cd;-><init>(Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/cd;->С()V

    .line 10
    .line 11
    .line 12
    iput-object p5, p0, Lׅ/vd;->a:Lׅ/j;

    .line 13
    .line 14
    const/16 p1, 0x9

    .line 15
    .line 16
    iput p1, p0, Lׅ/vd;->b:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final d()J
    .locals 2

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    return-wide v0
.end method

.method public final e(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return-object p1
.end method

.method public h()[Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lׅ/wd;->F0:[Ljava/lang/String;

    .line 2
    .line 3
    sget-object v0, Lׅ/wd;->F0:[Ljava/lang/String;

    .line 4
    .line 5
    return-object v0
.end method

.method public o(I)I
    .locals 0

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const p1, 0x7f0400ac

    .line 4
    .line 5
    .line 6
    return p1

    .line 7
    :cond_0
    invoke-super {p0, p1}, Lׅ/cd;->o(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public final О(Lׅ/s51;Landroid/view/View;II)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move/from16 v6, p4

    .line 6
    .line 7
    const/4 v2, -0x4

    .line 8
    if-ne v6, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lׅ/cd;->c(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v2, v0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 15
    .line 16
    if-ltz v6, :cond_3

    .line 17
    .line 18
    if-eqz v2, :cond_3

    .line 19
    .line 20
    invoke-interface {v2, v6}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_3

    .line 25
    .line 26
    instance-of v3, v1, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 27
    .line 28
    const/4 v4, 0x1

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    move-object v3, v1

    .line 32
    check-cast v3, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 33
    .line 34
    iput-boolean v4, v3, Lcom/maxmpz/widget/player/list/AAItemView;->W:Z

    .line 35
    .line 36
    :cond_1
    const/4 v3, 0x0

    .line 37
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 38
    .line 39
    .line 40
    move-result-wide v7

    .line 41
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    instance-of v2, v1, Lׅ/i61;

    .line 46
    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    check-cast v1, Lׅ/i61;

    .line 50
    .line 51
    move-wide v2, v7

    .line 52
    iget v7, v0, Lׅ/cd;->C:I

    .line 53
    .line 54
    const/4 v8, 0x0

    .line 55
    const/4 v5, 0x0

    .line 56
    invoke-interface/range {v1 .. v8}, Lׅ/i61;->r(JLjava/lang/String;Ljava/lang/String;IIZ)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    move-wide v2, v7

    .line 61
    instance-of v5, v1, Lׅ/b61;

    .line 62
    .line 63
    if-eqz v5, :cond_3

    .line 64
    .line 65
    check-cast v1, Lׅ/b61;

    .line 66
    .line 67
    const/16 v21, 0x0

    .line 68
    .line 69
    const/16 v22, 0x0

    .line 70
    .line 71
    move-object v9, v4

    .line 72
    move-wide v4, v2

    .line 73
    iget-object v2, v0, Lׅ/vd;->a:Lׅ/j;

    .line 74
    .line 75
    iget v3, v0, Lׅ/vd;->b:I

    .line 76
    .line 77
    const/4 v10, 0x0

    .line 78
    const/4 v11, 0x0

    .line 79
    const/4 v12, 0x0

    .line 80
    const/4 v13, 0x0

    .line 81
    const/4 v14, 0x0

    .line 82
    const/4 v15, 0x0

    .line 83
    const/16 v16, 0x0

    .line 84
    .line 85
    const/16 v17, 0x0

    .line 86
    .line 87
    const/16 v18, 0x0

    .line 88
    .line 89
    const/16 v19, 0x0

    .line 90
    .line 91
    const/16 v20, 0x0

    .line 92
    .line 93
    move-wide v6, v4

    .line 94
    move/from16 v8, p4

    .line 95
    .line 96
    invoke-interface/range {v1 .. v22}, Lׅ/b61;->m(Lׅ/j;IJJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZIILjava/lang/String;IIIIZ)V

    .line 97
    .line 98
    .line 99
    :cond_3
    return-void
.end method

.method public с()Lׅ/kl0;
    .locals 8

    .line 1
    new-instance v0, Lׅ/kl0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/vd;->h()[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    sget-object v1, Lׅ/wd;->F0:[Ljava/lang/String;

    .line 7
    .line 8
    iget-object v7, p0, Lׅ/cd;->о:Lׅ/bf1;

    .line 9
    .line 10
    invoke-virtual {v7}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/4 v6, -0x1

    .line 19
    const/4 v4, -0x1

    .line 20
    const/4 v3, 0x1

    .line 21
    const/4 v5, 0x0

    .line 22
    invoke-direct/range {v0 .. v6}, Lׅ/kl0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v7}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lׅ/vd;->с:Lׅ/wd;

    .line 30
    .line 31
    iget v2, v2, Lׅ/wd;->D0:I

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    sget-object v1, Lׅ/gh1;->Р:[Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {v2}, Lׅ/ta0;->А(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iput-object v1, v0, Lׅ/kl0;->у:Ljava/lang/String;

    .line 43
    .line 44
    return-object v0
.end method

.method public final х(I)J
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getLong(I)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0

    .line 17
    :cond_0
    const-wide/16 v0, -0x1

    .line 18
    .line 19
    return-wide v0
.end method
