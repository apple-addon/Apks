.class public final Li9/b;
.super Lcom/apple/android/music/common/x;
.source "MusicApp"


# instance fields
.field public c:I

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
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Li9/b;->c:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Li9/b;->e:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x11

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 16
    .line 17
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const v2, 0x7f1406df

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    const p0, 0x7f0d03e8

    .line 35
    .line 36
    .line 37
    return p0

    .line 38
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    invoke-virtual {p0, p1}, Li9/b;->b(I)I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    return p0

    .line 47
    :cond_1
    iget p0, p0, Lcom/apple/android/music/common/x;->a:I

    .line 48
    .line 49
    return p0
.end method

.method public final b(I)I
    .locals 2

    .line 1
    if-eqz p1, :cond_d

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_c

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p1, v0, :cond_b

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p1, v0, :cond_c

    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    if-eq p1, v0, :cond_9

    .line 14
    .line 15
    const/4 v0, 0x6

    .line 16
    if-eq p1, v0, :cond_8

    .line 17
    .line 18
    const/4 v0, 0x7

    .line 19
    if-eq p1, v0, :cond_7

    .line 20
    .line 21
    const/16 v0, 0x8

    .line 22
    .line 23
    if-eq p1, v0, :cond_6

    .line 24
    .line 25
    const/16 v0, 0x11

    .line 26
    .line 27
    const/4 v1, -0x1

    .line 28
    if-eq p1, v0, :cond_4

    .line 29
    .line 30
    const/16 v0, 0x1e

    .line 31
    .line 32
    if-eq p1, v0, :cond_3

    .line 33
    .line 34
    const/16 v0, 0x24

    .line 35
    .line 36
    if-eq p1, v0, :cond_c

    .line 37
    .line 38
    const/16 v0, 0x27

    .line 39
    .line 40
    if-eq p1, v0, :cond_2

    .line 41
    .line 42
    const/16 v0, 0x2b

    .line 43
    .line 44
    if-eq p1, v0, :cond_a

    .line 45
    .line 46
    const/16 v0, 0x2f

    .line 47
    .line 48
    if-eq p1, v0, :cond_1

    .line 49
    .line 50
    const/16 v0, 0x1a

    .line 51
    .line 52
    if-eq p1, v0, :cond_c

    .line 53
    .line 54
    const/16 v0, 0x1b

    .line 55
    .line 56
    if-eq p1, v0, :cond_0

    .line 57
    .line 58
    iget p0, p0, Lcom/apple/android/music/common/x;->a:I

    .line 59
    .line 60
    return p0

    .line 61
    :cond_0
    const p0, 0x7f0d043f

    .line 62
    .line 63
    .line 64
    return p0

    .line 65
    :cond_1
    const p0, 0x7f0d03fb

    .line 66
    .line 67
    .line 68
    return p0

    .line 69
    :cond_2
    iget p0, p0, Li9/b;->d:I

    .line 70
    .line 71
    if-eq p0, v1, :cond_5

    .line 72
    .line 73
    return p0

    .line 74
    :cond_3
    const p0, 0x7f0d03e7

    .line 75
    .line 76
    .line 77
    return p0

    .line 78
    :cond_4
    iget p0, p0, Li9/b;->c:I

    .line 79
    .line 80
    if-eq p0, v1, :cond_5

    .line 81
    .line 82
    return p0

    .line 83
    :cond_5
    const p0, 0x7f0d03be

    .line 84
    .line 85
    .line 86
    return p0

    .line 87
    :cond_6
    const p0, 0x7f0d03dc

    .line 88
    .line 89
    .line 90
    return p0

    .line 91
    :cond_7
    const p0, 0x7f0d0749

    .line 92
    .line 93
    .line 94
    return p0

    .line 95
    :cond_8
    const p0, 0x7f0d03df

    .line 96
    .line 97
    .line 98
    return p0

    .line 99
    :cond_9
    iget-boolean p0, p0, Li9/b;->e:Z

    .line 100
    .line 101
    if-eqz p0, :cond_a

    .line 102
    .line 103
    const p0, 0x7f0d03de

    .line 104
    .line 105
    .line 106
    return p0

    .line 107
    :cond_a
    const p0, 0x7f0d03e8

    .line 108
    .line 109
    .line 110
    return p0

    .line 111
    :cond_b
    const p0, 0x7f0d0440

    .line 112
    .line 113
    .line 114
    return p0

    .line 115
    :cond_c
    const p0, 0x7f0d073d

    .line 116
    .line 117
    .line 118
    return p0

    .line 119
    :cond_d
    const p0, 0x7f0d03f4

    .line 120
    .line 121
    .line 122
    return p0
.end method

.method public final d(ILcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method
