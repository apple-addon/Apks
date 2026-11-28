.class public final Lׅ/aj1;
.super Lׅ/cd;
.source "_"


# instance fields
.field public final synthetic с:Lcom/maxmpz/widget/player/ReverbPresetPopupListLayout;


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/player/ReverbPresetPopupListLayout;Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/aj1;->с:Lcom/maxmpz/widget/player/ReverbPresetPopupListLayout;

    .line 2
    .line 3
    const p1, 0x7f010131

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
    iget p1, p0, Lׅ/cd;->c:I

    .line 13
    .line 14
    add-int/lit8 p1, p1, 0x1

    .line 15
    .line 16
    iput p1, p0, Lׅ/cd;->c:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final d()J
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/aj1;->с:Lcom/maxmpz/widget/player/ReverbPresetPopupListLayout;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/fq;->H0:Lcom/maxmpz/widget/StateBus;

    .line 4
    .line 5
    const v1, 0x7f0d011c

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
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
    const/4 p1, 0x2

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

.method public final o(I)I
    .locals 0

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const p1, 0x7f040074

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
    .locals 8

    .line 1
    const/4 p1, -0x4

    .line 2
    if-ne p4, p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lׅ/cd;->c(Landroid/view/View;)V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p1, p0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 9
    .line 10
    instance-of p3, p2, Lׅ/i61;

    .line 11
    .line 12
    if-eqz p3, :cond_3

    .line 13
    .line 14
    if-ltz p4, :cond_3

    .line 15
    .line 16
    if-eqz p1, :cond_3

    .line 17
    .line 18
    invoke-interface {p1, p4}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 19
    .line 20
    .line 21
    move-result p3

    .line 22
    if-eqz p3, :cond_3

    .line 23
    .line 24
    move-object v0, p2

    .line 25
    check-cast v0, Lׅ/i61;

    .line 26
    .line 27
    instance-of p3, p2, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    if-eqz p3, :cond_1

    .line 31
    .line 32
    check-cast p2, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 33
    .line 34
    iput-boolean v1, p2, Lcom/maxmpz/widget/player/list/AAItemView;->W:Z

    .line 35
    .line 36
    :cond_1
    const/4 p2, 0x0

    .line 37
    const/4 p3, 0x1

    .line 38
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getLong(I)J

    .line 39
    .line 40
    .line 41
    move-result-wide v1

    .line 42
    const/4 v3, 0x2

    .line 43
    invoke-interface {p1, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    iget-wide v4, p0, Lׅ/cd;->o:J

    .line 48
    .line 49
    cmp-long p1, v1, v4

    .line 50
    .line 51
    if-nez p1, :cond_2

    .line 52
    .line 53
    const/4 v7, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    const/4 v7, 0x0

    .line 56
    :goto_0
    const/4 v4, 0x0

    .line 57
    iget v6, p0, Lׅ/cd;->C:I

    .line 58
    .line 59
    move v5, p4

    .line 60
    invoke-interface/range {v0 .. v7}, Lׅ/i61;->r(JLjava/lang/String;Ljava/lang/String;IIZ)V

    .line 61
    .line 62
    .line 63
    :cond_3
    return-void
.end method

.method public final с()Lׅ/kl0;
    .locals 7

    .line 1
    new-instance v0, Lׅ/kl0;

    .line 2
    .line 3
    sget-object v1, Lcom/maxmpz/widget/player/ReverbPresetPopupListLayout;->I0:[Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/cd;->о:Lׅ/bf1;

    .line 6
    .line 7
    invoke-virtual {v2}, Lׅ/bf1;->getReverbPresets()Lׅ/vh1;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v6, -0x1

    .line 16
    const/4 v4, -0x1

    .line 17
    const/4 v3, 0x1

    .line 18
    const/4 v5, 0x0

    .line 19
    invoke-direct/range {v0 .. v6}, Lׅ/kl0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method
