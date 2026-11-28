.class public final Lla/I$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lla/I;->c(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lla/m2;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmh/w;Lla/d;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/I$c;->a:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-object p0, p0, Lla/I$c;->a:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setContainerTopGradientOverlayColor(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setContainerBottomGradientOverlayColor(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
