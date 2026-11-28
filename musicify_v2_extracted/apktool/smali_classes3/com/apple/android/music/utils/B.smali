.class public final Lcom/apple/android/music/utils/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/utils/y;

.field public final synthetic b:Lcom/apple/android/music/utils/y$a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/utils/y;Lcom/apple/android/music/utils/y$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/B;->a:Lcom/apple/android/music/utils/y;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/utils/B;->b:Lcom/apple/android/music/utils/y$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/utils/B;->a:Lcom/apple/android/music/utils/y;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/utils/y;->f:Landroid/os/Handler;

    .line 4
    .line 5
    invoke-virtual {v1, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/utils/B;->b:Lcom/apple/android/music/utils/y$a;

    .line 9
    .line 10
    sget-object v1, Lcom/apple/android/music/utils/y$a;->FUSE_HEADER_ENRICHMENT:Lcom/apple/android/music/utils/y$a;

    .line 11
    .line 12
    if-ne p0, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/utils/y;->f()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/utils/y;->c()V

    .line 19
    .line 20
    .line 21
    return-void
.end method
