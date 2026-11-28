.class public final synthetic Lcom/apple/android/music/search2/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field public final synthetic a:Lcom/airbnb/epoxy/w;

.field public final synthetic b:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search2/f;->a:Lcom/airbnb/epoxy/w;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/search2/f;->b:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/search2/f;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search2/f;->b:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/search2/f;->a:Lcom/airbnb/epoxy/w;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/search2/f;->c:I

    .line 6
    .line 7
    invoke-static {v1, v0, p0, p1}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->e(Lcom/airbnb/epoxy/w;Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;ILandroid/view/View;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
