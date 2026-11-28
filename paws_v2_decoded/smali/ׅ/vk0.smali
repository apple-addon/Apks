.class public final synthetic Lׅ/vk0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/vk0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/vk0;->A:Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/vk0;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/vk0;->A:Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget v0, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->h:I

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/lang/Integer;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    sget-object v0, Lׅ/n20;->H:Lׅ/yf0;

    .line 21
    .line 22
    iget v2, v0, Lׅ/zf0;->А:I

    .line 23
    .line 24
    if-eqz p2, :cond_0

    .line 25
    .line 26
    or-int/2addr p1, v2

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    not-int p1, p1

    .line 29
    and-int/2addr p1, v2

    .line 30
    :goto_0
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 31
    .line 32
    .line 33
    iget-object p1, v1, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->f:Lׅ/bf1;

    .line 34
    .line 35
    invoke-virtual {p1}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const/4 p2, 0x4

    .line 40
    invoke-virtual {v1, p2, p1}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->Н(ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :pswitch_0
    iget-object v0, v1, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->f:Lׅ/bf1;

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    instance-of v3, v2, Lׅ/ug1;

    .line 51
    .line 52
    if-eqz v3, :cond_3

    .line 53
    .line 54
    check-cast v2, Lׅ/ug1;

    .line 55
    .line 56
    iget v3, v2, Lׅ/ug1;->B:I

    .line 57
    .line 58
    sget-object v4, Lׅ/p20;->I0:Lׅ/ci0;

    .line 59
    .line 60
    iget v4, v4, Lׅ/zf0;->А:I

    .line 61
    .line 62
    if-eqz p2, :cond_1

    .line 63
    .line 64
    or-int/2addr v3, v4

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    not-int v3, v3

    .line 67
    and-int/2addr v3, v4

    .line 68
    :goto_1
    if-nez p2, :cond_2

    .line 69
    .line 70
    iget p2, v2, Lׅ/ug1;->В:I

    .line 71
    .line 72
    sget-object v2, Lׅ/p20;->J0:Lׅ/ci0;

    .line 73
    .line 74
    iget v2, v2, Lׅ/zf0;->А:I

    .line 75
    .line 76
    if-ne p2, v2, :cond_2

    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    check-cast p2, Landroid/view/ViewGroup;

    .line 83
    .line 84
    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-lez p1, :cond_2

    .line 89
    .line 90
    add-int/lit8 p1, p1, -0x1

    .line 91
    .line 92
    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    instance-of p2, p1, Lcom/maxmpz/widget/base/FastButton;

    .line 97
    .line 98
    if-eqz p2, :cond_2

    .line 99
    .line 100
    check-cast p1, Lcom/maxmpz/widget/base/FastButton;

    .line 101
    .line 102
    invoke-virtual {v1, p1}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->K(Lcom/maxmpz/widget/base/FastButton;)V

    .line 103
    .line 104
    .line 105
    :cond_2
    invoke-static {v3}, Lׅ/p20;->e(I)V

    .line 106
    .line 107
    .line 108
    const/4 p1, 0x0

    .line 109
    invoke-virtual {v1, p1, v0}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->Н(ILjava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    :cond_3
    return-void

    .line 113
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
