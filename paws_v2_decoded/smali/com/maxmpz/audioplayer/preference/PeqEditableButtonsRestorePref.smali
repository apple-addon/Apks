.class public final Lcom/maxmpz/audioplayer/preference/PeqEditableButtonsRestorePref;
.super Lcom/maxmpz/audioplayer/preference/EditableButtonsRestorePrefBase;
.source "_"


# instance fields
.field public final i:I

.field public final j:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/audioplayer/preference/EditableButtonsRestorePrefBase;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f08088c

    .line 5
    .line 6
    .line 7
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/PeqEditableButtonsRestorePref;->i:I

    .line 8
    .line 9
    const p1, 0x7f08088d

    .line 10
    .line 11
    .line 12
    iput p1, p0, Lcom/maxmpz/audioplayer/preference/PeqEditableButtonsRestorePref;->j:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public getDialogMsgRes()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/PeqEditableButtonsRestorePref;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public getDialogTitleRes()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/preference/PeqEditableButtonsRestorePref;->i:I

    .line 2
    .line 3
    return v0
.end method

.method public bridge synthetic getDp(I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lׅ/hw1;->В(Lׅ/gv;I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic onActivityResume()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStart()V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic onActivityStop()V
    .locals 0

    .line 1
    return-void
.end method

.method public restore(Ljava/util/Map;)V
    .locals 1

    .line 1
    const-string v0, "eq_buttons"

    .line 2
    .line 3
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/ce;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lׅ/ce;->y()V

    .line 12
    .line 13
    .line 14
    :cond_0
    const-string v0, "eq_buttons_2lines_port"

    .line 15
    .line 16
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lׅ/ce;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Lׅ/ce;->y()V

    .line 25
    .line 26
    .line 27
    :cond_1
    const-string v0, "eq_buttons_2lines_land"

    .line 28
    .line 29
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lׅ/ce;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-virtual {v0}, Lׅ/ce;->y()V

    .line 38
    .line 39
    .line 40
    :cond_2
    const-string v0, "eq_buttons_scroll_port"

    .line 41
    .line 42
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lׅ/ce;

    .line 47
    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    invoke-virtual {v0}, Lׅ/ce;->y()V

    .line 51
    .line 52
    .line 53
    :cond_3
    const-string v0, "eq_buttons_scroll_land"

    .line 54
    .line 55
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Lׅ/ce;

    .line 60
    .line 61
    if-eqz p1, :cond_4

    .line 62
    .line 63
    invoke-virtual {p1}, Lׅ/ce;->y()V

    .line 64
    .line 65
    .line 66
    :cond_4
    return-void
.end method
