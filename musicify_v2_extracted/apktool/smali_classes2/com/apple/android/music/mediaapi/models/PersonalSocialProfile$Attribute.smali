.class public final Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile$Attribute;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Attribute"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0007\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile$Attribute;",
        "",
        "<init>",
        "()V",
        "NAME",
        "",
        "HANDLE",
        "ARTWORK_TOKEN",
        "IS_PRIVATE",
        "HIDE_LISTENING_TO",
        "IS_DISCOVERABLE_BY_CONTACT",
        "IS_CONTACT_CHECK_ALLOWED",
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


# static fields
.field public static final ARTWORK_TOKEN:Ljava/lang/String; = "artworkToken"

.field public static final HANDLE:Ljava/lang/String; = "handle"

.field public static final HIDE_LISTENING_TO:Ljava/lang/String; = "hideListeningTo"

.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile$Attribute;

.field public static final IS_CONTACT_CHECK_ALLOWED:Ljava/lang/String; = "isContactCheckAllowed"

.field public static final IS_DISCOVERABLE_BY_CONTACT:Ljava/lang/String; = "isDiscoverableByContact"

.field public static final IS_PRIVATE:Ljava/lang/String; = "isPrivate"

.field public static final NAME:Ljava/lang/String; = "name"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile$Attribute;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile$Attribute;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile$Attribute;->INSTANCE:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile$Attribute;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
