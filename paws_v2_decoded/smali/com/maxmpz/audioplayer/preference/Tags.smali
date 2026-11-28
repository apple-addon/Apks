.class public final Lcom/maxmpz/audioplayer/preference/Tags;
.super Lcom/maxmpz/widget/base/FastLayout;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Lׅ/z20;


# instance fields
.field public t:Lcom/maxmpz/audioplayer/preference/TagListPreference;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1, v1}, Lcom/maxmpz/audioplayer/preference/Tags;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/audioplayer/preference/Tags;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/view/View;ZZ)V
    .locals 6

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    goto :goto_3

    .line 4
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p3

    .line 8
    instance-of v0, p3, Lׅ/qz1;

    .line 9
    .line 10
    if-eqz v0, :cond_7

    .line 11
    .line 12
    check-cast p3, Lׅ/qz1;

    .line 13
    .line 14
    check-cast p1, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-boolean v1, p3, Lׅ/qz1;->В:Z

    .line 21
    .line 22
    const-string v2, ""

    .line 23
    .line 24
    if-nez v1, :cond_5

    .line 25
    .line 26
    const/4 p3, 0x0

    .line 27
    const/4 v1, 0x1

    .line 28
    if-nez p2, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1, v1, p3}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    const/4 p2, 0x0

    .line 35
    :goto_0
    if-ge p2, v0, :cond_7

    .line 36
    .line 37
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    instance-of v5, v4, Lׅ/qz1;

    .line 46
    .line 47
    if-eqz v5, :cond_4

    .line 48
    .line 49
    check-cast v4, Lׅ/qz1;

    .line 50
    .line 51
    iget-boolean v5, v4, Lׅ/qz1;->В:Z

    .line 52
    .line 53
    if-nez v5, :cond_4

    .line 54
    .line 55
    check-cast v3, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 56
    .line 57
    if-ne p1, v3, :cond_3

    .line 58
    .line 59
    iget-object v5, p0, Lcom/maxmpz/audioplayer/preference/Tags;->t:Lcom/maxmpz/audioplayer/preference/TagListPreference;

    .line 60
    .line 61
    if-eqz v5, :cond_4

    .line 62
    .line 63
    iget-object v3, v3, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 64
    .line 65
    invoke-static {v3}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    if-eqz v3, :cond_2

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    move-object v3, v2

    .line 73
    :goto_1
    iget v4, v4, Lׅ/qz1;->B:I

    .line 74
    .line 75
    invoke-interface {v5, v3, v4, v1}, Lׅ/pz1;->onTagChecked(Ljava/lang/String;IZ)V

    .line 76
    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    invoke-virtual {v3, p3, p3}, Lcom/maxmpz/widget/base/FastCheckBox;->W(ZZ)V

    .line 80
    .line 81
    .line 82
    :cond_4
    :goto_2
    add-int/lit8 p2, p2, 0x1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_5
    iget-object v0, p0, Lcom/maxmpz/audioplayer/preference/Tags;->t:Lcom/maxmpz/audioplayer/preference/TagListPreference;

    .line 86
    .line 87
    if-eqz v0, :cond_7

    .line 88
    .line 89
    iget-object p1, p1, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 90
    .line 91
    invoke-static {p1}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    if-eqz p1, :cond_6

    .line 96
    .line 97
    move-object v2, p1

    .line 98
    :cond_6
    iget p1, p3, Lׅ/qz1;->B:I

    .line 99
    .line 100
    invoke-interface {v0, v2, p1, p2}, Lׅ/pz1;->onTagChecked(Ljava/lang/String;IZ)V

    .line 101
    .line 102
    .line 103
    :cond_7
    :goto_3
    return-void
.end method

.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method
