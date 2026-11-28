.class public final Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$c;

.field public final b:Landroid/graphics/Bitmap;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$c;Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    const-string v0, "extra"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;->a:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$c;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;->b:Landroid/graphics/Bitmap;

    .line 12
    .line 13
    return-void
.end method
