.class public final enum Lcom/apple/android/music/i0;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/i0;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/i0;

.field public static final enum CIRCLE:Lcom/apple/android/music/i0;

.field public static final enum SQUARE:Lcom/apple/android/music/i0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/i0;

    .line 2
    .line 3
    const-string v1, "CIRCLE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/music/i0;

    .line 12
    .line 13
    const-string v2, "SQUARE"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 20
    .line 21
    filled-new-array {v0, v1}, [Lcom/apple/android/music/i0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/apple/android/music/i0;->$VALUES:[Lcom/apple/android/music/i0;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/i0;
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/AppleCurator;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/mediaapi/models/AppleCurator;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/AppleCurator;->getAppleCuratorKind()Lcom/apple/android/music/model/Editor$BrandType;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sget-object v0, Lcom/apple/android/music/model/Editor$BrandType;->CURATOR:Lcom/apple/android/music/model/Editor$BrandType;

    .line 12
    .line 13
    if-ne p0, v0, :cond_0

    .line 14
    .line 15
    sget-object p0, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    sget-object p0, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    const/4 v0, 0x6

    .line 26
    if-eq p0, v0, :cond_2

    .line 27
    .line 28
    const/16 v0, 0xb

    .line 29
    .line 30
    if-eq p0, v0, :cond_2

    .line 31
    .line 32
    const/16 v0, 0x25

    .line 33
    .line 34
    if-eq p0, v0, :cond_2

    .line 35
    .line 36
    const/16 v0, 0x2d

    .line 37
    .line 38
    if-eq p0, v0, :cond_2

    .line 39
    .line 40
    sget-object p0, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_2
    sget-object p0, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 44
    .line 45
    return-object p0
.end method

.method public static e(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/i0;
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getDelegate()Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :cond_0
    instance-of v0, p0, Lcom/apple/android/music/model/Editor;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    check-cast p0, Lcom/apple/android/music/model/Editor;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/model/Editor;->getBrandType()Lcom/apple/android/music/model/Editor$BrandType;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    sget-object v0, Lcom/apple/android/music/model/Editor$BrandType;->CURATOR:Lcom/apple/android/music/model/Editor$BrandType;

    .line 22
    .line 23
    if-ne p0, v0, :cond_1

    .line 24
    .line 25
    sget-object p0, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_1
    sget-object p0, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_2
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    const/4 v0, 0x6

    .line 36
    if-eq p0, v0, :cond_3

    .line 37
    .line 38
    const/16 v0, 0xb

    .line 39
    .line 40
    if-eq p0, v0, :cond_3

    .line 41
    .line 42
    const/16 v0, 0x25

    .line 43
    .line 44
    if-eq p0, v0, :cond_3

    .line 45
    .line 46
    const/16 v0, 0x2d

    .line 47
    .line 48
    if-eq p0, v0, :cond_3

    .line 49
    .line 50
    sget-object p0, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_3
    sget-object p0, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 54
    .line 55
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/i0;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/i0;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/i0;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/i0;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/i0;->$VALUES:[Lcom/apple/android/music/i0;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/i0;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/i0;

    .line 8
    .line 9
    return-object v0
.end method
