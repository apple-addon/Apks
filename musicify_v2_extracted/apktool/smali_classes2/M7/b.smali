.class public final LM7/b;
.super Lcom/apple/android/music/common/actionsheet/t;
.source "MusicApp"


# instance fields
.field public final f:Landroid/content/Context;

.field public final g:Lcom/apple/android/music/model/CollectionItemView;

.field public final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/actionsheet/C;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/actionsheet/C;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LM7/b;->f:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p2, p0, LM7/b;->g:Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    iput-object p3, p0, LM7/b;->h:Ljava/util/List;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 2

    .line 1
    iget-object v0, p0, LM7/b;->h:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/apple/android/music/common/actionsheet/C;

    .line 8
    .line 9
    iget-object v0, p0, LM7/b;->g:Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    iget-object v1, p0, LM7/b;->f:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {p0, v1, p1, v0}, Lcom/apple/android/music/common/actionsheet/t;->a(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/C;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LM7/b;->h:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
