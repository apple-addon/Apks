.class public final Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;
.super Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;,
        Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$f;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\n\u00b2\u0006\u000c\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0007\u001a\u00020\u00058\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\t\u001a\u00020\u00088\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;",
        "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;",
        "<init>",
        "()V",
        "e",
        "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;",
        "fragmentLyricsViewModel",
        "activityLyricsViewModel",
        "Lcom/apple/android/music/common/MainActivityViewModel;",
        "mainViewModel",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final b0:Ljava/lang/String;

.field public static final c0:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$a;

.field public static final d0:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$d;

.field public static final e0:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$c;

.field public static final f0:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$b;


# instance fields
.field public final H:Ljava/lang/String;

.field public L:Lcom/apple/android/music/model/CollectionItemView;

.field public M:Lq8/w5;

.field public Q:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

.field public final T:Landroidx/lifecycle/d0;

.field public final U:Landroidx/lifecycle/d0;

.field public V:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;

.field public W:I

.field public X:Z

.field public Y:Ljava/lang/Boolean;

.field public Z:Lcom/apple/android/music/ttml/g;

.field public final a0:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/actionsheet/v;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, ".BUNDLE_IS_ORIENTATION_CHANGE"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 21
    .line 22
    new-instance v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$a;

    .line 23
    .line 24
    const-string v1, "position"

    .line 25
    .line 26
    const-class v2, Landroid/graphics/PointF;

    .line 27
    .line 28
    invoke-direct {v0, v2, v1}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->c0:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$a;

    .line 32
    .line 33
    new-instance v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$d;

    .line 34
    .line 35
    const-string v1, "size"

    .line 36
    .line 37
    const-class v2, Landroid/util/Size;

    .line 38
    .line 39
    invoke-direct {v0, v2, v1}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->d0:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$d;

    .line 43
    .line 44
    new-instance v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$c;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->e0:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$c;

    .line 50
    .line 51
    new-instance v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$b;

    .line 52
    .line 53
    const-string v1, "scaleXY"

    .line 54
    .line 55
    sget-object v2, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 56
    .line 57
    invoke-direct {v0, v2, v1}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->f0:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$b;

    .line 61
    .line 62
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/apple/android/music/playback/util/LocaleUtil;->getSystemLyricsLanguage()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->H:Ljava/lang/String;

    .line 9
    .line 10
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 11
    .line 12
    const-class v1, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$t;

    .line 19
    .line 20
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$t;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 21
    .line 22
    .line 23
    new-instance v3, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$u;

    .line 24
    .line 25
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$u;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 26
    .line 27
    .line 28
    new-instance v4, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$v;

    .line 29
    .line 30
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$v;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object v1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->T:Landroidx/lifecycle/d0;

    .line 38
    .line 39
    new-instance v1, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$w;

    .line 40
    .line 41
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$w;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 42
    .line 43
    .line 44
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 45
    .line 46
    new-instance v3, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$x;

    .line 47
    .line 48
    invoke-direct {v3, v1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$x;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$w;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    const-class v2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    new-instance v2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$y;

    .line 62
    .line 63
    invoke-direct {v2, v1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$y;-><init>(Lai/k;)V

    .line 64
    .line 65
    .line 66
    new-instance v3, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$z;

    .line 67
    .line 68
    invoke-direct {v3, v1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$z;-><init>(Lai/k;)V

    .line 69
    .line 70
    .line 71
    new-instance v4, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$A;

    .line 72
    .line 73
    invoke-direct {v4, p0, v1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$A;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;Lai/k;)V

    .line 74
    .line 75
    .line 76
    invoke-static {p0, v0, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->U:Landroidx/lifecycle/d0;

    .line 81
    .line 82
    const/4 v0, -0x1

    .line 83
    iput v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->W:I

    .line 84
    .line 85
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 86
    .line 87
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Y:Ljava/lang/Boolean;

    .line 88
    .line 89
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 90
    .line 91
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 92
    .line 93
    .line 94
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->a0:Landroidx/lifecycle/MutableLiveData;

    .line 95
    .line 96
    return-void
.end method

.method public static final e1(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;Landroid/os/Bundle;Landroid/view/View;Landroid/view/View;)Landroidx/cardview/widget/CardView;
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    sget-object v2, Lcom/apple/android/music/utils/G;->p:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-nez v2, :cond_9

    .line 11
    .line 12
    instance-of v2, p2, Landroid/view/ViewGroup;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    check-cast p2, Landroid/view/ViewGroup;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object p2, v3

    .line 20
    :goto_0
    if-eqz p2, :cond_9

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    sget-object v4, Landroidx/databinding/g;->b:Lq8/W2;

    .line 27
    .line 28
    const v5, 0x7f0d0725

    .line 29
    .line 30
    .line 31
    invoke-static {v2, v5, p2, v1, v4}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lq8/zc;

    .line 36
    .line 37
    sget-object v4, Lcom/apple/android/music/utils/G;->q:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    sget-object v5, Lcom/apple/android/music/utils/G;->r:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    sget-object v6, Lcom/apple/android/music/utils/G;->s:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {p1, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    sget-object v7, Lcom/apple/android/music/utils/G;->t:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p1, v7}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    sget-object v8, Lcom/apple/android/music/utils/G;->v:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {p1, v8}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    if-eqz v8, :cond_1

    .line 68
    .line 69
    array-length v9, v8

    .line 70
    invoke-static {v8, v1, v9}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    goto :goto_1

    .line 75
    :cond_1
    move-object v8, v3

    .line 76
    :goto_1
    sget-object v9, Lcom/apple/android/music/utils/G;->u:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {p1, v9}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_2

    .line 83
    .line 84
    array-length v3, p1

    .line 85
    invoke-static {p1, v1, v3}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    :cond_2
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 90
    .line 91
    const/16 v9, 0x23

    .line 92
    .line 93
    if-ge p1, v9, :cond_4

    .line 94
    .line 95
    sget-object p1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 96
    .line 97
    const-class v9, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 98
    .line 99
    invoke-virtual {p1, v9}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    new-instance v9, Lcom/apple/android/music/common/actionsheet/lyrics/i;

    .line 104
    .line 105
    invoke-direct {v9, p0, v1}, Lcom/apple/android/music/common/actionsheet/lyrics/i;-><init>(Landroidx/fragment/app/o;I)V

    .line 106
    .line 107
    .line 108
    new-instance v10, Lcom/apple/android/music/common/actionsheet/lyrics/j;

    .line 109
    .line 110
    invoke-direct {v10, p0, v1}, Lcom/apple/android/music/common/actionsheet/lyrics/j;-><init>(Landroidx/fragment/app/o;I)V

    .line 111
    .line 112
    .line 113
    new-instance v11, Lcom/apple/android/music/common/actionsheet/lyrics/k;

    .line 114
    .line 115
    invoke-direct {v11, p0}, Lcom/apple/android/music/common/actionsheet/lyrics/k;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 116
    .line 117
    .line 118
    invoke-static {p0, p1, v9, v10, v11}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    check-cast p0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    check-cast p0, Ljava/lang/Integer;

    .line 137
    .line 138
    if-eqz p0, :cond_3

    .line 139
    .line 140
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 141
    .line 142
    .line 143
    move-result p0

    .line 144
    goto :goto_2

    .line 145
    :cond_3
    move p0, v1

    .line 146
    :goto_2
    sub-int/2addr v5, p0

    .line 147
    :cond_4
    iget-object p0, v2, Lq8/zc;->Z:Landroidx/cardview/widget/CardView;

    .line 148
    .line 149
    invoke-virtual {p0, v4}, Landroid/view/View;->setLeft(I)V

    .line 150
    .line 151
    .line 152
    iget-object p0, v2, Lq8/zc;->Z:Landroidx/cardview/widget/CardView;

    .line 153
    .line 154
    invoke-virtual {p0, v5}, Landroid/view/View;->setTop(I)V

    .line 155
    .line 156
    .line 157
    iget-object p1, v2, Lq8/zc;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 158
    .line 159
    if-eqz p3, :cond_5

    .line 160
    .line 161
    invoke-static {p3}, Landroidx/databinding/g;->c(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 162
    .line 163
    .line 164
    move-result-object p3

    .line 165
    check-cast p3, Lq8/xc;

    .line 166
    .line 167
    if-eqz p3, :cond_5

    .line 168
    .line 169
    iget-object v9, p3, Lq8/xc;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 170
    .line 171
    invoke-virtual {v9}, Landroid/view/View;->getWidth()I

    .line 172
    .line 173
    .line 174
    move-result v9

    .line 175
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 176
    .line 177
    .line 178
    move-result-object v10

    .line 179
    iput v9, v10, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 180
    .line 181
    invoke-virtual {p1, v10}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 182
    .line 183
    .line 184
    iget-object p3, p3, Lq8/xc;->f0:Ljava/lang/String;

    .line 185
    .line 186
    invoke-virtual {v2, p3}, Lq8/zc;->o0(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    :cond_5
    invoke-virtual {p1, v0}, Landroid/view/View;->setSelected(Z)V

    .line 190
    .line 191
    .line 192
    const-string p1, "getResources(...)"

    .line 193
    .line 194
    if-eqz v8, :cond_6

    .line 195
    .line 196
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 197
    .line 198
    .line 199
    move-result-object p3

    .line 200
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    new-instance v9, Landroid/graphics/drawable/BitmapDrawable;

    .line 204
    .line 205
    invoke-direct {v9, p3, v8}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 206
    .line 207
    .line 208
    iget-object p3, v2, Lq8/zc;->X:Landroid/widget/ImageView;

    .line 209
    .line 210
    invoke-virtual {p3, v9}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 211
    .line 212
    .line 213
    :cond_6
    iget-object p3, v2, Lq8/zc;->a0:Landroid/widget/ImageView;

    .line 214
    .line 215
    if-eqz v3, :cond_7

    .line 216
    .line 217
    invoke-virtual {p2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 218
    .line 219
    .line 220
    move-result-object v8

    .line 221
    invoke-static {v8, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    new-instance p1, Landroid/graphics/drawable/BitmapDrawable;

    .line 225
    .line 226
    invoke-direct {p1, v8, v3}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {p3, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 230
    .line 231
    .line 232
    :cond_7
    sget-object p1, Landroid/graphics/PorterDuff$Mode;->ADD:Landroid/graphics/PorterDuff$Mode;

    .line 233
    .line 234
    new-array p1, v0, [Landroid/view/View;

    .line 235
    .line 236
    aput-object p3, p1, v1

    .line 237
    .line 238
    invoke-static {p1}, Lcom/apple/android/music/player/f1;->k([Landroid/view/View;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v2}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 242
    .line 243
    .line 244
    move-result p1

    .line 245
    if-eqz p1, :cond_8

    .line 246
    .line 247
    invoke-virtual {v2}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 248
    .line 249
    .line 250
    :cond_8
    const/high16 p1, 0x40000000    # 2.0f

    .line 251
    .line 252
    invoke-static {v6, p1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 253
    .line 254
    .line 255
    move-result p3

    .line 256
    invoke-static {v7, p1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 257
    .line 258
    .line 259
    move-result p1

    .line 260
    invoke-virtual {p0, p3, p1}, Landroid/view/View;->measure(II)V

    .line 261
    .line 262
    .line 263
    add-int/2addr v6, v4

    .line 264
    add-int/2addr v7, v5

    .line 265
    invoke-virtual {p0, v4, v5, v6, v7}, Landroid/view/View;->layout(IIII)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getOverlay()Landroid/view/ViewGroupOverlay;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    invoke-virtual {p1, p0}, Landroid/view/ViewGroupOverlay;->add(Landroid/view/View;)V

    .line 273
    .line 274
    .line 275
    return-object p0

    .line 276
    :cond_9
    return-object v3
.end method

.method public static final f1(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;I)Lcom/apple/android/music/common/actionsheet/lyrics/l;
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz p0, :cond_7

    .line 7
    .line 8
    iget-object p0, p0, Lq8/w5;->g0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    instance-of v3, p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    check-cast p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object p0, v2

    .line 22
    :goto_0
    if-eqz p0, :cond_6

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    invoke-virtual {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->f1()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    new-instance v5, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    if-gt v3, v4, :cond_5

    .line 38
    .line 39
    :goto_1
    if-eq v3, p1, :cond_4

    .line 40
    .line 41
    invoke-virtual {p0, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->E(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    if-eqz v6, :cond_4

    .line 46
    .line 47
    invoke-static {v6}, Landroidx/databinding/g;->c(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    check-cast v6, Lq8/xc;

    .line 52
    .line 53
    if-eqz v6, :cond_4

    .line 54
    .line 55
    const/4 v7, 0x0

    .line 56
    if-ge v3, p1, :cond_1

    .line 57
    .line 58
    const/high16 v8, -0x3cea0000    # -150.0f

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_1
    if-le v3, p1, :cond_2

    .line 62
    .line 63
    const/high16 v8, 0x43160000    # 150.0f

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    move v8, v7

    .line 67
    :goto_2
    sub-int v9, v3, p1

    .line 68
    .line 69
    invoke-static {v9}, Ljava/lang/Math;->abs(I)I

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    int-to-long v9, v9

    .line 74
    const-wide/16 v11, 0x28

    .line 75
    .line 76
    mul-long/2addr v9, v11

    .line 77
    sget-object v11, Landroid/view/View;->TRANSLATION_Y:Landroid/util/Property;

    .line 78
    .line 79
    const/4 v12, 0x2

    .line 80
    new-array v12, v12, [F

    .line 81
    .line 82
    aput v8, v12, v0

    .line 83
    .line 84
    aput v7, v12, v1

    .line 85
    .line 86
    iget-object v6, v6, Lq8/xc;->Y:Landroid/widget/FrameLayout;

    .line 87
    .line 88
    invoke-static {v6, v11, v12}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    invoke-virtual {v7, v9, v10}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 93
    .line 94
    .line 95
    const-wide/16 v11, 0x1f4

    .line 96
    .line 97
    invoke-virtual {v7, v11, v12}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 98
    .line 99
    .line 100
    if-ge v3, p1, :cond_3

    .line 101
    .line 102
    new-instance v8, Landroid/view/animation/DecelerateInterpolator;

    .line 103
    .line 104
    invoke-direct {v8}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 105
    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_3
    new-instance v8, Landroid/view/animation/OvershootInterpolator;

    .line 109
    .line 110
    invoke-direct {v8}, Landroid/view/animation/OvershootInterpolator;-><init>()V

    .line 111
    .line 112
    .line 113
    :goto_3
    invoke-virtual {v7, v8}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 114
    .line 115
    .line 116
    sget-object v8, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 117
    .line 118
    new-array v11, v1, [F

    .line 119
    .line 120
    const/high16 v12, 0x3f800000    # 1.0f

    .line 121
    .line 122
    aput v12, v11, v0

    .line 123
    .line 124
    invoke-static {v6, v8, v11}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    invoke-virtual {v6, v9, v10}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 129
    .line 130
    .line 131
    const-wide/16 v8, 0xfa

    .line 132
    .line 133
    invoke-virtual {v6, v8, v9}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 134
    .line 135
    .line 136
    new-instance v8, Landroid/view/animation/AccelerateInterpolator;

    .line 137
    .line 138
    invoke-direct {v8}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v6, v8}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    :cond_4
    if-eq v3, v4, :cond_5

    .line 151
    .line 152
    add-int/2addr v3, v1

    .line 153
    goto :goto_1

    .line 154
    :cond_5
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 155
    .line 156
    .line 157
    move-result p0

    .line 158
    if-nez p0, :cond_6

    .line 159
    .line 160
    new-instance p0, Landroid/animation/AnimatorSet;

    .line 161
    .line 162
    invoke-direct {p0}, Landroid/animation/AnimatorSet;-><init>()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0, v5}, Landroid/animation/AnimatorSet;->playTogether(Ljava/util/Collection;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0}, Landroid/animation/AnimatorSet;->start()V

    .line 169
    .line 170
    .line 171
    new-instance p1, Lcom/apple/android/music/common/actionsheet/lyrics/l;

    .line 172
    .line 173
    invoke-direct {p1, p0, v2}, Lcom/apple/android/music/common/actionsheet/lyrics/l;-><init>(Landroid/animation/AnimatorSet;Lkotlin/coroutines/Continuation;)V

    .line 174
    .line 175
    .line 176
    return-object p1

    .line 177
    :cond_6
    return-object v2

    .line 178
    :cond_7
    const-string p0, "mBinding"

    .line 179
    .line 180
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw v2
.end method


# virtual methods
.method public final dismiss()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->dismiss()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Y:Ljava/lang/Boolean;

    .line 5
    .line 6
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Z:Lcom/apple/android/music/ttml/g;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-virtual {p0, v0, v1, v2}, Lcom/apple/android/music/ttml/g;->a(JZ)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final g1()Ljava/lang/Integer;
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->W:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Y:Ljava/lang/Boolean;

    .line 12
    .line 13
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v2, 0x0

    .line 20
    if-nez v0, :cond_3

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Q:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 23
    .line 24
    const-string v3, "mLyricsViewModel"

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentHighlightedLine()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eq v0, v1, :cond_3

    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Q:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 35
    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentHighlightedLine()I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :cond_1
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw v2

    .line 51
    :cond_2
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v2

    .line 55
    :cond_3
    return-object v2
.end method

.method public final getTheme()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0x7f050007

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    const p0, 0x7f1502c8

    .line 15
    .line 16
    .line 17
    return p0

    .line 18
    :cond_0
    const p0, 0x7f1502c7

    .line 19
    .line 20
    .line 21
    return p0
.end method

.method public final h1()Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->U:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final i1()V
    .locals 3

    .line 1
    new-instance v0, Landroidx/appcompat/app/d$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    :cond_0
    invoke-direct {v0, v1}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    const v1, 0x7f140b6a

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/d$a;->a(I)V

    .line 22
    .line 23
    .line 24
    const v1, 0x7f1407a7

    .line 25
    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-virtual {v0, v1, v2}, Landroidx/appcompat/app/d$a;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Landroidx/appcompat/app/d$a;->create()Landroidx/appcompat/app/d;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v1, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$s;

    .line 37
    .line 38
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$s;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setOnShowListener(Landroid/content/DialogInterface$OnShowListener;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 2

    .line 1
    const-string v0, "dialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCancel(Landroid/content/DialogInterface;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Y:Ljava/lang/Boolean;

    .line 10
    .line 11
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Z:Lcom/apple/android/music/ttml/g;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    const-wide/16 v0, 0x0

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    invoke-virtual {p0, v0, v1, p1}, Lcom/apple/android/music/ttml/g;->a(JZ)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const-string v2, "BUNDLE_KEY_ITEM"

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v0, v1

    .line 19
    :goto_0
    instance-of v2, v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move-object v0, v1

    .line 27
    :goto_1
    if-eqz v0, :cond_a

    .line 28
    .line 29
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->L:Lcom/apple/android/music/model/CollectionItemView;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const/4 v2, -0x1

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    const-string v3, "BUNDLE_INITIAL_SELECTED_LINE"

    .line 39
    .line 40
    invoke-virtual {v0, v3, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    :cond_2
    iput v2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->W:I

    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    sget-object v2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {p1, v2, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    goto :goto_2

    .line 56
    :cond_3
    move p1, v0

    .line 57
    :goto_2
    iput-boolean p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->X:Z

    .line 58
    .line 59
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-eqz p1, :cond_9

    .line 64
    .line 65
    const-string v2, "BUNDLE_LYRICS_LOAD_REQUESTED"

    .line 66
    .line 67
    invoke-virtual {p1, v2, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    const-class v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 72
    .line 73
    if-eqz p1, :cond_4

    .line 74
    .line 75
    new-instance v2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$j;

    .line 76
    .line 77
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$j;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 78
    .line 79
    .line 80
    sget-object v3, Lai/m;->NONE:Lai/m;

    .line 81
    .line 82
    new-instance v4, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$k;

    .line 83
    .line 84
    invoke-direct {v4, v2}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$k;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$j;)V

    .line 85
    .line 86
    .line 87
    invoke-static {v3, v4}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 92
    .line 93
    invoke-virtual {v3, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    new-instance v3, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$l;

    .line 98
    .line 99
    invoke-direct {v3, v2}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$l;-><init>(Lai/k;)V

    .line 100
    .line 101
    .line 102
    new-instance v4, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$m;

    .line 103
    .line 104
    invoke-direct {v4, v2}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$m;-><init>(Lai/k;)V

    .line 105
    .line 106
    .line 107
    new-instance v5, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$n;

    .line 108
    .line 109
    invoke-direct {v5, p0, v2}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$n;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;Lai/k;)V

    .line 110
    .line 111
    .line 112
    invoke-static {p0, v0, v3, v4, v5}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 121
    .line 122
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Q:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_4
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 126
    .line 127
    invoke-virtual {v2, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    new-instance v2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$g;

    .line 132
    .line 133
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$g;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 134
    .line 135
    .line 136
    new-instance v3, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$h;

    .line 137
    .line 138
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$h;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 139
    .line 140
    .line 141
    new-instance v4, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$i;

    .line 142
    .line 143
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$i;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 144
    .line 145
    .line 146
    invoke-static {p0, v0, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    check-cast v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 155
    .line 156
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Q:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 157
    .line 158
    :goto_3
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Q:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 159
    .line 160
    const-string v2, "mLyricsViewModel"

    .line 161
    .line 162
    if-eqz v0, :cond_8

    .line 163
    .line 164
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentLyricsAdamId()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->L:Lcom/apple/android/music/model/CollectionItemView;

    .line 169
    .line 170
    const-string v4, "mItemToShare"

    .line 171
    .line 172
    if-eqz v3, :cond_7

    .line 173
    .line 174
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    if-eqz p1, :cond_9

    .line 183
    .line 184
    iget-boolean p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->X:Z

    .line 185
    .line 186
    if-nez p1, :cond_9

    .line 187
    .line 188
    if-nez v0, :cond_9

    .line 189
    .line 190
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->L:Lcom/apple/android/music/model/CollectionItemView;

    .line 191
    .line 192
    if-eqz p1, :cond_6

    .line 193
    .line 194
    instance-of v0, p1, Lcom/apple/android/music/model/PlaybackItem;

    .line 195
    .line 196
    if-eqz v0, :cond_9

    .line 197
    .line 198
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Q:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 199
    .line 200
    if-eqz p0, :cond_5

    .line 201
    .line 202
    check-cast p1, Lcom/apple/android/music/model/PlaybackItem;

    .line 203
    .line 204
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->loadLyrics(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :cond_5
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    throw v1

    .line 212
    :cond_6
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw v1

    .line 216
    :cond_7
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    throw v1

    .line 220
    :cond_8
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    throw v1

    .line 224
    :cond_9
    return-void

    .line 225
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 226
    .line 227
    const-string p1, "You must pass in a CollectionItemView to share through the arguments Bundle of this fragment!"

    .line 228
    .line 229
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    throw p0
.end method

.method public final onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 2

    .line 1
    new-instance p1, Lcom/apple/android/music/common/actionsheet/v;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->getTheme()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/common/actionsheet/v;-><init>(Landroid/content/Context;I)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p1, Lcom/apple/android/music/common/actionsheet/v;->Q:Ljava/lang/Integer;

    .line 20
    .line 21
    const/4 v0, 0x5

    .line 22
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p1, Lcom/apple/android/music/common/actionsheet/v;->T:Ljava/lang/Integer;

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->a0:Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-object p1
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "inflater"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    const-string v5, "BUNDLE_LYRICS_LOAD_REQUESTED"

    .line 19
    .line 20
    invoke-virtual {v2, v5, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object v2, v4

    .line 30
    :goto_0
    iput-object v2, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Y:Ljava/lang/Boolean;

    .line 31
    .line 32
    sget-object v2, Lcom/apple/android/music/utils/G;->a:Ljava/lang/String;

    .line 33
    .line 34
    const-string v5, "com.google.android.apps.messaging"

    .line 35
    .line 36
    const-string v6, "com.whatsapp"

    .line 37
    .line 38
    const-string v7, "com.facebook.katana"

    .line 39
    .line 40
    const-string v8, "com.instagram.android"

    .line 41
    .line 42
    filled-new-array {v2, v5, v6, v7, v8}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-static {v2}, Lbi/L;->p([Ljava/lang/Object;)Ljava/util/HashSet;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const-string v5, "com.apple.android.music.report.concern"

    .line 51
    .line 52
    filled-new-array {v5}, [Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    invoke-static {v5}, Lbi/L;->p([Ljava/lang/Object;)Ljava/util/HashSet;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    new-instance v6, Lcom/apple/android/music/common/actionsheet/V;

    .line 61
    .line 62
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    invoke-direct {v6, v7, v4, v2}, Lcom/apple/android/music/common/actionsheet/V;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/util/HashSet;)V

    .line 67
    .line 68
    .line 69
    iget-object v2, v6, Lcom/apple/android/music/common/actionsheet/V;->a:Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    int-to-float v7, v7

    .line 76
    const/high16 v8, 0x40900000    # 4.5f

    .line 77
    .line 78
    float-to-double v9, v8

    .line 79
    invoke-static {v9, v10}, Ljava/lang/Math;->floor(D)D

    .line 80
    .line 81
    .line 82
    move-result-wide v9

    .line 83
    double-to-float v9, v9

    .line 84
    cmpg-float v7, v7, v9

    .line 85
    .line 86
    if-gez v7, :cond_1

    .line 87
    .line 88
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    const v8, 0x7f07005f

    .line 93
    .line 94
    .line 95
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 96
    .line 97
    .line 98
    move-result v10

    .line 99
    new-instance v9, Lcom/airbnb/epoxy/Carousel$b;

    .line 100
    .line 101
    const/4 v11, 0x0

    .line 102
    const/4 v13, 0x0

    .line 103
    move v12, v10

    .line 104
    move v14, v10

    .line 105
    invoke-direct/range {v9 .. v14}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    int-to-float v8, v7

    .line 113
    goto :goto_2

    .line 114
    :cond_1
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    const v9, 0x7f07005d

    .line 119
    .line 120
    .line 121
    invoke-virtual {v7, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 122
    .line 123
    .line 124
    move-result v11

    .line 125
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    const v9, 0x7f0705ab

    .line 130
    .line 131
    .line 132
    invoke-virtual {v7, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 133
    .line 134
    .line 135
    move-result v12

    .line 136
    invoke-virtual {v5}, Ljava/util/HashSet;->isEmpty()Z

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    if-nez v7, :cond_2

    .line 141
    .line 142
    move v14, v3

    .line 143
    goto :goto_1

    .line 144
    :cond_2
    move v14, v12

    .line 145
    :goto_1
    new-instance v10, Lcom/airbnb/epoxy/Carousel$b;

    .line 146
    .line 147
    move v13, v11

    .line 148
    move v15, v12

    .line 149
    invoke-direct/range {v10 .. v15}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 150
    .line 151
    .line 152
    move-object v9, v10

    .line 153
    :goto_2
    new-instance v7, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;

    .line 154
    .line 155
    iget-object v10, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->L:Lcom/apple/android/music/model/CollectionItemView;

    .line 156
    .line 157
    const-string v11, "mItemToShare"

    .line 158
    .line 159
    if-eqz v10, :cond_19

    .line 160
    .line 161
    const v12, 0x7f1409ab

    .line 162
    .line 163
    .line 164
    invoke-virtual {v0, v12}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v12

    .line 168
    const-string v13, "getString(...)"

    .line 169
    .line 170
    invoke-static {v12, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    invoke-direct {v7, v0, v10, v12}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$e;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    new-instance v10, Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;

    .line 177
    .line 178
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 179
    .line 180
    .line 181
    move-result-object v12

    .line 182
    const-string v13, "requireActivity(...)"

    .line 183
    .line 184
    invoke-static {v12, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    invoke-direct {v10, v12, v7, v3}, Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/R0;Z)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v10, v6}, Lcom/airbnb/epoxy/TypedEpoxyController;->setData(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    sget-object v6, Landroidx/databinding/g;->b:Lq8/W2;

    .line 194
    .line 195
    const v12, 0x7f0d025e

    .line 196
    .line 197
    .line 198
    move-object/from16 v14, p2

    .line 199
    .line 200
    invoke-static {v1, v12, v14, v3, v6}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    check-cast v1, Lq8/w5;

    .line 205
    .line 206
    iput-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 207
    .line 208
    const-string v6, "mBinding"

    .line 209
    .line 210
    if-eqz v1, :cond_18

    .line 211
    .line 212
    iget-object v1, v1, Lq8/w5;->j0:Lcom/airbnb/epoxy/Carousel;

    .line 213
    .line 214
    invoke-virtual {v1, v8}, Lcom/airbnb/epoxy/Carousel;->setNumViewsToShowOnScreen(F)V

    .line 215
    .line 216
    .line 217
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 218
    .line 219
    if-eqz v1, :cond_17

    .line 220
    .line 221
    iget-object v1, v1, Lq8/w5;->j0:Lcom/airbnb/epoxy/Carousel;

    .line 222
    .line 223
    invoke-virtual {v1, v9}, Lcom/airbnb/epoxy/Carousel;->setPadding(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 224
    .line 225
    .line 226
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 227
    .line 228
    if-eqz v1, :cond_16

    .line 229
    .line 230
    new-instance v8, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 231
    .line 232
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 233
    .line 234
    .line 235
    invoke-direct {v8, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 236
    .line 237
    .line 238
    iget-object v1, v1, Lq8/w5;->j0:Lcom/airbnb/epoxy/Carousel;

    .line 239
    .line 240
    invoke-virtual {v1, v8}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 241
    .line 242
    .line 243
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 244
    .line 245
    if-eqz v1, :cond_15

    .line 246
    .line 247
    iget-object v1, v1, Lq8/w5;->j0:Lcom/airbnb/epoxy/Carousel;

    .line 248
    .line 249
    invoke-virtual {v1, v10}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 250
    .line 251
    .line 252
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 253
    .line 254
    if-eqz v1, :cond_14

    .line 255
    .line 256
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    if-nez v2, :cond_3

    .line 261
    .line 262
    goto :goto_3

    .line 263
    :cond_3
    const/16 v3, 0x8

    .line 264
    .line 265
    :goto_3
    iget-object v1, v1, Lq8/w5;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 266
    .line 267
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 268
    .line 269
    .line 270
    new-instance v1, Lcom/apple/android/music/common/actionsheet/V;

    .line 271
    .line 272
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    invoke-direct {v1, v2, v4, v5}, Lcom/apple/android/music/common/actionsheet/V;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/util/HashSet;)V

    .line 277
    .line 278
    .line 279
    new-instance v2, Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;

    .line 280
    .line 281
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    invoke-static {v3, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    invoke-direct {v2, v3, v7}, Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/R0;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v2, v1}, Lcom/airbnb/epoxy/TypedEpoxyController;->setData(Ljava/lang/Object;)V

    .line 292
    .line 293
    .line 294
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 295
    .line 296
    if-eqz v1, :cond_13

    .line 297
    .line 298
    new-instance v3, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 299
    .line 300
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 301
    .line 302
    .line 303
    const/4 v5, 0x1

    .line 304
    invoke-direct {v3, v5}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 305
    .line 306
    .line 307
    iget-object v1, v1, Lq8/w5;->k0:Lcom/airbnb/epoxy/EpoxyRecyclerView;

    .line 308
    .line 309
    invoke-virtual {v1, v3}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 310
    .line 311
    .line 312
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 313
    .line 314
    if-eqz v1, :cond_12

    .line 315
    .line 316
    iget-object v1, v1, Lq8/w5;->k0:Lcom/airbnb/epoxy/EpoxyRecyclerView;

    .line 317
    .line 318
    invoke-virtual {v1, v2}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 319
    .line 320
    .line 321
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 322
    .line 323
    if-eqz v1, :cond_11

    .line 324
    .line 325
    iget-object v2, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->L:Lcom/apple/android/music/model/CollectionItemView;

    .line 326
    .line 327
    if-eqz v2, :cond_10

    .line 328
    .line 329
    invoke-virtual {v1, v2}, Lq8/w5;->p0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 330
    .line 331
    .line 332
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 333
    .line 334
    if-eqz v1, :cond_f

    .line 335
    .line 336
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    if-eqz v2, :cond_4

    .line 341
    .line 342
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/BagConfig;->getLyricsShareCharLimit()I

    .line 343
    .line 344
    .line 345
    move-result v2

    .line 346
    goto :goto_4

    .line 347
    :cond_4
    const/16 v2, 0x95

    .line 348
    .line 349
    :goto_4
    invoke-virtual {v1, v2}, Lq8/w5;->r0(I)V

    .line 350
    .line 351
    .line 352
    new-instance v1, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;

    .line 353
    .line 354
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->h1()Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 359
    .line 360
    .line 361
    move-result-object v3

    .line 362
    invoke-static {v3, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    invoke-direct {v1, v2, v3, v7}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;Landroid/content/Context;Lcom/apple/android/music/common/R0;)V

    .line 366
    .line 367
    .line 368
    iget-object v2, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 369
    .line 370
    if-eqz v2, :cond_e

    .line 371
    .line 372
    iget-object v2, v2, Lq8/w5;->g0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 373
    .line 374
    invoke-virtual {v2, v1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 375
    .line 376
    .line 377
    iput-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->V:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;

    .line 378
    .line 379
    iget-boolean v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->X:Z

    .line 380
    .line 381
    if-nez v1, :cond_8

    .line 382
    .line 383
    iget v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->W:I

    .line 384
    .line 385
    const/4 v2, -0x1

    .line 386
    const-string v3, "mLyricsViewModel"

    .line 387
    .line 388
    if-ne v1, v2, :cond_6

    .line 389
    .line 390
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Q:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 391
    .line 392
    if-eqz v1, :cond_5

    .line 393
    .line 394
    sget-object v2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;->REQUEST_TRANSITION_PROPERTIES:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;

    .line 395
    .line 396
    invoke-virtual {v1, v2}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->notifyShareLyricsLifetime(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;)V

    .line 397
    .line 398
    .line 399
    goto :goto_5

    .line 400
    :cond_5
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    throw v4

    .line 404
    :cond_6
    :goto_5
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Q:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 405
    .line 406
    if-eqz v1, :cond_7

    .line 407
    .line 408
    invoke-virtual {v1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getLyricsResult()Landroidx/lifecycle/H;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 413
    .line 414
    .line 415
    move-result-object v2

    .line 416
    new-instance v3, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$setupListeners$1;

    .line 417
    .line 418
    invoke-direct {v3, v0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$setupListeners$1;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v1, v2, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 422
    .line 423
    .line 424
    goto :goto_6

    .line 425
    :cond_7
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    throw v4

    .line 429
    :cond_8
    :goto_6
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->h1()Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->getSongInfoLiveResult()Landroidx/lifecycle/H;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    new-instance v3, Lcom/apple/android/music/common/actionsheet/lyrics/b;

    .line 442
    .line 443
    invoke-direct {v3, v0}, Lcom/apple/android/music/common/actionsheet/lyrics/b;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 444
    .line 445
    .line 446
    new-instance v7, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0;

    .line 447
    .line 448
    invoke-direct {v7, v3}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 449
    .line 450
    .line 451
    invoke-virtual {v1, v2, v7}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 452
    .line 453
    .line 454
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->h1()Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    .line 455
    .line 456
    .line 457
    move-result-object v1

    .line 458
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->getLiveSelectedLines()Landroidx/lifecycle/H;

    .line 459
    .line 460
    .line 461
    move-result-object v1

    .line 462
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 463
    .line 464
    .line 465
    move-result-object v2

    .line 466
    new-instance v3, LAa/a;

    .line 467
    .line 468
    const/16 v7, 0x8

    .line 469
    .line 470
    invoke-direct {v3, v0, v7}, LAa/a;-><init>(Ljava/lang/Object;I)V

    .line 471
    .line 472
    .line 473
    new-instance v7, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0;

    .line 474
    .line 475
    invoke-direct {v7, v3}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v1, v2, v7}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 479
    .line 480
    .line 481
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->h1()Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    .line 482
    .line 483
    .line 484
    move-result-object v1

    .line 485
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->getInteractionLiveResult()Landroidx/lifecycle/H;

    .line 486
    .line 487
    .line 488
    move-result-object v1

    .line 489
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 490
    .line 491
    .line 492
    move-result-object v2

    .line 493
    new-instance v3, Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;

    .line 494
    .line 495
    new-instance v7, LS/M0;

    .line 496
    .line 497
    const/16 v8, 0x8

    .line 498
    .line 499
    invoke-direct {v7, v0, v8}, LS/M0;-><init>(Ljava/lang/Object;I)V

    .line 500
    .line 501
    .line 502
    invoke-direct {v3, v4, v7, v5, v4}, Lcom/apple/android/music/player/viewmodel/ConsumableEventObserver;-><init>(Loi/l;Loi/l;ILkotlin/jvm/internal/g;)V

    .line 503
    .line 504
    .line 505
    invoke-virtual {v1, v2, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 506
    .line 507
    .line 508
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Y:Ljava/lang/Boolean;

    .line 509
    .line 510
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 511
    .line 512
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v1

    .line 516
    if-nez v1, :cond_a

    .line 517
    .line 518
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->T:Landroidx/lifecycle/d0;

    .line 519
    .line 520
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v1

    .line 524
    check-cast v1, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 525
    .line 526
    invoke-virtual {v1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getCoverArtLiveResult()Landroidx/lifecycle/H;

    .line 527
    .line 528
    .line 529
    move-result-object v1

    .line 530
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 531
    .line 532
    .line 533
    move-result-object v1

    .line 534
    check-cast v1, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;

    .line 535
    .line 536
    if-eqz v1, :cond_a

    .line 537
    .line 538
    iget-object v1, v1, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;->b:Landroid/graphics/Bitmap;

    .line 539
    .line 540
    if-eqz v1, :cond_a

    .line 541
    .line 542
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 543
    .line 544
    .line 545
    move-result v2

    .line 546
    if-nez v2, :cond_a

    .line 547
    .line 548
    iget-object v2, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 549
    .line 550
    if-eqz v2, :cond_9

    .line 551
    .line 552
    iget-object v2, v2, Lq8/w5;->a0:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 553
    .line 554
    invoke-virtual {v2, v1}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->setArtwork(Landroid/graphics/Bitmap;)V

    .line 555
    .line 556
    .line 557
    goto :goto_7

    .line 558
    :cond_9
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 559
    .line 560
    .line 561
    throw v4

    .line 562
    :cond_a
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 563
    .line 564
    if-eqz v1, :cond_d

    .line 565
    .line 566
    new-instance v2, LG4/M;

    .line 567
    .line 568
    const/4 v3, 0x3

    .line 569
    invoke-direct {v2, v0, v3}, LG4/M;-><init>(Ljava/lang/Object;I)V

    .line 570
    .line 571
    .line 572
    iget-object v1, v1, Lq8/w5;->l0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 573
    .line 574
    invoke-virtual {v1, v2}, Lcom/apple/android/music/player/PlayerTransitionImageView;->setOnResourceAction(Lcom/apple/android/music/player/PlayerTransitionImageView$b;)V

    .line 575
    .line 576
    .line 577
    :goto_7
    iget-object v1, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 578
    .line 579
    if-eqz v1, :cond_c

    .line 580
    .line 581
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 582
    .line 583
    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 584
    .line 585
    .line 586
    move-result-object v1

    .line 587
    new-instance v2, Lcom/apple/android/music/common/actionsheet/lyrics/c;

    .line 588
    .line 589
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/actionsheet/lyrics/c;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V

    .line 590
    .line 591
    .line 592
    invoke-virtual {v1, v2}, Landroid/view/ViewTreeObserver;->addOnWindowFocusChangeListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V

    .line 593
    .line 594
    .line 595
    iget-object v0, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 596
    .line 597
    if-eqz v0, :cond_b

    .line 598
    .line 599
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 600
    .line 601
    const-string v1, "getRoot(...)"

    .line 602
    .line 603
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 604
    .line 605
    .line 606
    return-object v0

    .line 607
    :cond_b
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 608
    .line 609
    .line 610
    throw v4

    .line 611
    :cond_c
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 612
    .line 613
    .line 614
    throw v4

    .line 615
    :cond_d
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 616
    .line 617
    .line 618
    throw v4

    .line 619
    :cond_e
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 620
    .line 621
    .line 622
    throw v4

    .line 623
    :cond_f
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 624
    .line 625
    .line 626
    throw v4

    .line 627
    :cond_10
    invoke-static {v11}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 628
    .line 629
    .line 630
    throw v4

    .line 631
    :cond_11
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 632
    .line 633
    .line 634
    throw v4

    .line 635
    :cond_12
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 636
    .line 637
    .line 638
    throw v4

    .line 639
    :cond_13
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 640
    .line 641
    .line 642
    throw v4

    .line 643
    :cond_14
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 644
    .line 645
    .line 646
    throw v4

    .line 647
    :cond_15
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 648
    .line 649
    .line 650
    throw v4

    .line 651
    :cond_16
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 652
    .line 653
    .line 654
    throw v4

    .line 655
    :cond_17
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 656
    .line 657
    .line 658
    throw v4

    .line 659
    :cond_18
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 660
    .line 661
    .line 662
    throw v4

    .line 663
    :cond_19
    invoke-static {v11}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 664
    .line 665
    .line 666
    throw v4
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Y:Ljava/lang/Boolean;

    .line 5
    .line 6
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 19
    .line 20
    invoke-static {p0, v0}, Lcom/apple/android/music/player/f1;->g(Landroidx/fragment/app/t;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final onDestroyView()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const-string v2, "mBinding"

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    iget-object v0, v0, Lq8/w5;->g0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->z0()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, v0, Lq8/w5;->j0:Lcom/airbnb/epoxy/Carousel;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->z0()V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 26
    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    iget-object p0, p0, Lq8/w5;->k0:Lcom/airbnb/epoxy/EpoxyRecyclerView;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->z0()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v1

    .line 39
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v1

    .line 43
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v1
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/app/Activity;->isChangingConfigurations()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    sget-object v1, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->V:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;

    .line 27
    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    instance-of p2, p2, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 14
    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const-string v0, "null cannot be cast to non-null type com.apple.android.music.common.activity.PlayerActivity"

    .line 22
    .line 23
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast p2, Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 27
    .line 28
    invoke-virtual {p2}, Lcom/apple/android/music/common/activity/PlayerActivity;->d1()LN8/e;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    if-eqz p2, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->L:Lcom/apple/android/music/model/CollectionItemView;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    new-instance v2, LN8/s;

    .line 40
    .line 41
    invoke-direct {v2, p2, v0}, LN8/s;-><init>(LN8/e;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 42
    .line 43
    .line 44
    sget-object p2, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 45
    .line 46
    invoke-static {v2, v1}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const-string p0, "mItemToShare"

    .line 51
    .line 52
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v1

    .line 56
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Y:Ljava/lang/Boolean;

    .line 57
    .line 58
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    if-nez p2, :cond_4

    .line 65
    .line 66
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    if-eqz p2, :cond_2

    .line 71
    .line 72
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    if-eqz p2, :cond_2

    .line 77
    .line 78
    const v0, 0x7f05001c

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    if-nez p2, :cond_2

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->g1()Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    if-eqz p2, :cond_3

    .line 93
    .line 94
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    new-instance v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$r;

    .line 99
    .line 100
    invoke-direct {v0, p1, p0, p2, p1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$r;-><init>(Landroid/view/View;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;ILandroid/view/View;)V

    .line 101
    .line 102
    .line 103
    invoke-static {p1, v0}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->a0:Landroidx/lifecycle/MutableLiveData;

    .line 108
    .line 109
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    new-instance v0, LK/n1;

    .line 114
    .line 115
    const/4 v1, 0x4

    .line 116
    invoke-direct {v0, p0, v1}, LK/n1;-><init>(Ljava/lang/Object;I)V

    .line 117
    .line 118
    .line 119
    new-instance p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0;

    .line 120
    .line 121
    invoke-direct {p0, v0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1, p2, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 125
    .line 126
    .line 127
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    :cond_4
    :goto_1
    return-void
.end method
