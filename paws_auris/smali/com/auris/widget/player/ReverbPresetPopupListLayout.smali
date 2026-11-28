.class public final Lcom/auris/widget/player/ReverbPresetPopupListLayout;
.super Lׅ/mr;
.source "_"


# static fields
.field public static final I0:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "reverb_presets._data"

    .line 2
    .line 3
    const-string v1, "reverb_presets.name"

    .line 4
    .line 5
    const-string v2, "reverb_presets._id"

    .line 6
    .line 7
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/auris/widget/player/ReverbPresetPopupListLayout;->I0:[Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lׅ/mr;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    const p1, 0x7f040095

    .line 6
    .line 7
    .line 8
    iput p1, p0, Lׅ/be;->n0:I

    .line 9
    .line 10
    iput-boolean v0, p0, Lׅ/be;->x0:Z

    .line 11
    .line 12
    const/4 p1, 0x2

    .line 13
    iput p1, p0, Lׅ/mr;->D0:I

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final K1(Landroid/content/Context;Lׅ/e72;Lׅ/ae;)Lׅ/e4;
    .locals 1

    .line 1
    new-instance v0, Lׅ/jk1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lׅ/jk1;-><init>(Lcom/auris/widget/player/ReverbPresetPopupListLayout;Landroid/content/Context;Lׅ/e72;Lcom/auris/widget/list/PowerList;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final S1()Landroid/net/Uri;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/app/Application;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    const-string v1, "RestLibrary"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lׅ/mg1;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lׅ/mg1;->getReverbPresets()Lׅ/gj1;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :cond_1
    new-instance v0, Ljava/lang/AssertionError;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 35
    .line 36
    .line 37
    throw v0
.end method

.method public final U1(Lׅ/lf1;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/gj1;

    .line 2
    .line 3
    return p1
.end method

.method public final onItemClick(Lׅ/x61;)V
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget v0, v0, Lcom/auris/widget/list/PowerList;->A:I

    .line 6
    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/be;->j0:Lׅ/e4;

    .line 10
    .line 11
    check-cast v0, Lׅ/jk1;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget v1, p1, Lׅ/x61;->В:I

    .line 16
    .line 17
    iget-object v2, v0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-interface {v2, v1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 29
    .line 30
    .line 31
    move-result-wide v3

    .line 32
    const/4 v1, 0x2

    .line 33
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    const-string v1, ""

    .line 40
    .line 41
    :cond_0
    const/4 v5, 0x1

    .line 42
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    new-instance v5, Lׅ/ik1;

    .line 49
    .line 50
    invoke-direct {v5, v3, v4, v1, v2}, Lׅ/ik1;-><init>(JLjava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :goto_0
    move-object v11, v5

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    const/4 v5, 0x0

    .line 56
    goto :goto_0

    .line 57
    :goto_1
    if-eqz v11, :cond_2

    .line 58
    .line 59
    iget-wide v1, v11, Lׅ/yw0;->В:J

    .line 60
    .line 61
    iput-wide v1, v0, Lׅ/cd;->o:J

    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const v1, 0x7f0d0036

    .line 68
    .line 69
    .line 70
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    const/4 v9, 0x0

    .line 75
    const/4 v10, 0x0

    .line 76
    const v8, 0x7f0d0100

    .line 77
    .line 78
    .line 79
    move-object v7, p0

    .line 80
    invoke-interface/range {v6 .. v11}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_2
    invoke-super {p0, p1}, Lׅ/be;->onItemClick(Lׅ/x61;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method
