.class public final Lcom/apple/android/music/player/e1;
.super Lcom/apple/android/music/common/r;
.source "MusicApp"

# interfaces
.implements Lia/a$c;


# static fields
.field public static final synthetic i0:I


# instance fields
.field public T:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

.field public U:Landroidx/recyclerview/widget/RecyclerView;

.field public V:Lcom/apple/android/music/player/Y0;

.field public W:Landroidx/recyclerview/widget/p;

.field public X:Z

.field public Y:Lcom/apple/android/music/player/fragment/Q;

.field public Z:Ljava/lang/Runnable;

.field public a0:I

.field public b0:J

.field public c0:Z

.field public d0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

.field public e0:Z

.field public f0:Z

.field public g0:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

.field public h0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/player/Y0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 3
    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Lcom/apple/android/music/player/e1;->c0:Z

    .line 7
    .line 8
    iput-boolean p1, p0, Lcom/apple/android/music/player/e1;->h0:Z

    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/player/e1;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    iput-object p2, p0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 13
    .line 14
    return-void
.end method

.method public static I0(Landroid/view/View;Lcom/apple/android/music/player/Y0;)V
    .locals 5

    .line 1
    iget v0, p1, Lcom/apple/android/music/player/Y0;->H:I

    .line 2
    .line 3
    iget-boolean v1, p1, Lcom/apple/android/music/player/Y0;->M:Z

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    iget-boolean p1, p1, Lcom/apple/android/music/player/Y0;->y:Z

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move p1, v2

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    move p1, v3

    .line 17
    :goto_1
    if-ne v0, v3, :cond_2

    .line 18
    .line 19
    if-nez p1, :cond_2

    .line 20
    .line 21
    const v1, 0x7f08061b

    .line 22
    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_2
    const v1, 0x7f080619

    .line 26
    .line 27
    .line 28
    :goto_2
    instance-of v4, p0, Landroid/widget/ImageView;

    .line 29
    .line 30
    if-eqz v4, :cond_3

    .line 31
    .line 32
    move-object v4, p0

    .line 33
    check-cast v4, Landroid/widget/ImageView;

    .line 34
    .line 35
    invoke-virtual {v4, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 36
    .line 37
    .line 38
    :cond_3
    xor-int/lit8 v1, p1, 0x1

    .line 39
    .line 40
    invoke-virtual {p0, v1}, Landroid/view/View;->setActivated(Z)V

    .line 41
    .line 42
    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    move v2, v3

    .line 46
    :cond_4
    invoke-virtual {p0, v2}, Landroid/view/View;->setSelected(Z)V

    .line 47
    .line 48
    .line 49
    xor-int/lit8 v1, p1, 0x1

    .line 50
    .line 51
    invoke-virtual {p0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 52
    .line 53
    .line 54
    if-eqz p1, :cond_5

    .line 55
    .line 56
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    const v0, 0x7f140466

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    goto :goto_3

    .line 68
    :cond_5
    if-nez v0, :cond_6

    .line 69
    .line 70
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const v0, 0x7f1407a0

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    goto :goto_3

    .line 82
    :cond_6
    if-ne v0, v3, :cond_7

    .line 83
    .line 84
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    const v0, 0x7f140888

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    goto :goto_3

    .line 96
    :cond_7
    const/4 p1, 0x2

    .line 97
    if-ne v0, p1, :cond_8

    .line 98
    .line 99
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const v0, 0x7f140884

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    goto :goto_3

    .line 111
    :cond_8
    const-string p1, ""

    .line 112
    .line 113
    :goto_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    const v2, 0x7f140883

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v1, " "

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-virtual {p0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 145
    .line 146
    .line 147
    return-void
.end method

.method public static J0(Landroid/view/View;Lcom/apple/android/music/player/Y0;)V
    .locals 3

    .line 1
    iget-boolean v0, p1, Lcom/apple/android/music/player/Y0;->x:Z

    .line 2
    .line 3
    iget-boolean v1, p1, Lcom/apple/android/music/player/Y0;->M:Z

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    iget-boolean p1, p1, Lcom/apple/android/music/player/Y0;->l:Z

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 15
    :goto_1
    xor-int/lit8 v1, p1, 0x1

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Landroid/view/View;->setActivated(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Landroid/view/View;->setSelected(Z)V

    .line 21
    .line 22
    .line 23
    xor-int/lit8 v1, p1, 0x1

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 26
    .line 27
    .line 28
    instance-of v1, p0, Landroid/widget/ImageView;

    .line 29
    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    move-object v1, p0

    .line 33
    check-cast v1, Landroid/widget/ImageView;

    .line 34
    .line 35
    const v2, 0x7f08061e

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 39
    .line 40
    .line 41
    :cond_2
    if-eqz p1, :cond_3

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const v0, 0x7f140466

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    goto :goto_2

    .line 55
    :cond_3
    if-eqz v0, :cond_4

    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const v0, 0x7f1407a8

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    goto :goto_2

    .line 69
    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const v0, 0x7f1407a0

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    :goto_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    const v2, 0x7f140a0e

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v1, " "

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 112
    .line 113
    .line 114
    return-void
.end method

.method public static K0(Landroid/content/Context;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 14
    .line 15
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->s1(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-static {p0}, Lcom/apple/android/music/player/e1;->x0(Landroid/content/Context;)Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->q1()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 32
    .line 33
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->s1(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;Landroid/os/Bundle;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public static L0(Landroid/content/Context;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/android/music/utils/G;->m:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0, v0}, Lcom/apple/android/music/player/e1;->K0(Landroid/content/Context;Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static M0(Landroid/content/Context;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/android/music/utils/G;->n:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 10
    .line 11
    .line 12
    instance-of v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    check-cast p0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/PlayerActivity;->Z0()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->QUEUE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 25
    .line 26
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->s1(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;Landroid/os/Bundle;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-static {p0}, Lcom/apple/android/music/player/e1;->x0(Landroid/content/Context;)Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->q1()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    if-eqz p0, :cond_1

    .line 41
    .line 42
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->QUEUE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 43
    .line 44
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->s1(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;Landroid/os/Bundle;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void
.end method

.method public static N0(ILcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/music/player/Y0;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    if-eqz p2, :cond_1

    .line 11
    .line 12
    iget-boolean v2, p2, Lcom/apple/android/music/player/Y0;->a:Z

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move v2, v0

    .line 16
    :goto_1
    if-eqz p2, :cond_2

    .line 17
    .line 18
    iget p2, p2, Lcom/apple/android/music/player/Y0;->c:I

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_2
    move p2, v0

    .line 22
    :goto_2
    const/4 v3, 0x1

    .line 23
    if-eqz p1, :cond_3

    .line 24
    .line 25
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getNameRaw()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 29
    .line 30
    .line 31
    instance-of v4, p1, Lcom/apple/android/music/model/RadioStation;

    .line 32
    .line 33
    if-eqz v4, :cond_3

    .line 34
    .line 35
    check-cast p1, Lcom/apple/android/music/model/RadioStation;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioStation;->getStreamType()Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    sget-object v5, Lcom/apple/android/music/model/RadioStation$StreamType;->Other:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 42
    .line 43
    if-ne v4, v5, :cond_3

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioStation;->isLiveRadio()Z

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioStation;->getStreamType()Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move p1, v3

    .line 56
    goto :goto_3

    .line 57
    :cond_3
    move p1, v0

    .line 58
    :goto_3
    const/4 v4, 0x3

    .line 59
    if-eq p0, v4, :cond_7

    .line 60
    .line 61
    const/4 v4, 0x4

    .line 62
    if-eq p0, v4, :cond_7

    .line 63
    .line 64
    const/4 v4, 0x6

    .line 65
    const/16 v5, 0x12c

    .line 66
    .line 67
    if-ne p0, v4, :cond_4

    .line 68
    .line 69
    if-gt p2, v5, :cond_7

    .line 70
    .line 71
    :cond_4
    const/4 v4, 0x5

    .line 72
    if-ne p0, v4, :cond_5

    .line 73
    .line 74
    if-gt p2, v5, :cond_7

    .line 75
    .line 76
    :cond_5
    const/16 p0, 0x9

    .line 77
    .line 78
    if-ne v1, p0, :cond_6

    .line 79
    .line 80
    if-nez v2, :cond_6

    .line 81
    .line 82
    if-le p2, v5, :cond_6

    .line 83
    .line 84
    if-nez p1, :cond_6

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_6
    return v0

    .line 88
    :cond_7
    :goto_4
    return v3
.end method

.method public static w0(Landroid/widget/ImageView;ZI)V
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const/4 v0, 0x1

    .line 5
    if-ne p2, v0, :cond_2

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    const p1, 0x7f080612

    .line 10
    .line 11
    .line 12
    const p2, 0x7f140ad3

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const p1, 0x7f080608

    .line 17
    .line 18
    .line 19
    const p2, 0x7f1407b7

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_2
    const p1, 0x7f08060a

    .line 24
    .line 25
    .line 26
    const p2, 0x7f1407d1

    .line 27
    .line 28
    .line 29
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, p1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public static x0(Landroid/content/Context;)Lcom/apple/android/music/common/fragment/MusicContentFragment;
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/common/MainActivity;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/common/MainActivity;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const v0, 0x7f0a0826

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->D(I)Landroidx/fragment/app/o;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    iget-object p0, p0, Landroidx/fragment/app/G;->y:Landroidx/fragment/app/o;

    .line 25
    .line 26
    instance-of v0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    check-cast p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_0
    const/4 p0, 0x0

    .line 34
    return-object p0
.end method

.method public static y0(Lcom/apple/android/music/model/PlaybackItem;)Ljava/lang/String;
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    move-object v0, p0

    .line 13
    check-cast v0, Lcom/apple/android/music/model/Song;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/model/Song;->isShowComposer()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    filled-new-array {v1, p0}, [Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const v1, 0x7f1402fe

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1, p0}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    const/16 v1, 0x9

    .line 56
    .line 57
    if-ne v0, v1, :cond_2

    .line 58
    .line 59
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getNowPlayingSubtitle()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 66
    .line 67
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getNowPlayingSubtitle()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    const v1, 0x7f140855

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v1, p0}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0

    .line 91
    :cond_2
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->getNowPlayingSubtitle()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0
.end method


# virtual methods
.method public final A0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    instance-of p0, p1, Landroidx/fragment/app/t;

    .line 21
    .line 22
    if-eqz p0, :cond_2

    .line 23
    .line 24
    if-eqz p2, :cond_2

    .line 25
    .line 26
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    const-string v0, "contextualAction"

    .line 31
    .line 32
    const/4 v1, 0x2

    .line 33
    const/4 v2, 0x1

    .line 34
    if-ne p0, v1, :cond_1

    .line 35
    .line 36
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    invoke-static {p2}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-static {p1, p0, v0}, Lcom/apple/android/music/metrics/b;->S(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    check-cast p2, Lcom/apple/android/music/model/BaseContentItem;

    .line 50
    .line 51
    invoke-static {v2}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->a(I)Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p2, p0, v2, v2}, LF9/o;->v(Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/medialibrary/library/MediaLibrary$f;IZ)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_1
    invoke-static {p2}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p1, p0, v0}, Lcom/apple/android/music/metrics/b;->A(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    check-cast p2, Lcom/apple/android/music/model/BaseContentItem;

    .line 73
    .line 74
    invoke-static {v1}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->a(I)Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-static {p2, p0, v1, v2}, LF9/o;->v(Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/medialibrary/library/MediaLibrary$f;IZ)V

    .line 79
    .line 80
    .line 81
    :cond_2
    return-void

    .line 82
    :cond_3
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->I()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public final B0(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    instance-of v1, v0, Landroidx/fragment/app/t;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v3, v0

    .line 8
    check-cast v3, Landroidx/fragment/app/t;

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    const/4 v6, -0x1

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v8, 0x0

    .line 15
    move-object/from16 v2, p0

    .line 16
    .line 17
    move-object/from16 v4, p2

    .line 18
    .line 19
    move-object/from16 v5, p3

    .line 20
    .line 21
    invoke-virtual/range {v2 .. v8}, Lcom/apple/android/music/common/r;->U(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZLcom/apple/android/music/common/actionsheet/J;)V

    .line 22
    .line 23
    .line 24
    instance-of v0, v0, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual/range {p0 .. p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 33
    .line 34
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 35
    .line 36
    const-string v12, "button"

    .line 37
    .line 38
    const/4 v13, 0x0

    .line 39
    const/4 v11, 0x0

    .line 40
    const/4 v14, 0x0

    .line 41
    const/4 v15, 0x0

    .line 42
    move-object/from16 v9, p0

    .line 43
    .line 44
    move-object/from16 v10, p2

    .line 45
    .line 46
    invoke-virtual/range {v9 .. v15}, Lcom/apple/android/music/common/r;->N(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    const-string v4, "showContextMenu"

    .line 51
    .line 52
    invoke-static {v0, v1, v2, v4, v3}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    return-void
.end method

.method public final C0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 10

    .line 1
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-boolean v1, p0, Lcom/apple/android/music/player/e1;->c0:Z

    .line 9
    .line 10
    iget v1, p0, Lcom/apple/android/music/player/e1;->a0:I

    .line 11
    .line 12
    iget-object v2, p0, Lcom/apple/android/music/common/r;->j:Lcom/apple/android/music/model/BaseContentItem;

    .line 13
    .line 14
    iget-object v3, p0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 15
    .line 16
    invoke-static {v1, v2, v3}, Lcom/apple/android/music/player/e1;->N0(ILcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/music/player/Y0;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    iget-wide v1, p0, Lcom/apple/android/music/player/e1;->b0:J

    .line 23
    .line 24
    const-wide/16 v3, 0x7530

    .line 25
    .line 26
    add-long/2addr v1, v3

    .line 27
    iget-object v3, p0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 28
    .line 29
    iget v3, v3, Lcom/apple/android/music/player/Y0;->c:I

    .line 30
    .line 31
    int-to-long v3, v3

    .line 32
    const-wide/16 v5, 0x3e8

    .line 33
    .line 34
    mul-long/2addr v3, v5

    .line 35
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(JJ)J

    .line 36
    .line 37
    .line 38
    move-result-wide v1

    .line 39
    invoke-virtual {v0, v1, v2}, LJ4/B;->seekTo(J)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-virtual {v0}, LJ4/B;->y()V

    .line 44
    .line 45
    .line 46
    :goto_0
    if-eqz p1, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 53
    .line 54
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SKIP:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 55
    .line 56
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    const/4 v8, 0x0

    .line 65
    const/4 v9, 0x0

    .line 66
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    return-void
.end method

.method public final D0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 16

    .line 1
    invoke-interface/range {p0 .. p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    move-object/from16 v2, p0

    .line 9
    .line 10
    iput-boolean v1, v2, Lcom/apple/android/music/player/e1;->c0:Z

    .line 11
    .line 12
    invoke-virtual {v0}, LJ4/B;->getPlayWhenReady()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, LJ4/B;->pause()V

    .line 19
    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 28
    .line 29
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PAUSE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 30
    .line 31
    invoke-interface/range {p1 .. p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    invoke-interface/range {p1 .. p1}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v8, 0x0

    .line 41
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    invoke-virtual {v0}, LJ4/B;->play()V

    .line 46
    .line 47
    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    invoke-virtual {v2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 51
    .line 52
    .line 53
    move-result-object v9

    .line 54
    sget-object v10, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 55
    .line 56
    sget-object v11, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 57
    .line 58
    invoke-interface/range {p1 .. p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v12

    .line 62
    invoke-interface/range {p1 .. p1}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v13

    .line 66
    const/4 v14, 0x0

    .line 67
    const/4 v15, 0x0

    .line 68
    invoke-static/range {v9 .. v15}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    return-void
.end method

.method public final E0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 10

    .line 1
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, Lcom/apple/android/music/player/e1;->c0:Z

    .line 9
    .line 10
    iget v1, p0, Lcom/apple/android/music/player/e1;->a0:I

    .line 11
    .line 12
    iget-object v2, p0, Lcom/apple/android/music/common/r;->j:Lcom/apple/android/music/model/BaseContentItem;

    .line 13
    .line 14
    iget-object v3, p0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 15
    .line 16
    invoke-static {v1, v2, v3}, Lcom/apple/android/music/player/e1;->N0(ILcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/music/player/Y0;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    iget-wide v1, p0, Lcom/apple/android/music/player/e1;->b0:J

    .line 23
    .line 24
    const-wide/16 v3, 0x7530

    .line 25
    .line 26
    sub-long/2addr v1, v3

    .line 27
    const-wide/16 v3, 0x0

    .line 28
    .line 29
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 30
    .line 31
    .line 32
    move-result-wide v1

    .line 33
    invoke-virtual {v0, v1, v2}, LJ4/B;->seekTo(J)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-virtual {v0}, LJ4/B;->w()V

    .line 38
    .line 39
    .line 40
    :goto_0
    if-eqz p1, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 47
    .line 48
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->BACK:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 49
    .line 50
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    const/4 v8, 0x0

    .line 59
    const/4 v9, 0x0

    .line 60
    invoke-static/range {v3 .. v9}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 61
    .line 62
    .line 63
    :cond_1
    return-void
.end method

.method public final F0(Lz3/w;)V
    .locals 2

    .line 1
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lz3/w;->d:Lz3/y;

    .line 8
    .line 9
    iget-object p1, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const-string v0, "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    invoke-virtual {p0}, LJ4/B;->getCurrentTimeline()Lz3/M;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1, v0}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    const/4 v0, -0x1

    .line 32
    if-eq p1, v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {p0, p1}, LJ4/B;->seekToDefaultPosition(I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public final G0(Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Landroid/content/Context;Landroid/view/View;)V
    .locals 10

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_2

    .line 4
    .line 5
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-wide/16 v1, 0x0

    .line 10
    .line 11
    const/4 v3, 0x4

    .line 12
    const/4 v4, 0x1

    .line 13
    if-ne v0, v4, :cond_1

    .line 14
    .line 15
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 22
    .line 23
    .line 24
    move-result-wide v5

    .line 25
    cmp-long v0, v5, v1

    .line 26
    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    if-nez p3, :cond_2

    .line 30
    .line 31
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eq v0, v3, :cond_2

    .line 36
    .line 37
    goto/16 :goto_2

    .line 38
    .line 39
    :cond_1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    const/4 v5, 0x2

    .line 44
    if-ne v0, v5, :cond_2

    .line 45
    .line 46
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-nez v0, :cond_2

    .line 57
    .line 58
    if-nez p3, :cond_2

    .line 59
    .line 60
    goto/16 :goto_2

    .line 61
    .line 62
    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    .line 63
    .line 64
    const/4 v5, 0x3

    .line 65
    invoke-direct {v0, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 66
    .line 67
    .line 68
    const-string v5, "0"

    .line 69
    .line 70
    const/16 v6, 0x1b

    .line 71
    .line 72
    const/16 v7, 0x1e

    .line 73
    .line 74
    if-eqz p3, :cond_3

    .line 75
    .line 76
    invoke-virtual {v5, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    if-nez v8, :cond_3

    .line 81
    .line 82
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 83
    .line 84
    .line 85
    move-result v8

    .line 86
    if-eq v8, v7, :cond_3

    .line 87
    .line 88
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    if-eq v8, v6, :cond_3

    .line 93
    .line 94
    new-instance v8, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 95
    .line 96
    invoke-direct {v8}, Lcom/apple/android/music/model/ArtistCollectionItem;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v8, p3}, Lcom/apple/android/music/model/BaseContentItem;->setArtistId(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v8, p3}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p3

    .line 109
    invoke-virtual {v8, p3}, Lcom/apple/android/music/model/ArtistCollectionItem;->setTitle(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    :cond_3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p3

    .line 119
    if-eqz p3, :cond_4

    .line 120
    .line 121
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p3

    .line 125
    invoke-virtual {v5, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result p3

    .line 129
    if-nez p3, :cond_4

    .line 130
    .line 131
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 132
    .line 133
    .line 134
    move-result p3

    .line 135
    if-eq p3, v7, :cond_4

    .line 136
    .line 137
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 138
    .line 139
    .line 140
    move-result p3

    .line 141
    if-eq p3, v6, :cond_4

    .line 142
    .line 143
    new-instance p3, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 144
    .line 145
    invoke-direct {p3}, Lcom/apple/android/music/model/AlbumCollectionItem;-><init>()V

    .line 146
    .line 147
    .line 148
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    invoke-virtual {p3, v5}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    invoke-virtual {p3, v5}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 160
    .line 161
    .line 162
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getCollectionName()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v5

    .line 166
    invoke-virtual {p3, v5}, Lcom/apple/android/music/model/AlbumCollectionItem;->setTitle(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    :cond_4
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 173
    .line 174
    .line 175
    move-result p3

    .line 176
    const/4 v5, 0x0

    .line 177
    if-ne p3, v3, :cond_6

    .line 178
    .line 179
    new-instance p3, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 180
    .line 181
    invoke-direct {p3}, Lcom/apple/android/music/model/PlaylistCollectionItem;-><init>()V

    .line 182
    .line 183
    .line 184
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v8

    .line 188
    invoke-virtual {p3, v8}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 192
    .line 193
    .line 194
    move-result-wide v8

    .line 195
    cmp-long v1, v8, v1

    .line 196
    .line 197
    if-eqz v1, :cond_5

    .line 198
    .line 199
    move v1, v4

    .line 200
    goto :goto_0

    .line 201
    :cond_5
    move v1, v5

    .line 202
    :goto_0
    invoke-virtual {p3, v1}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 203
    .line 204
    .line 205
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 206
    .line 207
    .line 208
    move-result-wide v1

    .line 209
    invoke-virtual {p3, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 210
    .line 211
    .line 212
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-virtual {p3, v1}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkToken()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object p2

    .line 223
    invoke-virtual {p3, p2}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    :cond_6
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 230
    .line 231
    .line 232
    move-result p2

    .line 233
    if-ne p2, v7, :cond_7

    .line 234
    .line 235
    move-object p2, p1

    .line 236
    check-cast p2, Lcom/apple/android/music/model/Movie;

    .line 237
    .line 238
    new-instance p3, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 239
    .line 240
    invoke-direct {p3}, Lcom/apple/android/music/model/ArtistCollectionItem;-><init>()V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p2}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    invoke-virtual {p3, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {p2}, Lcom/apple/android/music/model/BaseContentItem;->getArtistPersistentId()J

    .line 251
    .line 252
    .line 253
    move-result-wide v1

    .line 254
    invoke-virtual {p3, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {p2}, Lcom/apple/android/music/model/BasePlaybackItem;->getArtistName()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object p2

    .line 261
    invoke-virtual {p3, p2}, Lcom/apple/android/music/model/ArtistCollectionItem;->setTitle(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    :cond_7
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 268
    .line 269
    .line 270
    move-result p2

    .line 271
    if-ne p2, v6, :cond_8

    .line 272
    .line 273
    new-instance p2, Lcom/apple/android/music/model/Show;

    .line 274
    .line 275
    invoke-direct {p2}, Lcom/apple/android/music/model/Show;-><init>()V

    .line 276
    .line 277
    .line 278
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionId()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object p3

    .line 282
    invoke-virtual {p2, p3}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object p3

    .line 289
    invoke-virtual {p2, p3}, Lcom/apple/android/music/model/BasePlaybackItem;->setTitle(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 293
    .line 294
    .line 295
    move-result p3

    .line 296
    invoke-virtual {p2, p3}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 297
    .line 298
    .line 299
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionPersistentId()J

    .line 300
    .line 301
    .line 302
    move-result-wide v1

    .line 303
    invoke-virtual {p2, v1, v2}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    :cond_8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 310
    .line 311
    .line 312
    move-result p1

    .line 313
    if-le p1, v4, :cond_9

    .line 314
    .line 315
    instance-of p0, p4, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 316
    .line 317
    if-eqz p0, :cond_b

    .line 318
    .line 319
    check-cast p4, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 320
    .line 321
    new-instance p0, LV9/a;

    .line 322
    .line 323
    invoke-direct {p0}, LZ6/c;-><init>()V

    .line 324
    .line 325
    .line 326
    iput-object v0, p0, LV9/a;->a:Ljava/util/ArrayList;

    .line 327
    .line 328
    new-instance p1, Lcom/apple/android/music/player/C0;

    .line 329
    .line 330
    invoke-direct {p1}, Lcom/apple/android/music/player/C0;-><init>()V

    .line 331
    .line 332
    .line 333
    new-instance p2, Landroid/os/Bundle;

    .line 334
    .line 335
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 336
    .line 337
    .line 338
    const-string p3, "dataSource"

    .line 339
    .line 340
    invoke-virtual {p2, p3, p0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {p1, p2}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {p4}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 347
    .line 348
    .line 349
    move-result-object p0

    .line 350
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 351
    .line 352
    .line 353
    new-instance p2, Landroidx/fragment/app/a;

    .line 354
    .line 355
    invoke-direct {p2, p0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 356
    .line 357
    .line 358
    const-string p0, "playeractionsheet"

    .line 359
    .line 360
    invoke-virtual {p2, v5, p1, p0, v4}, Landroidx/fragment/app/a;->d(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {p2, v4}, Landroidx/fragment/app/a;->h(Z)I

    .line 364
    .line 365
    .line 366
    return-void

    .line 367
    :cond_9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 368
    .line 369
    .line 370
    move-result p1

    .line 371
    if-ne p1, v4, :cond_b

    .line 372
    .line 373
    iget-object p1, p0, Lcom/apple/android/music/player/e1;->Z:Ljava/lang/Runnable;

    .line 374
    .line 375
    if-eqz p1, :cond_a

    .line 376
    .line 377
    new-instance p2, Lcom/apple/android/music/player/e1$a;

    .line 378
    .line 379
    invoke-direct {p2, p0, p1, v0, p5}, Lcom/apple/android/music/player/e1$a;-><init>(Lcom/apple/android/music/player/e1;Ljava/lang/Runnable;Ljava/util/ArrayList;Landroid/view/View;)V

    .line 380
    .line 381
    .line 382
    goto :goto_1

    .line 383
    :cond_a
    new-instance p2, Lcom/apple/android/music/player/e1$b;

    .line 384
    .line 385
    invoke-direct {p2, p0, v0, p5}, Lcom/apple/android/music/player/e1$b;-><init>(Lcom/apple/android/music/player/e1;Ljava/util/ArrayList;Landroid/view/View;)V

    .line 386
    .line 387
    .line 388
    :goto_1
    iput-object p2, p0, Lcom/apple/android/music/player/e1;->Z:Ljava/lang/Runnable;

    .line 389
    .line 390
    iget-object p0, p0, Lcom/apple/android/music/player/e1;->T:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 391
    .line 392
    invoke-virtual {p0, v3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 393
    .line 394
    .line 395
    :cond_b
    :goto_2
    return-void
.end method

.method public final H0(JZ)V
    .locals 1

    .line 1
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, LJ4/B;->seekTo(J)V

    .line 8
    .line 9
    .line 10
    if-eqz p3, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, LJ4/B;->getPlayWhenReady()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/e1;->D0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final c()Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/e1;->d0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h(Landroid/view/View;)V
    .locals 13

    .line 1
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_5

    .line 8
    .line 9
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/player/e1;->W:Landroidx/recyclerview/widget/p;

    .line 10
    .line 11
    instance-of v2, v1, Lcom/apple/android/music/player/b;

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    check-cast v1, Lcom/apple/android/music/player/b;

    .line 16
    .line 17
    iget-object v2, v1, Lcom/apple/android/music/player/b;->C:Lcom/apple/android/music/player/z0;

    .line 18
    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    iget-object v1, v1, Lcom/apple/android/music/player/b;->C:Lcom/apple/android/music/player/z0;

    .line 22
    .line 23
    iget-boolean v1, v1, Lcom/apple/android/music/player/z0;->l:Z

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    goto/16 :goto_5

    .line 28
    .line 29
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    const/4 v2, -0x1

    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v4, 0x0

    .line 36
    const/4 v5, 0x2

    .line 37
    const/4 v6, 0x1

    .line 38
    sparse-switch v1, :sswitch_data_0

    .line 39
    .line 40
    .line 41
    goto/16 :goto_5

    .line 42
    .line 43
    :sswitch_0
    iget-object p0, p0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 44
    .line 45
    iget-boolean v1, p0, Lcom/apple/android/music/player/Y0;->M:Z

    .line 46
    .line 47
    if-nez v1, :cond_3

    .line 48
    .line 49
    iget-boolean v1, p0, Lcom/apple/android/music/player/Y0;->l:Z

    .line 50
    .line 51
    if-nez v1, :cond_2

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    iget-boolean p0, p0, Lcom/apple/android/music/player/Y0;->x:Z

    .line 55
    .line 56
    xor-int/2addr p0, v6

    .line 57
    invoke-virtual {v0, p0}, LJ4/B;->setShuffleModeEnabled(Z)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_3
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    sget-object p1, LW7/d$c;->SHUFFLE_UNAVAILABLE:LW7/d$c;

    .line 66
    .line 67
    sget-object v0, LW7/d;->a:Landroid/content/Context;

    .line 68
    .line 69
    if-eqz p0, :cond_c

    .line 70
    .line 71
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-static {p1}, LW7/d$c;->e(LW7/d$c;)I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-static {p0, v0, p1, v3, v2}, LW7/d;->g(Landroid/view/View;Ljava/lang/String;LW7/d$c;Lcom/google/android/material/snackbar/Snackbar$a;I)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :sswitch_1
    iget-object p0, p0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 92
    .line 93
    iget-boolean v1, p0, Lcom/apple/android/music/player/Y0;->M:Z

    .line 94
    .line 95
    if-nez v1, :cond_8

    .line 96
    .line 97
    iget-boolean v1, p0, Lcom/apple/android/music/player/Y0;->y:Z

    .line 98
    .line 99
    if-nez v1, :cond_4

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_4
    iget p0, p0, Lcom/apple/android/music/player/Y0;->H:I

    .line 103
    .line 104
    if-eqz p0, :cond_6

    .line 105
    .line 106
    if-eq p0, v6, :cond_7

    .line 107
    .line 108
    if-eq p0, v5, :cond_5

    .line 109
    .line 110
    move v4, p0

    .line 111
    goto :goto_1

    .line 112
    :cond_5
    move v4, v6

    .line 113
    goto :goto_1

    .line 114
    :cond_6
    move v4, v5

    .line 115
    :cond_7
    :goto_1
    invoke-virtual {v0, v4}, LJ4/B;->setRepeatMode(I)V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :cond_8
    :goto_2
    invoke-virtual {p1}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    sget-object p1, LW7/d$c;->REPEAT_UNAVAILABLE:LW7/d$c;

    .line 124
    .line 125
    sget-object v0, LW7/d;->a:Landroid/content/Context;

    .line 126
    .line 127
    if-eqz p0, :cond_c

    .line 128
    .line 129
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-static {p1}, LW7/d$c;->e(LW7/d$c;)I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getText(I)Ljava/lang/CharSequence;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-static {p0, v0, p1, v3, v2}, LW7/d;->g(Landroid/view/View;Ljava/lang/String;LW7/d$c;Lcom/google/android/material/snackbar/Snackbar$a;I)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :sswitch_2
    iget-object v0, p0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 150
    .line 151
    iget v0, v0, Lcom/apple/android/music/player/Y0;->L:I

    .line 152
    .line 153
    const/16 v1, 0x147

    .line 154
    .line 155
    if-ne v0, v5, :cond_a

    .line 156
    .line 157
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-static {p1, v4}, Lcom/apple/android/music/player/L0;->P(Landroid/content/Context;Z)V

    .line 162
    .line 163
    .line 164
    iget-object p1, p0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 165
    .line 166
    iput v6, p1, Lcom/apple/android/music/player/Y0;->L:I

    .line 167
    .line 168
    invoke-virtual {p1, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 169
    .line 170
    .line 171
    iget-object p1, p0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 172
    .line 173
    invoke-virtual {p1}, Landroidx/databinding/a;->notifyChange()V

    .line 174
    .line 175
    .line 176
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DEACTIVATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 177
    .line 178
    :cond_9
    :goto_3
    move-object v6, v3

    .line 179
    goto :goto_4

    .line 180
    :cond_a
    if-ne v0, v6, :cond_9

    .line 181
    .line 182
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-static {p1, v6}, Lcom/apple/android/music/player/L0;->P(Landroid/content/Context;Z)V

    .line 187
    .line 188
    .line 189
    iget-object p1, p0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 190
    .line 191
    iput v5, p1, Lcom/apple/android/music/player/Y0;->L:I

    .line 192
    .line 193
    invoke-virtual {p1, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 194
    .line 195
    .line 196
    iget-object p1, p0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 197
    .line 198
    invoke-virtual {p1}, Landroidx/databinding/a;->notifyChange()V

    .line 199
    .line 200
    .line 201
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->ACTIVATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 202
    .line 203
    goto :goto_3

    .line 204
    :goto_4
    if-eqz v6, :cond_c

    .line 205
    .line 206
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    instance-of p1, p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 211
    .line 212
    if-eqz p1, :cond_b

    .line 213
    .line 214
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    check-cast p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 219
    .line 220
    invoke-virtual {p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 221
    .line 222
    .line 223
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 228
    .line 229
    const/4 v9, 0x0

    .line 230
    const/4 v10, 0x0

    .line 231
    const-string v7, "autoPlay"

    .line 232
    .line 233
    const/4 v8, 0x0

    .line 234
    const/4 v11, 0x0

    .line 235
    const/4 v12, 0x0

    .line 236
    invoke-static/range {v4 .. v12}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    :cond_c
    :goto_5
    return-void

    .line 240
    nop

    .line 241
    :sswitch_data_0
    .sparse-switch
        0x7f0a019c -> :sswitch_2
        0x7f0a01ac -> :sswitch_1
        0x7f0a01ad -> :sswitch_0
    .end sparse-switch
.end method

.method public final r()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/player/e1;->f0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final v()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/player/e1;->e0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final z0()V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/e1;->T:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 2
    .line 3
    iget v0, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    const/4 v2, 0x3

    .line 7
    if-ne v0, v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0, v2}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method
