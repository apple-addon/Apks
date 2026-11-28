.class public final Lcom/apple/android/music/shows/e;
.super Lcom/apple/android/music/common/x;
.source "MusicApp"


# instance fields
.field public final c:Z

.field public final d:Llc/c;


# direct methods
.method public constructor <init>(Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/x;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Llc/c;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/android/music/common/x;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/shows/e;->d:Llc/c;

    .line 10
    .line 11
    iput-boolean p1, p0, Lcom/apple/android/music/shows/e;->c:Z

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/shows/e;->b(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final b(I)I
    .locals 2

    .line 1
    const/4 v0, 0x6

    .line 2
    if-eq p1, v0, :cond_6

    .line 3
    .line 4
    const/16 v0, 0x1e

    .line 5
    .line 6
    const v1, 0x7f0d03b0

    .line 7
    .line 8
    .line 9
    if-eq p1, v0, :cond_5

    .line 10
    .line 11
    const/16 v0, 0x1b

    .line 12
    .line 13
    if-eq p1, v0, :cond_3

    .line 14
    .line 15
    const/16 v0, 0x1c

    .line 16
    .line 17
    if-eq p1, v0, :cond_2

    .line 18
    .line 19
    const/16 v0, 0x21

    .line 20
    .line 21
    if-eq p1, v0, :cond_1

    .line 22
    .line 23
    const/16 v0, 0x22

    .line 24
    .line 25
    if-eq p1, v0, :cond_0

    .line 26
    .line 27
    packed-switch p1, :pswitch_data_0

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Lcom/apple/android/music/shows/e;->d:Llc/c;

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Llc/c;->b(I)I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    return p0

    .line 37
    :pswitch_0
    const p0, 0x7f0d0218

    .line 38
    .line 39
    .line 40
    return p0

    .line 41
    :pswitch_1
    const p0, 0x7f0d03bb

    .line 42
    .line 43
    .line 44
    return p0

    .line 45
    :pswitch_2
    const p0, 0x7f0d0788

    .line 46
    .line 47
    .line 48
    return p0

    .line 49
    :cond_0
    const p0, 0x7f0d0789

    .line 50
    .line 51
    .line 52
    return p0

    .line 53
    :cond_1
    const p0, 0x7f0d03af

    .line 54
    .line 55
    .line 56
    return p0

    .line 57
    :cond_2
    const p0, 0x7f0d078a

    .line 58
    .line 59
    .line 60
    return p0

    .line 61
    :cond_3
    iget-boolean p0, p0, Lcom/apple/android/music/shows/e;->c:Z

    .line 62
    .line 63
    if-eqz p0, :cond_4

    .line 64
    .line 65
    return v1

    .line 66
    :cond_4
    const p0, 0x7f0d075b

    .line 67
    .line 68
    .line 69
    return p0

    .line 70
    :cond_5
    return v1

    .line 71
    :cond_6
    const p0, 0x7f0d073d

    .line 72
    .line 73
    .line 74
    return p0

    .line 75
    :pswitch_data_0
    .packed-switch 0x18d
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d(ILcom/apple/android/music/model/CollectionItemView;)I
    .locals 1

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/shows/e;->d:Llc/c;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Llc/c;->d(ILcom/apple/android/music/model/CollectionItemView;)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    if-eqz p2, :cond_1

    .line 13
    .line 14
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0

    .line 19
    :cond_1
    const/4 p0, 0x0

    .line 20
    return p0
.end method
