.class public Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->A3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->j()Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b$a;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b$a;-><init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$b;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod;->h(Lcom/auraudio/music/MusicAlbumCoverAndLrcUDServer/MusicOlinGetCoverAndLrcMessageUplod$f;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
