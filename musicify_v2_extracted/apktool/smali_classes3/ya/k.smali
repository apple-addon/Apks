.class public Lya/k;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LXa/b;

.field public final b:Landroidx/lifecycle/C;

.field public final c:Lq8/W2;

.field public final d:Ljava/util/LinkedHashMap;

.field public final e:Lya/k$a;

.field public f:Lcom/apple/android/music/player/a;

.field public g:Ljava/lang/String;

.field public h:Z

.field public i:I


# direct methods
.method public constructor <init>(LXa/b;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/k;->a:LXa/b;

    .line 5
    .line 6
    iput-object p2, p0, Lya/k;->b:Landroidx/lifecycle/C;

    .line 7
    .line 8
    new-instance p1, Lq8/W2;

    .line 9
    .line 10
    invoke-direct {p1}, Lq8/W2;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lya/k;->c:Lq8/W2;

    .line 14
    .line 15
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 16
    .line 17
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lya/k;->d:Ljava/util/LinkedHashMap;

    .line 21
    .line 22
    new-instance p1, Lya/k$a;

    .line 23
    .line 24
    invoke-direct {p1, p0}, Lya/k$a;-><init>(Lya/k;)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lya/k;->e:Lya/k$a;

    .line 28
    .line 29
    sget-object p1, Lcom/apple/android/music/player/a;->g:Lcom/apple/android/music/player/a;

    .line 30
    .line 31
    iput-object p1, p0, Lya/k;->f:Lcom/apple/android/music/player/a;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 4

    .line 1
    iget-object p0, p0, Lya/k;->d:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v1, v0

    .line 12
    :goto_0
    invoke-virtual {p0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    :cond_1
    check-cast v1, Ljava/lang/Number;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move-object v3, v0

    .line 43
    :goto_1
    invoke-interface {p0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    :cond_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    const-string p1, "entity: "

    .line 55
    .line 56
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string p1, "-"

    .line 63
    .line 64
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0
.end method

.method public final b(I)I
    .locals 0

    .line 1
    iget p0, p0, Lya/k;->i:I

    .line 2
    .line 3
    sub-int/2addr p1, p0

    .line 4
    if-gez p1, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return p0

    .line 8
    :cond_0
    return p1
.end method
