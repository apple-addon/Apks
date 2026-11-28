.class public final Lcom/apple/android/music/common/actionsheet/E;
.super Lcom/apple/android/music/common/x;
.source "MusicApp"


# instance fields
.field public final c:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/x;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/common/actionsheet/E;->c:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 0

    .line 1
    const p0, 0x7f0d074b

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final b(I)I
    .locals 0

    .line 1
    return p1
.end method

.method public final d(ILcom/apple/android/music/model/CollectionItemView;)I
    .locals 1

    .line 1
    const p2, 0x7f0d074b

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x37

    .line 5
    .line 6
    iget p0, p0, Lcom/apple/android/music/common/actionsheet/E;->c:I

    .line 7
    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    const/16 v0, 0x38

    .line 11
    .line 12
    if-eq p0, v0, :cond_0

    .line 13
    .line 14
    const/16 v0, 0x39

    .line 15
    .line 16
    if-eq p0, v0, :cond_0

    .line 17
    .line 18
    const/16 v0, 0x3a

    .line 19
    .line 20
    if-eq p0, v0, :cond_0

    .line 21
    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    const p0, 0x7f0d0021

    .line 25
    .line 26
    .line 27
    return p0

    .line 28
    :cond_0
    return p2
.end method
