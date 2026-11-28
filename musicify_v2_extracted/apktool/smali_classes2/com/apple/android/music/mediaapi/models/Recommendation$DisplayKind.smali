.class public final Lcom/apple/android/music/mediaapi/models/Recommendation$DisplayKind;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/Recommendation;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "DisplayKind"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\t\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/Recommendation$DisplayKind;",
        "",
        "<init>",
        "()V",
        "MUSIC_NOTES_HERO_SHELF",
        "",
        "MUSIC_COVER_SHELF",
        "MUSIC_SUPER_HERO_SHELF",
        "MUSIC_COVER_GRID",
        "MUSIC_UPSELL_SHELF",
        "MUSIC_SOCIAL_CARD_SHELF",
        "MUSIC_CIRCLE_COVER_SHELF",
        "MUSIC_CIRCLE_COVER_GRID",
        "MUSIC_CONCERTS_EMPTY_SHELF",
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/Recommendation$DisplayKind;

.field public static final MUSIC_CIRCLE_COVER_GRID:Ljava/lang/String; = "MusicCircleCoverGrid"

.field public static final MUSIC_CIRCLE_COVER_SHELF:Ljava/lang/String; = "MusicCircleCoverShelf"

.field public static final MUSIC_CONCERTS_EMPTY_SHELF:Ljava/lang/String; = "MusicConcertsEmptyShelf"

.field public static final MUSIC_COVER_GRID:Ljava/lang/String; = "MusicCoverGrid"

.field public static final MUSIC_COVER_SHELF:Ljava/lang/String; = "MusicCoverShelf"

.field public static final MUSIC_NOTES_HERO_SHELF:Ljava/lang/String; = "MusicNotesHeroShelf"

.field public static final MUSIC_SOCIAL_CARD_SHELF:Ljava/lang/String; = "MusicSocialCardShelf"

.field public static final MUSIC_SUPER_HERO_SHELF:Ljava/lang/String; = "MusicSuperHeroShelf"

.field public static final MUSIC_UPSELL_SHELF:Ljava/lang/String; = "MusicUpsellShelf"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Recommendation$DisplayKind;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/Recommendation$DisplayKind;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/Recommendation$DisplayKind;->INSTANCE:Lcom/apple/android/music/mediaapi/models/Recommendation$DisplayKind;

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
