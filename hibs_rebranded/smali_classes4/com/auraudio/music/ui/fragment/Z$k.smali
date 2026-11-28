.class public Lcom/auraudio/music/ui/fragment/Z$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/Z;->h2(ILcom/auraudio/music/smartplayer/model/ItemModel;Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;Landroid/widget/RelativeLayout;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Loa/c;

.field public final synthetic b:Landroid/widget/ImageView;

.field public final synthetic c:Landroid/widget/RelativeLayout;

.field public final synthetic d:I

.field public final synthetic e:Lcom/auraudio/music/ui/fragment/Z;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Z;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$k;->e:Lcom/auraudio/music/ui/fragment/Z;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/Z$k;->b:Landroid/widget/ImageView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/Z$k;->c:Landroid/widget/RelativeLayout;

    .line 6
    .line 7
    iput p4, p0, Lcom/auraudio/music/ui/fragment/Z$k;->d:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z$k;->e:Lcom/auraudio/music/ui/fragment/Z;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Z$k;->b:Landroid/widget/ImageView;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/Z$k;->c:Landroid/widget/RelativeLayout;

    .line 8
    .line 9
    iget v3, p0, Lcom/auraudio/music/ui/fragment/Z$k;->d:I

    .line 10
    .line 11
    invoke-static {v0, v1, v2, p1, v3}, Lcom/auraudio/music/ui/fragment/Z;->P1(Lcom/auraudio/music/ui/fragment/Z;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$k;->e:Lcom/auraudio/music/ui/fragment/Z;

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z$k;->b:Landroid/widget/ImageView;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Z$k;->c:Landroid/widget/RelativeLayout;

    .line 20
    .line 21
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/ui/fragment/Z;->Q1(Lcom/auraudio/music/ui/fragment/Z;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method

.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z$k;->a:Loa/c;

    .line 2
    .line 3
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z$k;->a:Loa/c;

    .line 10
    .line 11
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$k;->a:Loa/c;

    .line 2
    .line 3
    invoke-interface {p1}, Loa/c;->isDisposed()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$k;->a:Loa/c;

    .line 10
    .line 11
    invoke-interface {p1}, Loa/c;->dispose()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/Z$k;->a(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$k;->a:Loa/c;

    .line 2
    .line 3
    return-void
.end method
