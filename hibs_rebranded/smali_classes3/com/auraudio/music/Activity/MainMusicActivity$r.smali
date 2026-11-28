.class public Lcom/auraudio/music/Activity/MainMusicActivity$r;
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
    name = "r"
.end annotation


# instance fields
.field public a:Z

.field public b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/Activity/MainMusicActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$r;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$r;->a:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/Activity/MainMusicActivity$r;->b:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$r;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/Activity/MainMusicActivity;->R3()Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$r;->b:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v1, v2}, LJ4/p;->P(Landroid/content/Context;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {}, Lcom/auraudio/music/Activity/MainMusicActivity;->R3()Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, LJ4/p;->i(Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method
