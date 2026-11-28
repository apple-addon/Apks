.class public final Lcom/apple/android/music/player/d1;
.super LN8/d;
.source "MusicApp"


# instance fields
.field public final synthetic d:Lq8/X2;

.field public final synthetic e:Lcom/apple/android/music/player/e1;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/e1;Lq8/X2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/d1;->e:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/d1;->d:Lq8/X2;

    .line 4
    .line 5
    invoke-direct {p0}, LN8/d;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c()Ljava/util/ArrayList;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/d1;->f()Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final f()Ljava/util/ArrayList;
    .locals 6

    .line 1
    invoke-super {p0}, LN8/d;->f()Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v2, Ljava/util/ArrayList;

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 17
    .line 18
    invoke-virtual {v3}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->getTargetName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    iget-object v4, p0, Lcom/apple/android/music/player/d1;->e:Lcom/apple/android/music/player/e1;

    .line 23
    .line 24
    invoke-virtual {v4}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    iget-object p0, p0, Lcom/apple/android/music/player/d1;->d:Lq8/X2;

    .line 29
    .line 30
    iget p0, p0, Lq8/X2;->c0:I

    .line 31
    .line 32
    invoke-virtual {v4, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    new-instance v4, LN8/c;

    .line 37
    .line 38
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance v5, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v5, "AudioQualityDisclosure"

    .line 47
    .line 48
    iput-object v5, v4, LN8/c;->a:Ljava/lang/String;

    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    iput v5, v4, LN8/c;->b:I

    .line 52
    .line 53
    iput-object v3, v4, LN8/c;->c:Ljava/lang/String;

    .line 54
    .line 55
    const/4 v3, 0x0

    .line 56
    iput-object v3, v4, LN8/c;->d:Ljava/lang/String;

    .line 57
    .line 58
    iput v5, v4, LN8/c;->e:I

    .line 59
    .line 60
    iput-object v1, v4, LN8/c;->f:Ljava/util/List;

    .line 61
    .line 62
    iput-object v3, v4, LN8/c;->g:Ljava/lang/Integer;

    .line 63
    .line 64
    iput-object v3, v4, LN8/c;->i:Ljava/util/Map;

    .line 65
    .line 66
    iput-object v3, v4, LN8/c;->j:Ljava/util/Map;

    .line 67
    .line 68
    iput-object p0, v4, LN8/c;->n:Ljava/lang/String;

    .line 69
    .line 70
    iput-object v3, v4, LN8/c;->o:Ljava/lang/String;

    .line 71
    .line 72
    iput-object v2, v4, LN8/c;->k:Ljava/util/List;

    .line 73
    .line 74
    iput-object v3, v4, LN8/c;->p:Ljava/lang/String;

    .line 75
    .line 76
    iput-object v3, v4, LN8/c;->q:Ljava/lang/String;

    .line 77
    .line 78
    iput-boolean v5, v4, LN8/c;->r:Z

    .line 79
    .line 80
    iput-boolean v5, v4, LN8/c;->s:Z

    .line 81
    .line 82
    iput-object v3, v4, LN8/c;->l:LN8/c$d;

    .line 83
    .line 84
    iput-object v3, v4, LN8/c;->m:Ljava/lang/String;

    .line 85
    .line 86
    iput-object v3, v4, LN8/c;->h:Ljava/lang/String;

    .line 87
    .line 88
    iput-object v3, v4, LN8/c;->t:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v0, v5, v4}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    return-object v0
.end method
