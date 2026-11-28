.class public final synthetic Lcom/apple/android/music/player/fragment/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/q;->a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/player/fragment/q;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/q;->a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->r0:Lq8/oa;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lq8/oa;->Z:Lq8/d8;

    .line 8
    .line 9
    iget-object v0, v0, Lq8/d8;->b0:Lcom/google/android/material/card/MaterialCardView;

    .line 10
    .line 11
    iget p0, p0, Lcom/apple/android/music/player/fragment/q;->b:I

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Lcom/google/android/material/card/MaterialCardView;->setCardBackgroundColor(I)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const-string p0, "queueSheetBinding"

    .line 18
    .line 19
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    throw p0
.end method
