.class public final LI2/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# instance fields
.field public final synthetic a:LM0/k;

.field public final synthetic b:LO6/a;

.field public final synthetic c:LE5/b;


# direct methods
.method public constructor <init>(LM0/k;LO6/a;LE5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI2/c;->a:LM0/k;

    .line 5
    .line 6
    iput-object p2, p0, LI2/c;->b:LO6/a;

    .line 7
    .line 8
    iput-object p3, p0, LI2/c;->c:LE5/b;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 0

    .line 1
    iget-object p0, p0, LI2/c;->a:LM0/k;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LM0/k;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lq8/qb;

    .line 8
    .line 9
    iget-object p0, p0, Lq8/pb;->h0:Lcom/apple/android/music/player/e1;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 14
    .line 15
    iput p2, p0, Lcom/apple/android/music/player/Y0;->b:I

    .line 16
    .line 17
    const/16 p1, 0x7a

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 20
    .line 21
    .line 22
    const/16 p1, 0x1c0

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 25
    .line 26
    .line 27
    const/16 p1, 0x7b

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 30
    .line 31
    .line 32
    const/16 p1, 0x1c1

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public final onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 1

    .line 1
    iget-object p0, p0, LI2/c;->b:LO6/a;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, LO6/a;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lq8/qb;

    .line 8
    .line 9
    iget-object p0, p0, Lq8/pb;->h0:Lcom/apple/android/music/player/e1;

    .line 10
    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/player/e1;->Y:Lcom/apple/android/music/player/fragment/Q;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/apple/android/music/player/fragment/Q;->onStartTrackingTouch(Landroid/widget/SeekBar;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    const/4 p1, 0x1

    .line 21
    iput-boolean p1, p0, Lcom/apple/android/music/player/e1;->X:Z

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 24
    .line 25
    iput-boolean p1, p0, Lcom/apple/android/music/player/Y0;->g:Z

    .line 26
    .line 27
    const/16 p1, 0x178

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method public final onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 7

    .line 1
    iget-object p0, p0, LI2/c;->c:LE5/b;

    .line 2
    .line 3
    if-eqz p0, :cond_2

    .line 4
    .line 5
    iget-object p0, p0, LE5/b;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lq8/qb;

    .line 8
    .line 9
    iget-object v0, p0, Lq8/pb;->h0:Lcom/apple/android/music/player/e1;

    .line 10
    .line 11
    iget-object v1, p0, Lq8/pb;->g0:Lcom/apple/android/music/player/Y0;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iget-object v2, v0, Lcom/apple/android/music/player/e1;->Y:Lcom/apple/android/music/player/fragment/Q;

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {v2, p1}, Lcom/apple/android/music/player/fragment/Q;->onStopTrackingTouch(Landroid/widget/SeekBar;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-boolean v2, v0, Lcom/apple/android/music/player/e1;->X:Z

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    const-string v2, "accessibility"

    .line 33
    .line 34
    invoke-virtual {p0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Landroid/view/accessibility/AccessibilityManager;

    .line 39
    .line 40
    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    invoke-static {}, Landroid/view/accessibility/AccessibilityEvent;->obtain()Landroid/view/accessibility/AccessibilityEvent;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    const/16 v4, 0x4000

    .line 51
    .line 52
    invoke-virtual {v3, v4}, Landroid/view/accessibility/AccessibilityEvent;->setEventType(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v3}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    new-instance v5, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    iget v6, v1, Lcom/apple/android/music/player/Y0;->b:I

    .line 65
    .line 66
    invoke-static {p0, v6}, LBj/a;->g(Landroid/content/Context;I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const v6, 0x7f140492

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    iget v1, v1, Lcom/apple/android/music/player/Y0;->c:I

    .line 84
    .line 85
    invoke-static {p0, v1}, LBj/a;->g(Landroid/content/Context;I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const v1, 0x7f14048f

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-interface {v4, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2, v3}, Landroid/view/accessibility/AccessibilityManager;->sendAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 110
    .line 111
    .line 112
    :cond_1
    const/4 p0, 0x0

    .line 113
    iput-boolean p0, v0, Lcom/apple/android/music/player/e1;->X:Z

    .line 114
    .line 115
    iget-object v1, v0, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 116
    .line 117
    iput-boolean p0, v1, Lcom/apple/android/music/player/Y0;->g:Z

    .line 118
    .line 119
    const/16 v2, 0x178

    .line 120
    .line 121
    invoke-virtual {v1, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    int-to-long v1, p1

    .line 129
    const-wide/16 v3, 0x3e8

    .line 130
    .line 131
    mul-long/2addr v1, v3

    .line 132
    invoke-virtual {v0, v1, v2, p0}, Lcom/apple/android/music/player/e1;->H0(JZ)V

    .line 133
    .line 134
    .line 135
    :cond_2
    return-void
.end method
