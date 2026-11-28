.class public Lcom/auraudio/music/Activity/MainMusicActivity$p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/MainMusicActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "p"
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Lcom/auraudio/music/Activity/MainMusicActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/MainMusicActivity;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$p;->b:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$p;->a:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$p;->b:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->A3(Lcom/auraudio/music/Activity/MainMusicActivity;)LP6/F1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$p;->b:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->A3(Lcom/auraudio/music/Activity/MainMusicActivity;)LP6/F1;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-boolean v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$p;->a:Z

    .line 16
    .line 17
    invoke-virtual {v0, v1}, LP6/F1;->E(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-boolean v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$p;->a:Z

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    const-string v1, "smartlink"

    .line 29
    .line 30
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;->updateProviderRealize(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const-string v1, "local"

    .line 35
    .line 36
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;->updateProviderRealize(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    sget-object v0, Lcom/auraudio/music/Activity/MainMusicActivity;->x:Lcom/auraudio/music/ui/fragment/N0;

    .line 40
    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/ui/fragment/N0;->h2()V

    .line 44
    .line 45
    .line 46
    :cond_2
    return-void
.end method
