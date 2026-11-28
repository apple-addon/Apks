.class public final Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;
.super LM9/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/activity/PlayerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "FlatBottomNavigationHolder"
.end annotation


# instance fields
.field public final c:Lcom/apple/android/music/common/behavior/StaticCollapsedBottomSheetBehavior;

.field public final d:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

.field public final e:Landroid/view/View;

.field public final f:Landroid/view/View;

.field public final g:Landroid/view/View;

.field public final h:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/apple/android/music/common/activity/PlayerActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/PlayerActivity;Landroid/view/View;Lcom/apple/android/music/common/behavior/StaticCollapsedBottomSheetBehavior;Lcom/apple/android/music/player/PlayerBottomSheetBehavior;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;->i:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, LM9/e;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;->c:Lcom/apple/android/music/common/behavior/StaticCollapsedBottomSheetBehavior;

    .line 7
    .line 8
    iput-object p4, p0, LM9/e;->a:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 9
    .line 10
    const p3, 0x7f0a0165

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    check-cast p3, Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 18
    .line 19
    iput-object p3, p0, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;->d:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 20
    .line 21
    const p3, 0x7f0a0168

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    iput-object p3, p0, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;->e:Landroid/view/View;

    .line 29
    .line 30
    const p3, 0x7f0a030c

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    iput-object p3, p0, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;->f:Landroid/view/View;

    .line 38
    .line 39
    const p3, 0x7f0a040a

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    iput-object p2, p0, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;->g:Landroid/view/View;

    .line 47
    .line 48
    new-instance p2, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder$1;

    .line 49
    .line 50
    invoke-direct {p2, p0, p1, p4}, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder$1;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;Lcom/apple/android/music/common/activity/PlayerActivity;Lcom/apple/android/music/player/PlayerBottomSheetBehavior;)V

    .line 51
    .line 52
    .line 53
    iput-object p2, p0, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;->h:Landroidx/lifecycle/K;

    .line 54
    .line 55
    iget-object p0, p1, Lcom/apple/android/music/common/activity/PlayerActivity;->X0:Landroidx/lifecycle/MutableLiveData;

    .line 56
    .line 57
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final b(F)V
    .locals 6

    .line 1
    iget v0, p0, LM9/e;->b:F

    .line 2
    .line 3
    mul-float/2addr v0, p1

    .line 4
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;->c:Lcom/apple/android/music/common/behavior/StaticCollapsedBottomSheetBehavior;

    .line 5
    .line 6
    iput v0, v1, Lcom/apple/android/music/player/PlayerBottomSheetBehavior;->H0:F

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;->i:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 9
    .line 10
    invoke-virtual {v1}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const v3, 0x7f060032

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-static {v0, v2}, Lcom/apple/android/music/utils/F;->f(FI)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const v3, 0x10100a0

    .line 26
    .line 27
    .line 28
    filled-new-array {v3}, [I

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    const/4 v4, 0x0

    .line 33
    new-array v4, v4, [I

    .line 34
    .line 35
    filled-new-array {v3, v4}, [[I

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    const v4, 0x7f0603f2

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v4}, Landroid/content/Context;->getColor(I)I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    invoke-static {v0, v4}, Lcom/apple/android/music/utils/F;->f(FI)I

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    const v5, 0x7f060081

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v5}, Landroid/content/Context;->getColor(I)I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    invoke-static {v0, v5}, Lcom/apple/android/music/utils/F;->f(FI)I

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    filled-new-array {v5, v4}, [I

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    new-instance v5, Landroid/content/res/ColorStateList;

    .line 66
    .line 67
    invoke-direct {v5, v3, v4}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 68
    .line 69
    .line 70
    iget-object v3, p0, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;->d:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 71
    .line 72
    if-eqz v3, :cond_0

    .line 73
    .line 74
    invoke-virtual {v3, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3, v5}, Luf/j;->setItemIconTintList(Landroid/content/res/ColorStateList;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v5}, Luf/j;->setItemTextColor(Landroid/content/res/ColorStateList;)V

    .line 81
    .line 82
    .line 83
    :cond_0
    iget-object v3, p0, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;->e:Landroid/view/View;

    .line 84
    .line 85
    if-eqz v3, :cond_1

    .line 86
    .line 87
    invoke-virtual {v3, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 88
    .line 89
    .line 90
    :cond_1
    iget-object v2, p0, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;->f:Landroid/view/View;

    .line 91
    .line 92
    if-eqz v2, :cond_2

    .line 93
    .line 94
    invoke-virtual {v1}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    const v3, 0x7f060412

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    invoke-static {v0, v1}, Lcom/apple/android/music/utils/F;->f(FI)I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    invoke-virtual {v2, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 110
    .line 111
    .line 112
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;->g:Landroid/view/View;

    .line 113
    .line 114
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-nez v0, :cond_4

    .line 119
    .line 120
    const v0, 0x7f0a0938

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    const/high16 v1, 0x3f800000    # 1.0f

    .line 128
    .line 129
    if-eqz v0, :cond_3

    .line 130
    .line 131
    sub-float v2, v1, p1

    .line 132
    .line 133
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    int-to-float v3, v3

    .line 138
    mul-float/2addr v2, v3

    .line 139
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 140
    .line 141
    .line 142
    :cond_3
    float-to-double v2, p1

    .line 143
    invoke-static {v2, v3}, Ljava/lang/Math;->log(D)D

    .line 144
    .line 145
    .line 146
    move-result-wide v2

    .line 147
    const-wide/high16 v4, 0x3fd0000000000000L    # 0.25

    .line 148
    .line 149
    mul-double/2addr v2, v4

    .line 150
    double-to-float p1, v2

    .line 151
    add-float/2addr p1, v1

    .line 152
    const/4 v0, 0x0

    .line 153
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 154
    .line 155
    .line 156
    move-result p1

    .line 157
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 158
    .line 159
    .line 160
    :cond_4
    return-void
.end method

.method public final c(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$FlatBottomNavigationHolder;->i:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 2
    .line 3
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f050007

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    .line 18
    const/16 v1, 0x23

    .line 19
    .line 20
    if-lt v0, v1, :cond_3

    .line 21
    .line 22
    const/4 v0, 0x3

    .line 23
    if-eq p1, v0, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x4

    .line 26
    if-eq p1, v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->n1:Ljava/lang/Integer;

    .line 30
    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->n1:Ljava/lang/Integer;

    .line 42
    .line 43
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    invoke-virtual {p1, p0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->n1:Ljava/lang/Integer;

    .line 52
    .line 53
    if-nez p1, :cond_2

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Landroid/view/View;->getSystemUiVisibility()I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->n1:Ljava/lang/Integer;

    .line 72
    .line 73
    :cond_2
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->n1:Ljava/lang/Integer;

    .line 82
    .line 83
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    and-int/lit16 p0, p0, -0x2011

    .line 88
    .line 89
    invoke-virtual {p1, p0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 90
    .line 91
    .line 92
    :cond_3
    :goto_0
    return-void
.end method
