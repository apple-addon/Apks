.class public final Lcom/apple/android/music/player/fragment/k;
.super Landroidx/databinding/h$a;
.source "MusicApp"


# instance fields
.field public final synthetic a:Landroid/widget/ImageView;

.field public final synthetic b:Landroid/widget/ImageView;

.field public final synthetic c:Landroid/view/View;

.field public final synthetic d:Lcom/apple/android/music/player/fragment/m;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/m;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/k;->d:Lcom/apple/android/music/player/fragment/m;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/k;->a:Landroid/widget/ImageView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/k;->b:Landroid/widget/ImageView;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player/fragment/k;->c:Landroid/view/View;

    .line 8
    .line 9
    invoke-direct {p0}, Landroidx/databinding/h$a;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(ILandroidx/databinding/h;)V
    .locals 3

    .line 1
    const/16 p2, 0x24

    .line 2
    .line 3
    if-eq p1, p2, :cond_0

    .line 4
    .line 5
    const/16 p2, 0x148

    .line 6
    .line 7
    if-eq p1, p2, :cond_0

    .line 8
    .line 9
    const/16 p2, 0x149

    .line 10
    .line 11
    if-eq p1, p2, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/k;->d:Lcom/apple/android/music/player/fragment/m;

    .line 15
    .line 16
    iget-object p2, p1, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 17
    .line 18
    iget-boolean v0, p2, Lcom/apple/android/music/player/Y0;->M:Z

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/k;->a:Landroid/widget/ImageView;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/k;->c:Landroid/view/View;

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/k;->b:Landroid/widget/ImageView;

    .line 25
    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    iget-boolean v0, p2, Lcom/apple/android/music/player/Y0;->x:Z

    .line 29
    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    iget p2, p2, Lcom/apple/android/music/player/Y0;->H:I

    .line 33
    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 p1, 0x4

    .line 38
    invoke-virtual {p0, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    const p0, 0x7f080810

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    :goto_0
    const p2, 0x7f080811

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 55
    .line 56
    .line 57
    const/4 p2, 0x0

    .line 58
    invoke-virtual {p0, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, p2}, Landroid/view/View;->setVisibility(I)V

    .line 62
    .line 63
    .line 64
    iget-object p1, p1, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 65
    .line 66
    iget-boolean p2, p1, Lcom/apple/android/music/player/Y0;->M:Z

    .line 67
    .line 68
    if-eqz p2, :cond_3

    .line 69
    .line 70
    const p1, 0x7f0805f0

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    iget-boolean p2, p1, Lcom/apple/android/music/player/Y0;->x:Z

    .line 78
    .line 79
    const v0, 0x7f08061e

    .line 80
    .line 81
    .line 82
    if-eqz p2, :cond_4

    .line 83
    .line 84
    iget v1, p1, Lcom/apple/android/music/player/Y0;->H:I

    .line 85
    .line 86
    if-nez v1, :cond_4

    .line 87
    .line 88
    invoke-virtual {p0, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :cond_4
    const v1, 0x7f08061b

    .line 93
    .line 94
    .line 95
    if-nez p2, :cond_6

    .line 96
    .line 97
    iget p1, p1, Lcom/apple/android/music/player/Y0;->H:I

    .line 98
    .line 99
    const/4 p2, 0x2

    .line 100
    if-ne p1, p2, :cond_5

    .line 101
    .line 102
    const v1, 0x7f080619

    .line 103
    .line 104
    .line 105
    :cond_5
    invoke-virtual {p0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_6
    iget p1, p1, Lcom/apple/android/music/player/Y0;->H:I

    .line 110
    .line 111
    const/4 p2, 0x1

    .line 112
    if-ne p1, p2, :cond_7

    .line 113
    .line 114
    move v0, v1

    .line 115
    :cond_7
    invoke-virtual {p0, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 116
    .line 117
    .line 118
    return-void
.end method
