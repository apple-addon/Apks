.class public final Lcom/apple/android/music/metrics/b$a;
.super LN8/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/metrics/b;->R(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/metrics/b$a;->d:Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {p0}, LN8/d;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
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
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelfItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 17
    .line 18
    invoke-virtual {v3}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->getTargetName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    new-instance v4, LN8/c;

    .line 23
    .line 24
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v5, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/metrics/b$a;->d:Ljava/lang/String;

    .line 33
    .line 34
    iput-object p0, v4, LN8/c;->a:Ljava/lang/String;

    .line 35
    .line 36
    const/4 p0, 0x0

    .line 37
    iput p0, v4, LN8/c;->b:I

    .line 38
    .line 39
    iput-object v3, v4, LN8/c;->c:Ljava/lang/String;

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    iput-object v3, v4, LN8/c;->d:Ljava/lang/String;

    .line 43
    .line 44
    iput p0, v4, LN8/c;->e:I

    .line 45
    .line 46
    iput-object v1, v4, LN8/c;->f:Ljava/util/List;

    .line 47
    .line 48
    iput-object v3, v4, LN8/c;->g:Ljava/lang/Integer;

    .line 49
    .line 50
    iput-object v3, v4, LN8/c;->i:Ljava/util/Map;

    .line 51
    .line 52
    iput-object v3, v4, LN8/c;->j:Ljava/util/Map;

    .line 53
    .line 54
    iput-object v3, v4, LN8/c;->n:Ljava/lang/String;

    .line 55
    .line 56
    iput-object v3, v4, LN8/c;->o:Ljava/lang/String;

    .line 57
    .line 58
    iput-object v2, v4, LN8/c;->k:Ljava/util/List;

    .line 59
    .line 60
    iput-object v3, v4, LN8/c;->p:Ljava/lang/String;

    .line 61
    .line 62
    iput-object v3, v4, LN8/c;->q:Ljava/lang/String;

    .line 63
    .line 64
    iput-boolean p0, v4, LN8/c;->r:Z

    .line 65
    .line 66
    iput-boolean p0, v4, LN8/c;->s:Z

    .line 67
    .line 68
    iput-object v3, v4, LN8/c;->l:LN8/c$d;

    .line 69
    .line 70
    iput-object v3, v4, LN8/c;->m:Ljava/lang/String;

    .line 71
    .line 72
    iput-object v3, v4, LN8/c;->h:Ljava/lang/String;

    .line 73
    .line 74
    iput-object v3, v4, LN8/c;->t:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v0, p0, v4}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    return-object v0
.end method
