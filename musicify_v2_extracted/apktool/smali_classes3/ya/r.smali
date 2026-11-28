.class public final Lya/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/T0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lya/t;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lcom/apple/android/music/common/t0;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Lya/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Lya/r;->a:Lya/t;

    .line 5
    .line 6
    iput-object p2, p0, Lya/r;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p1, p0, Lya/r;->c:Lcom/apple/android/music/common/t0;

    .line 9
    .line 10
    iput-object p3, p0, Lya/r;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/music/T0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p2, p1

    .line 12
    :goto_0
    instance-of v0, p2, Lq8/cc;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/cc;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_c

    .line 20
    .line 21
    iget-object p2, p0, Lya/r;->a:Lya/t;

    .line 22
    .line 23
    invoke-virtual {p2, p3}, Lya/k;->b(I)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    iget-object p3, p1, Lq8/cc;->X:Lq8/ye;

    .line 28
    .line 29
    if-eqz p3, :cond_3

    .line 30
    .line 31
    iget-object v0, p3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 32
    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    move-object v6, v0

    .line 37
    goto :goto_2

    .line 38
    :cond_3
    :goto_1
    const-string v0, "getRoot(...)"

    .line 39
    .line 40
    iget-object v1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 41
    .line 42
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    move-object v6, v1

    .line 46
    :goto_2
    new-instance v0, LX8/m;

    .line 47
    .line 48
    iget-object v2, p0, Lya/r;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 49
    .line 50
    iget-object v1, p0, Lya/r;->c:Lcom/apple/android/music/common/t0;

    .line 51
    .line 52
    iget-object v4, p0, Lya/r;->d:Ljava/lang/String;

    .line 53
    .line 54
    invoke-direct {v0, v1, v2, v3, v4}, LX8/m;-><init>(Lcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v6, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 58
    .line 59
    .line 60
    new-instance v0, LX8/n;

    .line 61
    .line 62
    const/4 v5, 0x1

    .line 63
    invoke-direct/range {v0 .. v5}, LX8/n;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v6, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 67
    .line 68
    .line 69
    if-eqz p3, :cond_4

    .line 70
    .line 71
    iget-object p0, p3, Lq8/ye;->g0:Lcom/apple/android/music/common/SwipingTrackActionButton;

    .line 72
    .line 73
    if-nez p0, :cond_5

    .line 74
    .line 75
    :cond_4
    iget-object p0, p1, Lq8/cc;->i0:Lcom/apple/android/music/common/SwipingTrackActionButton;

    .line 76
    .line 77
    :cond_5
    if-eqz p0, :cond_6

    .line 78
    .line 79
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setMediaEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 80
    .line 81
    .line 82
    :cond_6
    if-eqz p3, :cond_7

    .line 83
    .line 84
    iget-object p0, p3, Lq8/ye;->c0:Landroid/widget/ImageView;

    .line 85
    .line 86
    if-nez p0, :cond_8

    .line 87
    .line 88
    :cond_7
    iget-object p0, p1, Lq8/cc;->d0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 89
    .line 90
    :cond_8
    if-eqz p0, :cond_9

    .line 91
    .line 92
    new-instance v0, Lya/p;

    .line 93
    .line 94
    invoke-direct {v0, v3, v1, v2}, Lya/p;-><init>(ILcom/apple/android/music/common/t0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 98
    .line 99
    .line 100
    :cond_9
    if-eqz p3, :cond_a

    .line 101
    .line 102
    iget-object p0, p3, Lq8/ye;->d0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 103
    .line 104
    if-nez p0, :cond_b

    .line 105
    .line 106
    :cond_a
    iget-object p0, p1, Lq8/cc;->f0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 107
    .line 108
    :cond_b
    if-eqz p0, :cond_c

    .line 109
    .line 110
    new-instance p1, Lya/q;

    .line 111
    .line 112
    invoke-direct {p1, p2, v2}, Lya/q;-><init>(Lya/t;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 116
    .line 117
    .line 118
    :cond_c
    return-void
.end method
