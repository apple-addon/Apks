.class public final synthetic Ls8/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ls8/j$b;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Ljava/lang/String;Ls8/j$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/h;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/h;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Ls8/h;->c:Ls8/j$b;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/mediaservices/utils/b;

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->a()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "get(...)"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 21
    .line 22
    sget-object v0, Ls8/j;->a:Ls8/j;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 34
    .line 35
    .line 36
    instance-of v0, p1, Lcom/apple/android/music/model/PlaybackItem;

    .line 37
    .line 38
    iget-object v1, p0, Ls8/h;->c:Ls8/j$b;

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    move-object v0, p1

    .line 43
    check-cast v0, Lcom/apple/android/music/model/PlaybackItem;

    .line 44
    .line 45
    iget-object v2, p0, Ls8/h;->a:Landroid/content/Context;

    .line 46
    .line 47
    iget-object p0, p0, Ls8/h;->b:Ljava/lang/String;

    .line 48
    .line 49
    const/4 v3, 0x1

    .line 50
    invoke-static {v2, v0, v3, p0}, Lcom/apple/android/music/download/a;->c(Landroid/content/Context;Lcom/apple/android/music/model/PlaybackItem;ZLjava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-eqz p0, :cond_1

    .line 55
    .line 56
    sget-object p0, Lt8/e;->b:Lt8/e$a;

    .line 57
    .line 58
    invoke-virtual {p0}, Lt8/e$a;->a()Lt8/e;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-interface {v0}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 63
    .line 64
    .line 65
    move-result-wide v2

    .line 66
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p0, v0}, Lt8/e;->d(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    sget-object p0, Ln9/d;->d:Ln9/d;

    .line 74
    .line 75
    if-nez p0, :cond_0

    .line 76
    .line 77
    new-instance p0, Ln9/d;

    .line 78
    .line 79
    invoke-direct {p0}, Ln9/d;-><init>()V

    .line 80
    .line 81
    .line 82
    sput-object p0, Ln9/d;->d:Ln9/d;

    .line 83
    .line 84
    :cond_0
    sget-object p0, Ln9/d;->d:Ln9/d;

    .line 85
    .line 86
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-static {p1}, Ln9/d;->a(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v1}, Ls8/j$b;->a()V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_1
    invoke-interface {v1}, Ls8/j$b;->b()V

    .line 97
    .line 98
    .line 99
    :cond_2
    return-void
.end method
