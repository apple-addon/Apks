.class public final Lla/l1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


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
    iput-object p1, p0, Lla/l1;->a:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 3

    .line 1
    sget-wide v0, LV0/y;->h:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    iget-object p0, p0, Lla/l1;->a:Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 8
    .line 9
    invoke-virtual {p0, v2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setContainerTopGradientOverlayColor(I)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1}, LF3/m;->L(J)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p0, v0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setContainerBottomGradientOverlayColor(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
