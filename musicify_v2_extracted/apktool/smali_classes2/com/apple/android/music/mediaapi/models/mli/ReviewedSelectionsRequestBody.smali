.class public final Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R$\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004\u00a2\u0006\u0010\n\u0002\u0010\n\u0012\u0004\u0008\u0007\u0010\u0003\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody;",
        "Ljava/io/Serializable;",
        "<init>",
        "()V",
        "selected",
        "",
        "Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;",
        "getSelected$annotations",
        "getSelected",
        "()[Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;",
        "[Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;",
        "Selections",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final selected:[Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    new-array v0, v0, [Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody;->selected:[Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;

    .line 8
    .line 9
    return-void
.end method

.method public static synthetic getSelected$annotations()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final getSelected()[Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody;->selected:[Lcom/apple/android/music/mediaapi/models/mli/ReviewedSelectionsRequestBody$Selections;

    .line 2
    .line 3
    return-object p0
.end method
