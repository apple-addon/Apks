.class public final enum Lcom/apple/android/medialibrary/library/MediaLibrary$f;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/library/MediaLibrary;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$f;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/medialibrary/library/MediaLibrary$f;

.field public static final enum Liked:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

.field public static final enum None:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

.field public static final enum Unknown:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

.field public static final enum Unliked:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

.field private static allValues:[Lcom/apple/android/medialibrary/library/MediaLibrary$f;


# instance fields
.field private state:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 2
    .line 3
    const-string v1, "Unknown"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->Unknown:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 12
    .line 13
    const-string v2, "None"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->None:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 20
    .line 21
    new-instance v2, Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 22
    .line 23
    const-string v3, "Liked"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->Liked:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 30
    .line 31
    new-instance v3, Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 32
    .line 33
    const-string v4, "Unliked"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->Unliked:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 40
    .line 41
    filled-new-array {v0, v1, v2, v3}, [Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->$VALUES:[Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 46
    .line 47
    invoke-static {}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->values()[Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->allValues:[Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 52
    .line 53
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
    iput p3, p0, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->state:I

    .line 5
    .line 6
    return-void
.end method

.method public static a(I)Lcom/apple/android/medialibrary/library/MediaLibrary$f;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->allValues:[Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 2
    .line 3
    aget-object p0, v0, p0

    .line 4
    .line 5
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/medialibrary/library/MediaLibrary$f;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/medialibrary/library/MediaLibrary$f;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->$VALUES:[Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/medialibrary/library/MediaLibrary$f;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->state:I

    .line 2
    .line 3
    return p0
.end method
