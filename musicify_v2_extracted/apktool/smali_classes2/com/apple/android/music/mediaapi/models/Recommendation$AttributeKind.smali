.class public final Lcom/apple/android/music/mediaapi/models/Recommendation$AttributeKind;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/Recommendation;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "AttributeKind"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/Recommendation$AttributeKind;",
        "",
        "<init>",
        "()V",
        "RECENTLY_PLAYED",
        "",
        "RECOMMENDED_FRIENDS",
        "CONCERTS_FOR_YOU",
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
.field public static final CONCERTS_FOR_YOU:Ljava/lang/String; = "concerts-for-you"

.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/Recommendation$AttributeKind;

.field public static final RECENTLY_PLAYED:Ljava/lang/String; = "recently-played"

.field public static final RECOMMENDED_FRIENDS:Ljava/lang/String; = "recommended-friends"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Recommendation$AttributeKind;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/Recommendation$AttributeKind;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/Recommendation$AttributeKind;->INSTANCE:Lcom/apple/android/music/mediaapi/models/Recommendation$AttributeKind;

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
