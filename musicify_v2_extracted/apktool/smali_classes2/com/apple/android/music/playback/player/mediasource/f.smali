.class public final synthetic Lcom/apple/android/music/playback/player/mediasource/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lkotlin/jvm/internal/F;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lkotlin/jvm/internal/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/f;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/player/mediasource/f;->b:Lkotlin/jvm/internal/F;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;

    .line 2
    .line 3
    check-cast p2, [Z

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/playback/player/mediasource/f;->a:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/f;->b:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    invoke-static {v0, p0, p1, p2}, Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;->a(Ljava/lang/String;Lkotlin/jvm/internal/F;Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;[Z)Lkotlin/Unit;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
