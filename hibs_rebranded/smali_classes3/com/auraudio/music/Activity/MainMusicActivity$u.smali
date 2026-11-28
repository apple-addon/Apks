.class public Lcom/auraudio/music/Activity/MainMusicActivity$u;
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
    name = "u"
.end annotation


# instance fields
.field public a:Z

.field public b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/Activity/MainMusicActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/MainMusicActivity;ZLjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$u;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/Activity/MainMusicActivity$u;->a:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/Activity/MainMusicActivity$u;->b:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$u;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public run()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$u;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$u;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$u;->b:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/MainMusicActivity;->B3(Lcom/auraudio/music/Activity/MainMusicActivity;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$u;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->C3(Lcom/auraudio/music/Activity/MainMusicActivity;)LP6/A;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$u;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->C3(Lcom/auraudio/music/Activity/MainMusicActivity;)LP6/A;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$u;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/auraudio/music/Activity/MainMusicActivity;->H3(Lcom/auraudio/music/Activity/MainMusicActivity;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$u;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/MainMusicActivity;->I3(Lcom/auraudio/music/Activity/MainMusicActivity;Z)Z

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$u;->c:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 45
    .line 46
    const-wide/16 v1, 0x0

    .line 47
    .line 48
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Activity/MainMusicActivity;->L3(Lcom/auraudio/music/Activity/MainMusicActivity;J)V

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_0
    return-void
.end method
