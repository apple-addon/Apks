.class public final Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$c;
.super Landroidx/recyclerview/widget/RecyclerView$s;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$c;->a:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$s;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 0

    .line 1
    const-string p2, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p1, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->o0:I

    .line 7
    .line 8
    if-gtz p3, :cond_1

    .line 9
    .line 10
    if-gez p3, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-void

    .line 14
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$c;->a:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 15
    .line 16
    invoke-virtual {p0}, LDa/a;->dismissKeyboard()V

    .line 17
    .line 18
    .line 19
    return-void
.end method
