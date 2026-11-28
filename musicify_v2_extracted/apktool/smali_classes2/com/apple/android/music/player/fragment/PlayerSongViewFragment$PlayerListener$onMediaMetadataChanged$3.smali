.class public final Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;->onMediaMetadataChanged(Lz3/y;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Landroid/util/Size;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3",
        "Landroidx/lifecycle/K;",
        "Landroid/util/Size;",
        "value",
        "",
        "onChanged",
        "(Landroid/util/Size;)V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $mediaMetadata:Lz3/y;

.field final synthetic $sizeResult:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

.field final synthetic this$1:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/H;Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;Lz3/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Landroid/util/Size;",
            ">;",
            "Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;",
            "Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;",
            "Lz3/y;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;->$sizeResult:Landroidx/lifecycle/H;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;->this$0:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;->this$1:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;->$mediaMetadata:Lz3/y;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onChanged(Landroid/util/Size;)V
    .locals 2

    const-string v0, "value"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->Companion:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-static {}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->access$getPLAYER_SIZE_UNINITIALIZED$cp()Landroid/util/Size;

    move-result-object v0

    .line 4
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    .line 5
    invoke-virtual {p1}, Landroid/util/Size;->getHeight()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroid/util/Size;->getWidth()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p1}, Landroid/util/Size;->getHeight()I

    move-result p1

    int-to-float p1, p1

    div-float/2addr v0, p1

    goto :goto_1

    :cond_1
    :goto_0
    move v0, v1

    :goto_1
    cmpl-float p1, v0, v1

    if-lez p1, :cond_2

    .line 7
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;->$sizeResult:Landroidx/lifecycle/H;

    invoke-virtual {p1, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 8
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;->this$0:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    const/4 v0, 0x0

    .line 9
    iput-object v0, p1, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->p0:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;

    .line 10
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;->this$1:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;

    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;->$mediaMetadata:Lz3/y;

    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;->onMediaMetadataChanged(Lz3/y;)V

    :cond_2
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/util/Size;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;->onChanged(Landroid/util/Size;)V

    return-void
.end method
