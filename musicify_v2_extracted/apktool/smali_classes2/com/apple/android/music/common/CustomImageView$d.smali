.class public final enum Lcom/apple/android/music/common/CustomImageView$d;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/CustomImageView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/common/CustomImageView$d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/common/CustomImageView$d;

.field public static final enum POSITIVE_Y_BY_VIEW_HEIGHT:Lcom/apple/android/music/common/CustomImageView$d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/common/CustomImageView$d;

    .line 2
    .line 3
    const-string v1, "POSITIVE_Y_BY_VIEW_HEIGHT"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/common/CustomImageView$d;->POSITIVE_Y_BY_VIEW_HEIGHT:Lcom/apple/android/music/common/CustomImageView$d;

    .line 10
    .line 11
    filled-new-array {v0}, [Lcom/apple/android/music/common/CustomImageView$d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/apple/android/music/common/CustomImageView$d;->$VALUES:[Lcom/apple/android/music/common/CustomImageView$d;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/common/CustomImageView$d;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/common/CustomImageView$d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/CustomImageView$d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/common/CustomImageView$d;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/common/CustomImageView$d;->$VALUES:[Lcom/apple/android/music/common/CustomImageView$d;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/common/CustomImageView$d;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/common/CustomImageView$d;

    .line 8
    .line 9
    return-object v0
.end method
