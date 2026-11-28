.class public final Lcom/apple/android/music/radio2/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LX8/n0;


# annotations
.annotation runtime Lai/d;
.end annotation


# instance fields
.field public a:Z

.field public final b:Lai/t;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM/b;

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-direct {v0, v1}, LM/b;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/radio2/z;->b:Lai/t;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 4

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_1

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    instance-of v3, v2, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    check-cast v2, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 12
    .line 13
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getKind()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/16 v3, 0x1e8

    .line 24
    .line 25
    if-ne v2, v3, :cond_0

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    iput-boolean v2, p0, Lcom/apple/android/music/radio2/z;->a:Z

    .line 29
    .line 30
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-void
.end method

.method public final isValidFcKind(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/radio2/z;->b:Lai/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/typeadapter/MultiplyFcStructureTypeAdapter;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/apple/android/music/typeadapter/MultiplyFcStructureTypeAdapter;->isValidFcKind(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    const/16 v1, 0x13c

    .line 16
    .line 17
    if-ne p1, v1, :cond_1

    .line 18
    .line 19
    iget-boolean p0, p0, Lcom/apple/android/music/radio2/z;->a:Z

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_1
    :goto_0
    return v0
.end method
