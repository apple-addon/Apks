.class public final synthetic Lcom/apple/android/music/search/fragments/viewpager/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/B;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/B;->b:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, LFa/n;

    .line 2
    .line 3
    check-cast p2, LFa/c;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/B;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/B;->b:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 8
    .line 9
    invoke-static {v0, p0, p1, p2, p3}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;LFa/n;LFa/c;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
