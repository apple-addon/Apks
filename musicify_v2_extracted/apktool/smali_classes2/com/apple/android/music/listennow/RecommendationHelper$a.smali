.class public final Lcom/apple/android/music/listennow/RecommendationHelper$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/RecommendationHelper;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/RecommendationHelper;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/RecommendationHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/RecommendationHelper$a;->a:Lcom/apple/android/music/listennow/RecommendationHelper;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onEventMainThread(Lcom/apple/android/music/events/RecentlyPlayedUpdateEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/listennow/RecommendationHelper$a;->a:Lcom/apple/android/music/listennow/RecommendationHelper;

    .line 7
    .line 8
    iget-object p1, p0, Lcom/apple/android/music/listennow/RecommendationHelper;->a:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/listennow/RecommendationHelper;->c(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
