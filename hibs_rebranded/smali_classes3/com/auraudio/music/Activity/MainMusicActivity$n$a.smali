.class public Lcom/auraudio/music/Activity/MainMusicActivity$n$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/MainMusicActivity$n;->onPreparing(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/MainMusicActivity$n;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/MainMusicActivity$n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n$a;->a:Lcom/auraudio/music/Activity/MainMusicActivity$n;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n$a;->a:Lcom/auraudio/music/Activity/MainMusicActivity$n;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/auraudio/music/Activity/MainMusicActivity;->w3(Lcom/auraudio/music/Activity/MainMusicActivity;)Landroid/widget/ImageView;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$n$a;->a:Lcom/auraudio/music/Activity/MainMusicActivity$n;

    .line 14
    .line 15
    iget-object v2, v2, Lcom/auraudio/music/Activity/MainMusicActivity$n;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 16
    .line 17
    iget-object v2, v2, Lcom/auraudio/music/Activity/MainMusicActivity;->f:LS7/c;

    .line 18
    .line 19
    const-string v3, "drawable://2131230884"

    .line 20
    .line 21
    invoke-virtual {v0, v3, v1, v2}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
