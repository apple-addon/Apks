.class public final Lcom/apple/android/music/player/fragment/m$k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/m;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/m;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m$k;->a:Lcom/apple/android/music/player/fragment/m;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m$k;->a:Lcom/apple/android/music/player/fragment/m;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/m;->r1(Landroid/os/Message;)Landroid/util/SparseArray;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget v2, p1, Landroid/os/Message;->what:I

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/lang/Runnable;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 21
    .line 22
    .line 23
    return v1

    .line 24
    :cond_0
    iget p1, p1, Landroid/os/Message;->what:I

    .line 25
    .line 26
    const v0, 0x7f0a01ef

    .line 27
    .line 28
    .line 29
    if-eq p1, v0, :cond_4

    .line 30
    .line 31
    const v0, 0x7f0a077c

    .line 32
    .line 33
    .line 34
    if-eq p1, v0, :cond_2

    .line 35
    .line 36
    const v0, 0x7f0a0a47

    .line 37
    .line 38
    .line 39
    if-eq p1, v0, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->G1()V

    .line 43
    .line 44
    .line 45
    return v1

    .line 46
    :cond_2
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    invoke-virtual {p1}, LJ4/B;->isPlaying()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_3

    .line 57
    .line 58
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    sget-object v2, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 67
    .line 68
    invoke-virtual {p1, v2}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_3

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->K1()V

    .line 75
    .line 76
    .line 77
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 78
    .line 79
    const-wide/16 v2, 0x3e8

    .line 80
    .line 81
    invoke-virtual {p0, v0, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 82
    .line 83
    .line 84
    return v1

    .line 85
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 86
    return p0

    .line 87
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->t1()Lcom/apple/android/music/common/views/CustomTextView;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->s1()Lcom/apple/android/music/common/views/CustomTextView;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/CustomTextView;->h()Z

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    if-eqz v2, :cond_5

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/CustomTextView;->j()Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_6

    .line 106
    .line 107
    :cond_5
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/CustomTextView;->h()Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-eqz p1, :cond_7

    .line 112
    .line 113
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/CustomTextView;->j()Z

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    if-eqz p1, :cond_6

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_6
    return v1

    .line 121
    :cond_7
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->H1()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->G1()V

    .line 125
    .line 126
    .line 127
    return v1
.end method
