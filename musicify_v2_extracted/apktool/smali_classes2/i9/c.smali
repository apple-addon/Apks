.class public final Li9/c;
.super Lcom/apple/android/music/common/x;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li9/c$a;
    }
.end annotation


# instance fields
.field public final c:I

.field public final d:LMf/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LMf/c;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/x;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Li9/c;->c:I

    .line 6
    .line 7
    new-instance v0, LMf/c;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    const-class v1, Li9/c$a;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, [Ljava/lang/Enum;

    .line 19
    .line 20
    iput-object v1, v0, LMf/c;->a:Ljava/lang/Object;

    .line 21
    .line 22
    iput-object v0, p0, Li9/c;->d:LMf/c;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Li9/c;->b(I)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget p0, p0, Lcom/apple/android/music/common/x;->a:I

    .line 13
    .line 14
    return p0
.end method

.method public final b(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Li9/c;->d:LMf/c;

    .line 2
    .line 3
    invoke-virtual {v0}, LMf/c;->a()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    ushr-int v1, p1, v1

    .line 8
    .line 9
    iget-object v2, v0, LMf/c;->a:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, [Ljava/lang/Enum;

    .line 12
    .line 13
    aget-object v1, v2, v1

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {v0}, LMf/c;->a()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    shl-int v0, v1, v0

    .line 24
    .line 25
    xor-int/2addr p1, v0

    .line 26
    const/4 v0, 0x3

    .line 27
    if-eq p1, v0, :cond_7

    .line 28
    .line 29
    const/4 v0, 0x4

    .line 30
    if-eq p1, v0, :cond_7

    .line 31
    .line 32
    const/4 v0, 0x5

    .line 33
    if-eq p1, v0, :cond_7

    .line 34
    .line 35
    const/16 v0, 0x11

    .line 36
    .line 37
    if-eq p1, v0, :cond_5

    .line 38
    .line 39
    const/16 v0, 0x1a

    .line 40
    .line 41
    if-eq p1, v0, :cond_7

    .line 42
    .line 43
    const/16 v0, 0x34

    .line 44
    .line 45
    if-eq p1, v0, :cond_4

    .line 46
    .line 47
    const/16 v0, 0x3a

    .line 48
    .line 49
    if-eq p1, v0, :cond_4

    .line 50
    .line 51
    const/16 v0, 0x64

    .line 52
    .line 53
    if-eq p1, v0, :cond_3

    .line 54
    .line 55
    const/16 v0, 0x65

    .line 56
    .line 57
    if-eq p1, v0, :cond_2

    .line 58
    .line 59
    const/16 v0, 0x457

    .line 60
    .line 61
    if-eq p1, v0, :cond_1

    .line 62
    .line 63
    const/16 v0, 0x458

    .line 64
    .line 65
    if-eq p1, v0, :cond_0

    .line 66
    .line 67
    iget p0, p0, Lcom/apple/android/music/common/x;->a:I

    .line 68
    .line 69
    return p0

    .line 70
    :cond_0
    const p0, 0x7f0d0760

    .line 71
    .line 72
    .line 73
    return p0

    .line 74
    :cond_1
    const p0, 0x7f0d03ad

    .line 75
    .line 76
    .line 77
    return p0

    .line 78
    :cond_2
    const p0, 0x7f0d03fc

    .line 79
    .line 80
    .line 81
    return p0

    .line 82
    :cond_3
    const p0, 0x7f0d03b8

    .line 83
    .line 84
    .line 85
    return p0

    .line 86
    :cond_4
    const p0, 0x7f0d03f0

    .line 87
    .line 88
    .line 89
    return p0

    .line 90
    :cond_5
    iget p0, p0, Li9/c;->c:I

    .line 91
    .line 92
    const/4 p1, -0x1

    .line 93
    if-eq p0, p1, :cond_6

    .line 94
    .line 95
    return p0

    .line 96
    :cond_6
    const p0, 0x7f0d03dd

    .line 97
    .line 98
    .line 99
    return p0

    .line 100
    :cond_7
    const p0, 0x7f0d0396

    .line 101
    .line 102
    .line 103
    return p0
.end method

.method public final d(ILcom/apple/android/music/model/CollectionItemView;)I
    .locals 4

    .line 1
    sget-object v0, Li9/c$a;->DEFAULT:Li9/c$a;

    .line 2
    .line 3
    instance-of v1, p2, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    move-object v1, p2

    .line 8
    check-cast v1, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getItemCount()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, 0x1

    .line 15
    if-ne v2, v3, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/apple/android/music/model/AlbumCollectionItem;->getAlbumMediaType()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    const/4 v1, 0x4

    .line 22
    if-ne p2, v1, :cond_0

    .line 23
    .line 24
    sget-object v0, Li9/c$a;->MOVIE:Li9/c$a;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    if-ne p2, v3, :cond_3

    .line 28
    .line 29
    sget-object v0, Li9/c$a;->VIDEO:Li9/c$a;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    if-eqz p2, :cond_3

    .line 33
    .line 34
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    const/4 v2, 0x2

    .line 39
    if-ne v1, v2, :cond_2

    .line 40
    .line 41
    sget-object v0, Li9/c$a;->VIDEO:Li9/c$a;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    const/16 v1, 0x1e

    .line 49
    .line 50
    if-ne p2, v1, :cond_3

    .line 51
    .line 52
    sget-object v0, Li9/c$a;->MOVIE:Li9/c$a;

    .line 53
    .line 54
    :cond_3
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/common/x;->b:Lcom/apple/android/music/L1;

    .line 55
    .line 56
    invoke-interface {p2, p1}, Lcom/apple/android/music/L1;->f(I)I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    iget-object p0, p0, Li9/c;->d:LMf/c;

    .line 61
    .line 62
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    invoke-virtual {p0}, LMf/c;->a()I

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    shl-int p0, p2, p0

    .line 74
    .line 75
    or-int/2addr p0, p1

    .line 76
    return p0
.end method
