.class public Lcom/apple/android/music/room/n;
.super Lcom/apple/android/music/common/x;
.source "MusicApp"


# instance fields
.field public c:Z

.field public d:I

.field public e:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/x;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/room/n;->c:Z

    .line 6
    .line 7
    iput v0, p0, Lcom/apple/android/music/room/n;->d:I

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lcom/apple/android/music/room/n;->e:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public b(I)I
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/room/n;->d:I

    .line 2
    .line 3
    if-nez v0, :cond_6

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/apple/android/music/room/n;->e:Z

    .line 6
    .line 7
    iget-boolean v1, p0, Lcom/apple/android/music/room/n;->c:Z

    .line 8
    .line 9
    const v2, 0x7f0d0397

    .line 10
    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    if-eqz v1, :cond_5

    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x1

    .line 17
    if-eq p1, v0, :cond_3

    .line 18
    .line 19
    const/16 v0, 0x9

    .line 20
    .line 21
    if-eq p1, v0, :cond_2

    .line 22
    .line 23
    const/16 v0, 0x2a

    .line 24
    .line 25
    if-eq p1, v0, :cond_3

    .line 26
    .line 27
    const/16 v0, 0x24

    .line 28
    .line 29
    if-eq p1, v0, :cond_3

    .line 30
    .line 31
    const/16 v0, 0x25

    .line 32
    .line 33
    if-eq p1, v0, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const v2, 0x7f0d04cd

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const v2, 0x7f0d03e6

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    if-nez v1, :cond_4

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_4
    const v2, 0x7f0d073d

    .line 48
    .line 49
    .line 50
    :cond_5
    :goto_0
    iput v2, p0, Lcom/apple/android/music/room/n;->d:I

    .line 51
    .line 52
    :cond_6
    iget p0, p0, Lcom/apple/android/music/room/n;->d:I

    .line 53
    .line 54
    return p0
.end method

.method public final d(ILcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
