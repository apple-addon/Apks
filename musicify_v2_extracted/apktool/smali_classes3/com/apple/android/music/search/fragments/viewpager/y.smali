.class public final synthetic Lcom/apple/android/music/search/fragments/viewpager/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(ILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/search/fragments/viewpager/y;->a:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/y;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput p1, p0, Lcom/apple/android/music/search/fragments/viewpager/y;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/search/fragments/viewpager/y;->c:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/y;->a:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/y;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    invoke-static {v1, p0, v0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->e(Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
