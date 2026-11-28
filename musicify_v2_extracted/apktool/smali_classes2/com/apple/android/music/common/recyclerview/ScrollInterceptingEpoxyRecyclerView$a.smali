.class public final Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView$a;
.super Landroidx/recyclerview/widget/RecyclerView$s;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView$a;->a:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$s;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView$a;->a:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 7
    .line 8
    iput-boolean p1, p0, Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;->y1:Z

    .line 9
    .line 10
    return-void
.end method
