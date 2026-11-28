.class public final Lk7/f;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/lang/String;

.field public static final b:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

.field public static final c:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f140b30

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, LGj/n;

    .line 18
    .line 19
    const-string v2, "\\s+"

    .line 20
    .line 21
    invoke-direct {v1, v2}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {v1, v2, v0}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    move-object v1, v0

    .line 30
    check-cast v1, Ljava/lang/Iterable;

    .line 31
    .line 32
    new-instance v5, Lcom/apple/android/music/player2/A0;

    .line 33
    .line 34
    const/4 v0, 0x6

    .line 35
    invoke-direct {v5, v0}, Lcom/apple/android/music/player2/A0;-><init>(I)V

    .line 36
    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    const/4 v4, 0x0

    .line 40
    const-string v2, ""

    .line 41
    .line 42
    const/16 v6, 0x1e

    .line 43
    .line 44
    invoke-static/range {v1 .. v6}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sput-object v0, Lk7/f;->a:Ljava/lang/String;

    .line 49
    .line 50
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 51
    .line 52
    sput-object v0, Lk7/f;->b:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 53
    .line 54
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 55
    .line 56
    sput-object v0, Lk7/f;->c:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 57
    .line 58
    return-void
.end method

.method public static a()LN8/c;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    .line 11
    .line 12
    sget-object v2, Lk7/f;->b:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 13
    .line 14
    invoke-virtual {v2}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->getTargetName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    new-instance v3, LN8/c;

    .line 19
    .line 20
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v4, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v4, "OpenInAppleClassical"

    .line 29
    .line 30
    iput-object v4, v3, LN8/c;->a:Ljava/lang/String;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    iput v4, v3, LN8/c;->b:I

    .line 34
    .line 35
    iput-object v2, v3, LN8/c;->c:Ljava/lang/String;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    iput-object v2, v3, LN8/c;->d:Ljava/lang/String;

    .line 39
    .line 40
    iput v4, v3, LN8/c;->e:I

    .line 41
    .line 42
    iput-object v0, v3, LN8/c;->f:Ljava/util/List;

    .line 43
    .line 44
    iput-object v2, v3, LN8/c;->g:Ljava/lang/Integer;

    .line 45
    .line 46
    iput-object v2, v3, LN8/c;->i:Ljava/util/Map;

    .line 47
    .line 48
    iput-object v2, v3, LN8/c;->j:Ljava/util/Map;

    .line 49
    .line 50
    iput-object v2, v3, LN8/c;->n:Ljava/lang/String;

    .line 51
    .line 52
    iput-object v2, v3, LN8/c;->o:Ljava/lang/String;

    .line 53
    .line 54
    iput-object v1, v3, LN8/c;->k:Ljava/util/List;

    .line 55
    .line 56
    iput-object v2, v3, LN8/c;->p:Ljava/lang/String;

    .line 57
    .line 58
    iput-object v2, v3, LN8/c;->q:Ljava/lang/String;

    .line 59
    .line 60
    iput-boolean v4, v3, LN8/c;->r:Z

    .line 61
    .line 62
    iput-boolean v4, v3, LN8/c;->s:Z

    .line 63
    .line 64
    iput-object v2, v3, LN8/c;->l:LN8/c$d;

    .line 65
    .line 66
    iput-object v2, v3, LN8/c;->m:Ljava/lang/String;

    .line 67
    .line 68
    iput-object v2, v3, LN8/c;->h:Ljava/lang/String;

    .line 69
    .line 70
    iput-object v2, v3, LN8/c;->t:Ljava/lang/String;

    .line 71
    .line 72
    return-object v3
.end method
