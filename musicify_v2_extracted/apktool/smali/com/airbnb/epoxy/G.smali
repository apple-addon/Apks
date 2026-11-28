.class public final Lcom/airbnb/epoxy/G;
.super Lcom/airbnb/epoxy/C;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/C<",
        "Lcom/airbnb/epoxy/w;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic h:Lcom/apple/android/music/collection/mediaapi/fragment/Y;

.field public final synthetic j:Lcom/airbnb/epoxy/H;


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/H;Lcom/apple/android/music/collection/mediaapi/fragment/Y;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/airbnb/epoxy/G;->j:Lcom/airbnb/epoxy/H;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/airbnb/epoxy/G;->h:Lcom/apple/android/music/collection/mediaapi/fragment/Y;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    const-class p2, Lcom/airbnb/epoxy/w;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2}, Lcom/airbnb/epoxy/C;-><init>(Lcom/airbnb/epoxy/r;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final D(IILandroid/view/View;Lcom/airbnb/epoxy/w;)V
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/G;->h:Lcom/apple/android/music/collection/mediaapi/fragment/Y;

    .line 2
    .line 3
    instance-of p1, p4, Lcom/apple/android/music/v0;

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    move-object p3, p4

    .line 9
    check-cast p3, Lcom/apple/android/music/v0;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-object p3, p2

    .line 13
    :goto_0
    if-eqz p3, :cond_1

    .line 14
    .line 15
    iget p3, p3, Lcom/apple/android/music/v0;->V:I

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    const/4 p3, -0x1

    .line 19
    :goto_1
    if-ltz p3, :cond_8

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y;->h:Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    move-object p1, p4

    .line 30
    check-cast p1, Lcom/apple/android/music/v0;

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move-object p1, p2

    .line 34
    :goto_2
    if-eqz p1, :cond_3

    .line 35
    .line 36
    iget-object p1, p1, Lcom/apple/android/music/v0;->Q:Ljava/lang/String;

    .line 37
    .line 38
    goto :goto_3

    .line 39
    :cond_3
    move-object p1, p2

    .line 40
    :goto_3
    invoke-virtual {v0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isSelfProfile(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    const-string v0, "b"

    .line 45
    .line 46
    const-string v1, "requireContext(...)"

    .line 47
    .line 48
    if-eqz p1, :cond_6

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    invoke-static {p3, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getCollaboratorItem()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    if-eqz v1, :cond_4

    .line 70
    .line 71
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    goto :goto_4

    .line 76
    :cond_4
    move-object v1, p2

    .line 77
    :goto_4
    if-eqz p4, :cond_5

    .line 78
    .line 79
    iget-wide v2, p4, Lcom/airbnb/epoxy/w;->a:J

    .line 80
    .line 81
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    :cond_5
    invoke-virtual {p1, p3, v1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getLeaveCollabDialogBuilder(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Long;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/fragments/b$c;->a()Lcom/apple/android/music/commerce/fragments/b;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    if-eqz p4, :cond_7

    .line 113
    .line 114
    iget-wide v3, p4, Lcom/airbnb/epoxy/w;->a:J

    .line 115
    .line 116
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    :cond_7
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object p3

    .line 124
    invoke-virtual {p1, v2, p2, p3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getRemoveCollabDialogBuilder(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/fragments/b$c;->a()Lcom/apple/android/music/commerce/fragments/b;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    :cond_8
    return-void
.end method

.method public final E(Lcom/airbnb/epoxy/w;Landroid/view/View;FLandroid/graphics/Canvas;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w;",
            "Landroid/view/View;",
            "F",
            "Landroid/graphics/Canvas;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/G;->h:Lcom/apple/android/music/collection/mediaapi/fragment/Y;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    cmpg-float p1, p3, p1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y;->b:Landroid/graphics/drawable/ColorDrawable;

    .line 7
    .line 8
    if-gez p1, :cond_0

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    const-string p1, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable"

    .line 13
    .line 14
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const v1, 0x7f06041f

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v1}, Landroid/content/Context;->getColor(I)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/ColorDrawable;->setColor(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    int-to-float v1, v1

    .line 40
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    mul-float/2addr v2, v1

    .line 45
    float-to-int v1, v2

    .line 46
    sub-int/2addr p1, v1

    .line 47
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    invoke-virtual {p2}, Landroid/view/View;->getBottom()I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    invoke-virtual {v0, p1, v1, v2, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 60
    .line 61
    .line 62
    :cond_0
    if-eqz p4, :cond_1

    .line 63
    .line 64
    invoke-virtual {v0, p4}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    if-eqz p2, :cond_2

    .line 68
    .line 69
    invoke-virtual {p2}, Landroid/view/View;->getBottom()I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    sub-int/2addr p1, v0

    .line 78
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    int-to-float v0, v0

    .line 83
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    int-to-float v1, v1

    .line 88
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 89
    .line 90
    .line 91
    move-result p3

    .line 92
    mul-float/2addr p3, v1

    .line 93
    sub-float/2addr v0, p3

    .line 94
    iget p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y;->c:I

    .line 95
    .line 96
    int-to-float p3, p3

    .line 97
    add-float/2addr v0, p3

    .line 98
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    int-to-float p2, p2

    .line 103
    int-to-float p1, p1

    .line 104
    const/4 p3, 0x2

    .line 105
    int-to-float p3, p3

    .line 106
    div-float/2addr p1, p3

    .line 107
    add-float/2addr p1, p2

    .line 108
    const/4 p2, 0x4

    .line 109
    int-to-float p2, p2

    .line 110
    iget p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y;->e:F

    .line 111
    .line 112
    div-float p2, p3, p2

    .line 113
    .line 114
    add-float/2addr p2, p1

    .line 115
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y;->g:Landroid/graphics/Paint;

    .line 116
    .line 117
    const/4 v1, -0x1

    .line 118
    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 119
    .line 120
    .line 121
    new-instance v2, Landroid/graphics/LightingColorFilter;

    .line 122
    .line 123
    const/4 v3, 0x0

    .line 124
    invoke-direct {v2, v1, v3}, Landroid/graphics/LightingColorFilter;-><init>(II)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, p3}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 131
    .line 132
    .line 133
    const/4 p3, 0x1

    .line 134
    invoke-virtual {p1, p3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 135
    .line 136
    .line 137
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y;->f:Landroid/graphics/Typeface;

    .line 138
    .line 139
    invoke-virtual {p1, p3}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 140
    .line 141
    .line 142
    if-eqz p4, :cond_2

    .line 143
    .line 144
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y;->d:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {p4, p0, v0, p2, p1}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 147
    .line 148
    .line 149
    :cond_2
    return-void
.end method

.method public final F()V
    .locals 0

    .line 1
    return-void
.end method

.method public final G(Lcom/airbnb/epoxy/w;Landroid/view/View;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w;",
            "Landroid/view/View;",
            "I)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final x(Lcom/airbnb/epoxy/w;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public final y(Lcom/airbnb/epoxy/w;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/G;->j:Lcom/airbnb/epoxy/H;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/airbnb/epoxy/H;->b:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/airbnb/epoxy/C;->e:Ljava/lang/Class;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    :goto_0
    const/4 v1, 0x0

    .line 28
    if-eqz v0, :cond_5

    .line 29
    .line 30
    iget-object p0, p0, Lcom/airbnb/epoxy/G;->h:Lcom/apple/android/music/collection/mediaapi/fragment/Y;

    .line 31
    .line 32
    instance-of v0, p1, Lcom/apple/android/music/v0;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    check-cast p1, Lcom/apple/android/music/v0;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/4 p1, 0x0

    .line 40
    :goto_1
    if-eqz p1, :cond_4

    .line 41
    .line 42
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y;->h:Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isHost()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget-object v3, p1, Lcom/apple/android/music/v0;->Q:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isSelfProfile(Ljava/lang/String;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isHost()Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_4

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->d1()Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    iget-object v0, p1, Lcom/apple/android/music/v0;->Q:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->isSelfProfile(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    if-eqz p0, :cond_4

    .line 87
    .line 88
    iget-object p0, p1, Lcom/apple/android/music/v0;->H:Ljava/lang/Boolean;

    .line 89
    .line 90
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 91
    .line 92
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    if-eqz p0, :cond_4

    .line 97
    .line 98
    :cond_3
    move p0, v2

    .line 99
    goto :goto_2

    .line 100
    :cond_4
    move p0, v1

    .line 101
    :goto_2
    if-eqz p0, :cond_5

    .line 102
    .line 103
    return v2

    .line 104
    :cond_5
    return v1
.end method

.method public final z()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/G;->j:Lcom/airbnb/epoxy/H;

    .line 2
    .line 3
    iget p0, p0, Lcom/airbnb/epoxy/H;->a:I

    .line 4
    .line 5
    return p0
.end method
