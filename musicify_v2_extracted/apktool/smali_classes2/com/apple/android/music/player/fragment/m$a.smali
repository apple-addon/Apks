.class public final Lcom/apple/android/music/player/fragment/m$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ9/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/m;->j1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/m;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m$a;->a:Lcom/apple/android/music/player/fragment/m;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m$a;->a:Lcom/apple/android/music/player/fragment/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/apple/android/music/player/fragment/m$a$a;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/fragment/m$a$a;-><init>(Lcom/apple/android/music/player/fragment/m$a;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final b([Lwc/a;[Lwc/a;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m$a;->a:Lcom/apple/android/music/player/fragment/m;

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/apple/android/music/player/fragment/m;->L1([Lwc/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
