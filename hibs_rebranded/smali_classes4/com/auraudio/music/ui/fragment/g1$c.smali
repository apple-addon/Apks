.class public Lcom/auraudio/music/ui/fragment/g1$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/g1;->x1(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/lang/String;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/g1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/g1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/g1$c;->a:Lcom/auraudio/music/ui/fragment/g1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSizeChange(Ljava/lang/String;II)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/g1$c;->a:Lcom/auraudio/music/ui/fragment/g1;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Lcom/auraudio/music/ui/fragment/g1$c$a;

    .line 8
    .line 9
    invoke-direct {v0, p0, p2, p3}, Lcom/auraudio/music/ui/fragment/g1$c$a;-><init>(Lcom/auraudio/music/ui/fragment/g1$c;II)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
