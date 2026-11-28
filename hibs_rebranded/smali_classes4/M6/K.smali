.class public LM6/K;
.super LM6/t1;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Lt5/l$b;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ValidFragment"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/K$a;
    }
.end annotation


# static fields
.field public static final l:Ljava/lang/String; = "CircularPlayBarFragment"


# instance fields
.field public b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

.field public c:Landroid/widget/ImageButton;

.field public d:Landroid/widget/ImageButton;

.field public e:Landroid/widget/ImageButton;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/TextView;

.field public i:Ljava/lang/String;

.field public j:Lt5/l;

.field public k:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LM6/t1;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "00:00"

    .line 5
    .line 6
    iput-object v0, p0, LM6/K;->i:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    iput-object v0, p0, LM6/K;->k:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic A1(LM6/K;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/K;->X1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(LM6/K;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/K;->T1(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C1(LM6/K;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/K;->W1(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E1(LM6/K;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/K;->U1(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F1(LM6/K;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/K;->Q1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G1(LM6/K;)Lt5/l;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/K;->j:Lt5/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H1(LM6/K;)Lcom/auraudio/music/ui/widgets/CircularSeekBar3;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 2
    .line 3
    return-object p0
.end method

.method private initUI(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a03e4

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ImageButton;

    .line 9
    .line 10
    iput-object v0, p0, LM6/K;->c:Landroid/widget/ImageButton;

    .line 11
    .line 12
    const v1, 0x7f130122

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    const v0, 0x7f0a03e2

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroid/widget/ImageButton;

    .line 30
    .line 31
    iput-object v0, p0, LM6/K;->d:Landroid/widget/ImageButton;

    .line 32
    .line 33
    const v1, 0x7f13011f

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    const v0, 0x7f0a03e3

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Landroid/widget/ImageButton;

    .line 51
    .line 52
    iput-object v0, p0, LM6/K;->e:Landroid/widget/ImageButton;

    .line 53
    .line 54
    const v1, 0x7f130120

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 62
    .line 63
    .line 64
    const v0, 0x7f0a090f

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Landroid/widget/TextView;

    .line 72
    .line 73
    iput-object v0, p0, LM6/K;->f:Landroid/widget/TextView;

    .line 74
    .line 75
    const v0, 0x7f0a0910

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Landroid/widget/TextView;

    .line 83
    .line 84
    iput-object v0, p0, LM6/K;->g:Landroid/widget/TextView;

    .line 85
    .line 86
    const v0, 0x7f0a06b6

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 94
    .line 95
    iput-object v0, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 96
    .line 97
    const/4 v1, 0x1

    .line 98
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setStart(Z)V

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 102
    .line 103
    const/16 v1, 0x3e8

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setMax(I)V

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 109
    .line 110
    const/4 v1, 0x2

    .line 111
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 112
    .line 113
    .line 114
    const v0, 0x7f0a094d

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    check-cast p1, Landroid/widget/TextView;

    .line 122
    .line 123
    iput-object p1, p0, LM6/K;->h:Landroid/widget/TextView;

    .line 124
    .line 125
    invoke-virtual {p0}, LM6/K;->U()V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method public static synthetic t1(LM6/K;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/K;->S1(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u1(LM6/K;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/K;->a2(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w1(LM6/K;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/K;->Z1(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x1(LM6/K;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/K;->O1(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y1(LM6/K;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/K;->V1(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(LM6/K;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/K;->P1(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public D1()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public final M1(Ljava/lang/String;)I
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    const-string v0, "black"

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-string v0, "green"

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const p1, 0x7f0600d4

    .line 25
    .line 26
    .line 27
    return p1

    .line 28
    :cond_1
    const-string v0, "miku"

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    const p1, 0x7f060354

    .line 37
    .line 38
    .line 39
    return p1

    .line 40
    :cond_2
    const p1, 0x7f060414

    .line 41
    .line 42
    .line 43
    return p1

    .line 44
    :cond_3
    :goto_0
    const p1, 0x7f060393

    .line 45
    .line 46
    .line 47
    return p1
.end method

.method public N(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 5

    .line 1
    new-instance v0, Ljava/math/BigInteger;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentAudioDuration()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string p1, ""

    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-direct {v0, v1}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Ljava/math/BigInteger;

    .line 28
    .line 29
    new-instance v2, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-direct {v1, p2}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    new-instance p2, Ljava/math/BigInteger;

    .line 48
    .line 49
    new-instance v2, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/math/BigInteger;->multiply(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-direct {p2, v0}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    new-instance v0, Ljava/math/BigInteger;

    .line 72
    .line 73
    new-instance v1, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    new-instance v2, Ljava/math/BigInteger;

    .line 79
    .line 80
    new-instance v3, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    iget-object v4, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 86
    .line 87
    invoke-virtual {v4}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->getMax()I

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-direct {v2, v3}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p2, v2}, Ljava/math/BigInteger;->divide(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-direct {v0, p1}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v0}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(Ljava/math/BigInteger;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p0, p1}, LM6/K;->R(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method public final N1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/K;->e:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM6/K;->d:Landroid/widget/ImageButton;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LM6/K;->c:Landroid/widget/ImageButton;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 17
    .line 18
    new-instance v1, LM6/K$a;

    .line 19
    .line 20
    invoke-direct {v1, p0}, LM6/K$a;-><init>(LM6/K;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setOnSeekBarChangeListener(Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public O(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LM6/E;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, LM6/E;-><init>(LM6/K;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final synthetic O1(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setStart(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public P(I)V
    .locals 1

    .line 1
    new-instance v0, LM6/D;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LM6/D;-><init>(LM6/K;I)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic P1(Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LM6/K;->e:Landroid/widget/ImageButton;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const p1, 0x7f0804af

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const p1, 0x7f0804b1

    .line 14
    .line 15
    .line 16
    :goto_0
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final synthetic Q1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/K;->f:Landroid/widget/TextView;

    .line 2
    .line 3
    iget-object v1, p0, LM6/K;->i:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LM6/K;->g:Landroid/widget/TextView;

    .line 9
    .line 10
    iget-object v1, p0, LM6/K;->i:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setStart(Z)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setProgress(I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public R(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, LM6/J;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, LM6/J;-><init>(LM6/K;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public R0(I)V
    .locals 1

    .line 1
    new-instance v0, LM6/I;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LM6/I;-><init>(LM6/K;I)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public S(I)V
    .locals 1

    .line 1
    new-instance v0, LM6/A;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LM6/A;-><init>(LM6/K;I)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic S1(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LM6/K;->e:Landroid/widget/ImageButton;

    .line 4
    .line 5
    const v0, 0x7f080452

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p1, p0, LM6/K;->e:Landroid/widget/ImageButton;

    .line 13
    .line 14
    const v0, 0x7f080454

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method public final synthetic T1(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setMax(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public U()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, LM6/K;->h:Landroid/widget/TextView;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    new-instance v0, LM6/z;

    .line 16
    .line 17
    invoke-direct {v0, p0}, LM6/z;-><init>(LM6/K;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void

    .line 24
    :cond_1
    iget-object v1, p0, LM6/K;->h:Landroid/widget/TextView;

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    new-instance v1, LM6/B;

    .line 29
    .line 30
    invoke-direct {v1, p0, v0}, LM6/B;-><init>(LM6/K;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    return-void
.end method

.method public final synthetic U1(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->getMax()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->getMax()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-gt p1, v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setProgress(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public V0()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final synthetic V1(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/K;->f:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic W1(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/K;->g:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public X0(Z)V
    .locals 0

    .line 1
    new-instance p1, LM6/H;

    .line 2
    .line 3
    invoke-direct {p1, p0}, LM6/H;-><init>(LM6/K;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final synthetic X1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/K;->h:Landroid/widget/TextView;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Y1(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/K;->c2(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic Z1(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 5

    .line 1
    iget-object v0, p0, LM6/K;->h:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    add-int/2addr v1, v2

    .line 9
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 v3, 0x2

    .line 22
    new-array v3, v3, [Ljava/lang/Object;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    aput-object v1, v3, v4

    .line 26
    .line 27
    aput-object p1, v3, v2

    .line 28
    .line 29
    const-string p1, "%d/%d"

    .line 30
    .line 31
    invoke-static {p1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final synthetic a2(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setProgress(I)V

    .line 4
    .line 5
    .line 6
    const/16 v0, 0x3e8

    .line 7
    .line 8
    if-le p1, v0, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setProgress(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public b1()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0, v0}, LM6/K;->c2(Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public b2(Lt5/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/K;->j:Lt5/l;

    .line 2
    .line 3
    return-void
.end method

.method public c2(Z)V
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, LM6/C;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LM6/C;-><init>(LM6/K;Z)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catch_0
    move-exception p1

    .line 11
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public e0(Z)V
    .locals 1

    .line 1
    new-instance v0, LM6/F;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LM6/F;-><init>(LM6/K;Z)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final e2()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, Lcom/auraudio/music/skinloader/a;->D(Landroid/content/Context;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, LM6/K;->k:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_1

    .line 43
    .line 44
    iget-object v1, p0, LM6/K;->k:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    :cond_1
    iput-object v0, p0, LM6/K;->k:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {v1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-nez v1, :cond_2

    .line 63
    .line 64
    iget-object v1, p0, LM6/K;->b:Lcom/auraudio/music/ui/widgets/CircularSeekBar3;

    .line 65
    .line 66
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {p0, v0}, LM6/K;->M1(Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    invoke-virtual {v2, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/widgets/CircularSeekBar3;->setCircleProgressColor(I)V

    .line 83
    .line 84
    .line 85
    :cond_2
    :goto_0
    return-void
.end method

.method public isMmqMusic(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public onAttach(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :pswitch_0
    iget-object p1, p0, LM6/K;->j:Lt5/l;

    .line 10
    .line 11
    invoke-interface {p1}, Lt5/k;->onClickPrevSongButton()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :pswitch_1
    iget-object p1, p0, LM6/K;->j:Lt5/l;

    .line 16
    .line 17
    invoke-interface {p1}, Lt5/k;->onClickPlayButton()V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :pswitch_2
    iget-object p1, p0, LM6/K;->j:Lt5/l;

    .line 22
    .line 23
    invoke-interface {p1}, Lt5/k;->onClickNextSongButton()V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void

    .line 27
    :pswitch_data_0
    .packed-switch 0x7f0a03e2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->setRetainInstance(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const p3, 0x7f0d0306

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, LM6/K;->initUI(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, LM6/K;->N1()V

    .line 13
    .line 14
    .line 15
    return-object p1
.end method

.method public onDetach()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDetach()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, LM6/K;->e2()V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public onMmqUIUpdateForMeta(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onMmqUIUpdateForPathWhenCurrentMusicNotPlaying()V
    .locals 0

    .line 1
    return-void
.end method

.method public onPrerefreshPlayButton(Ln5/g;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    :try_start_0
    iget-boolean p1, p1, Ln5/g;->a:Z

    .line 2
    .line 3
    xor-int/lit8 p1, p1, 0x1

    .line 4
    .line 5
    new-instance v0, LM6/G;

    .line 6
    .line 7
    invoke-direct {v0, p0, p1}, LM6/G;-><init>(LM6/K;Z)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catch_0
    move-exception p1

    .line 15
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LM6/K;->b1()V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p0, v0}, LM6/t1;->K(Z)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/tools/N6AudioplayTool;->get()Lcom/auraudio/music/tools/N6AudioplayTool;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/tools/N6AudioplayTool;->getDurationTimeString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0, v0}, LM6/K;->O(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, LM6/K;->U()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onSampleRateUpdate(ZFLjava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public p0(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public x0()V
    .locals 0

    .line 1
    return-void
.end method
