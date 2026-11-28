.class public final Lcom/apple/android/music/search/Search2PageResultsViewModel$d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/search/Search2PageResultsViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final a:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;-><init>(Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;->a:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;

    return-void
.end method
