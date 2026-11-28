.class public final Lcom/apple/android/music/player/fragment/M0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/F;

.field public final synthetic b:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

.field public final synthetic c:Lq8/Xf;

.field public final synthetic d:F

.field public final synthetic e:Lcom/apple/android/music/player/fragment/N0;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;Lq8/Xf;FLcom/apple/android/music/player/fragment/N0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/M0;->a:Lkotlin/jvm/internal/F;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/M0;->b:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/M0;->c:Lq8/Xf;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/player/fragment/M0;->d:F

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/player/fragment/M0;->e:Lcom/apple/android/music/player/fragment/N0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/M0;->b:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 7
    .line 8
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/M0;->c:Lq8/Xf;

    .line 9
    .line 10
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/M0;->e:Lcom/apple/android/music/player/fragment/N0;

    .line 11
    .line 12
    iget p4, p0, Lcom/apple/android/music/player/fragment/M0;->d:F

    .line 13
    .line 14
    invoke-virtual {p1, p2, p4, p3}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->U1(Lq8/Xf;FLoi/a;)Lcom/apple/android/music/player/fragment/z0;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/M0;->a:Lkotlin/jvm/internal/F;

    .line 19
    .line 20
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 21
    .line 22
    return-void
.end method
