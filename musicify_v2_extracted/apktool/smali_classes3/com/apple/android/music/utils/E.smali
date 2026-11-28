.class public final Lcom/apple/android/music/utils/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/utils/y;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/utils/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/E;->a:Lcom/apple/android/music/utils/y;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/utils/E;->a:Lcom/apple/android/music/utils/y;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/utils/y;->q:Ljava/lang/String;

    .line 4
    .line 5
    iget v1, v0, Lcom/apple/android/music/utils/y;->p:I

    .line 6
    .line 7
    iget-object v1, v0, Lcom/apple/android/music/utils/y;->f:Landroid/os/Handler;

    .line 8
    .line 9
    invoke-virtual {v1, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/utils/y;->c()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
