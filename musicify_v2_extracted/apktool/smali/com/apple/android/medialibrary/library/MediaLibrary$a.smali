.class public final enum Lcom/apple/android/medialibrary/library/MediaLibrary$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/library/MediaLibrary;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/medialibrary/library/MediaLibrary$a;

.field public static final enum AddToFavoritesBehaviorAddToFavoritesPlaylistOnly:Lcom/apple/android/medialibrary/library/MediaLibrary$a;

.field public static final enum AddToFavoritesBehaviorAddToLibrary:Lcom/apple/android/medialibrary/library/MediaLibrary$a;

.field public static final enum AddToFavoritesBehaviorUndecided:Lcom/apple/android/medialibrary/library/MediaLibrary$a;

.field private static allValues:[Lcom/apple/android/medialibrary/library/MediaLibrary$a;


# instance fields
.field private final type:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 2
    .line 3
    const-string v1, "AddToFavoritesBehaviorUndecided"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/medialibrary/library/MediaLibrary$a;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$a;->AddToFavoritesBehaviorUndecided:Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 12
    .line 13
    const-string v2, "AddToFavoritesBehaviorAddToLibrary"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lcom/apple/android/medialibrary/library/MediaLibrary$a;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$a;->AddToFavoritesBehaviorAddToLibrary:Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 20
    .line 21
    new-instance v2, Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 22
    .line 23
    const-string v3, "AddToFavoritesBehaviorAddToFavoritesPlaylistOnly"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lcom/apple/android/medialibrary/library/MediaLibrary$a;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$a;->AddToFavoritesBehaviorAddToFavoritesPlaylistOnly:Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 30
    .line 31
    filled-new-array {v0, v1, v2}, [Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$a;->$VALUES:[Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 36
    .line 37
    invoke-static {}, Lcom/apple/android/medialibrary/library/MediaLibrary$a;->values()[Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$a;->allValues:[Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/apple/android/medialibrary/library/MediaLibrary$a;->type:I

    .line 5
    .line 6
    return-void
.end method

.method public static a(I)Lcom/apple/android/medialibrary/library/MediaLibrary$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$a;->allValues:[Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 2
    .line 3
    aget-object p0, v0, p0

    .line 4
    .line 5
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/medialibrary/library/MediaLibrary$a;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/medialibrary/library/MediaLibrary$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$a;->$VALUES:[Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/medialibrary/library/MediaLibrary$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/medialibrary/library/MediaLibrary$a;

    .line 8
    .line 9
    return-object v0
.end method
