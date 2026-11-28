.class public final synthetic Lcom/apple/android/music/search/fragments/viewpager/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/h;->a:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/h;->a:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->l0:LGa/e;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/search/SearchViewModel;->queryContext:Lcom/apple/android/music/mediaapi/models/QueryContext;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-static {p0, v2, v1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v0, v2, p1, p0}, Lcom/apple/android/music/common/r;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    return v1
.end method
