.class public final Lcom/maxmpz/widget/player/ReverbPresetPopupListLayout;
.super Lׅ/fq;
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
    sput-object v0, Lcom/maxmpz/widget/player/ReverbPresetPopupListLayout;->I0:[Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/ReverbPresetPopupListLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 2
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/ReverbPresetPopupListLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/fq;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const p1, 0x7f040095

    .line 4
    iput p1, p0, Lׅ/be;->n0:I

    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lׅ/be;->x0:Z

    const/4 p1, 0x2

    .line 6
    iput p1, p0, Lׅ/fq;->D0:I

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    const/4 p4, 0x0

    .line 7
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/player/ReverbPresetPopupListLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final L1(Landroid/content/Context;Lׅ/u62;Lׅ/ae;)Lׅ/c4;
    .locals 1

    .line 1
    new-instance v0, Lׅ/aj1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lׅ/aj1;-><init>(Lcom/maxmpz/widget/player/ReverbPresetPopupListLayout;Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final T1()Landroid/net/Uri;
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
    check-cast v0, Lׅ/bf1;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lׅ/bf1;->getReverbPresets()Lׅ/vh1;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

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

.method public final V1(Lׅ/ae1;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/vh1;

    .line 2
    .line 3
    return p1
.end method

.method public final onItemClick(Lׅ/s51;)V
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget v0, v0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 6
    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/be;->j0:Lׅ/c4;

    .line 10
    .line 11
    check-cast v0, Lׅ/aj1;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget v1, p1, Lׅ/s51;->В:I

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
    new-instance v5, Lׅ/zi1;

    .line 49
    .line 50
    invoke-direct {v5, v3, v4, v1, v2}, Lׅ/zi1;-><init>(JLjava/lang/String;Ljava/lang/String;)V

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
    iget-wide v1, v11, Lׅ/rv0;->В:J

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
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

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
    invoke-interface/range {v6 .. v11}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_2
    invoke-super {p0, p1}, Lׅ/be;->onItemClick(Lׅ/s51;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method
