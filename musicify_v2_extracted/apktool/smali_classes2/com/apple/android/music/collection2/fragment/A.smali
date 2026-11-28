.class public final Lcom/apple/android/music/collection2/fragment/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/e;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

.field public final synthetic b:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/A;->a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/A;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "fetchedUrl"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/A;->a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 13
    .line 14
    if-lez v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, Landroidx/fragment/app/o;->isAdded()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/collection2/fragment/A;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    invoke-interface {p0, p1}, Lcom/apple/android/music/model/CollectionItemView;->setUrl(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->C1(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    invoke-virtual {v1}, Landroidx/fragment/app/o;->isAdded()Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-nez p0, :cond_1

    .line 36
    .line 37
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 38
    .line 39
    :cond_1
    return-void
.end method
