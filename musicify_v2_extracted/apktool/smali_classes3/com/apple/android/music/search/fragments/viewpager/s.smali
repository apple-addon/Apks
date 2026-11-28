.class public final synthetic Lcom/apple/android/music/search/fragments/viewpager/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/airbnb/epoxy/w;

.field public final synthetic b:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/s;->a:Lcom/airbnb/epoxy/w;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/s;->b:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/search/fragments/viewpager/s;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/s;->b:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/s;->a:Lcom/airbnb/epoxy/w;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/search/fragments/viewpager/s;->c:I

    .line 6
    .line 7
    invoke-static {v1, v0, p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->d(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;ILandroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
