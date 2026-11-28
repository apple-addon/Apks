.class public final synthetic LSb/q5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LSb/i5;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(LSb/i5;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/q5;->a:LSb/i5;

    .line 5
    .line 6
    iput-object p2, p0, LSb/q5;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-boolean p3, p0, LSb/q5;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, LSb/q5;->a:LSb/i5;

    .line 2
    .line 3
    iget-object v1, p0, LSb/q5;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    iget-boolean p0, p0, LSb/q5;->c:Z

    .line 6
    .line 7
    check-cast p1, Lz0/S;

    .line 8
    .line 9
    const-string v2, "$this$DisposableEffect"

    .line 10
    .line 11
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v2, v0, LSb/i5;->e:Lz0/C0;

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iput-boolean p0, v0, LSb/i5;->n:Z

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    if-eqz p0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const-wide/16 v2, 0x0

    .line 37
    .line 38
    :goto_0
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    iget-object v4, v0, LSb/i5;->d:Lz0/C0;

    .line 43
    .line 44
    invoke-virtual {v4, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iput-wide v2, v0, LSb/i5;->h:J

    .line 48
    .line 49
    const/high16 p0, -0x40800000    # -1.0f

    .line 50
    .line 51
    invoke-virtual {v0, p0}, LSb/i5;->m(F)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, LSb/i5;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    if-eqz p0, :cond_1

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 67
    .line 68
    .line 69
    :cond_1
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    if-eqz p0, :cond_2

    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 76
    .line 77
    .line 78
    :cond_2
    iget-object p0, v0, LSb/i5;->a:Lz0/A0;

    .line 79
    .line 80
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 81
    .line 82
    .line 83
    if-eq v1, p1, :cond_4

    .line 84
    .line 85
    iget-object p0, v0, LSb/i5;->l:LNj/J0;

    .line 86
    .line 87
    if-eqz p0, :cond_3

    .line 88
    .line 89
    const/4 p1, 0x0

    .line 90
    invoke-virtual {p0, p1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 91
    .line 92
    .line 93
    :cond_3
    invoke-virtual {v0}, LSb/i5;->j()V

    .line 94
    .line 95
    .line 96
    :cond_4
    new-instance p0, LSb/s5;

    .line 97
    .line 98
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 99
    .line 100
    .line 101
    return-object p0
.end method
