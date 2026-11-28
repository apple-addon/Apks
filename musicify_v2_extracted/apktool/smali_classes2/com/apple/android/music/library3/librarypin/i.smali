.class public final synthetic Lcom/apple/android/music/library3/librarypin/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:Lcom/apple/android/music/common/t0;

.field public final synthetic c:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic d:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Loi/a;Lcom/apple/android/music/common/t0;Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/librarypin/i;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/librarypin/i;->b:Lcom/apple/android/music/common/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/librarypin/i;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library3/librarypin/i;->d:Landroid/view/View;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library3/librarypin/i;->a:Loi/a;

    .line 2
    .line 3
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/library3/librarypin/i;->b:Lcom/apple/android/music/common/t0;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iget-object v2, p0, Lcom/apple/android/music/library3/librarypin/i;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/library3/librarypin/i;->d:Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {v0, v2, p0, v1}, Lcom/apple/android/music/common/r;->c0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;Ljava/lang/Integer;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method
