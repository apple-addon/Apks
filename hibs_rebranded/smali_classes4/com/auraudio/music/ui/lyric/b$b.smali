.class public Lcom/auraudio/music/ui/lyric/b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/lyric/a$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/lyric/b;->a0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/lyric/b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/lyric/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/b$b;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b$b;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/ui/lyric/b;->y(Lcom/auraudio/music/ui/lyric/b;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLoadFinish(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/b$b;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/lyric/b;->p(Lcom/auraudio/music/ui/lyric/b;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->AUTO_MATCH:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/ui/lyric/b$b;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 17
    .line 18
    invoke-static {v2}, Lcom/auraudio/music/ui/lyric/b;->p(Lcom/auraudio/music/ui/lyric/b;)Landroid/app/Activity;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const/4 v3, 0x2

    .line 23
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b$b;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 30
    .line 31
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/lyric/b;->w(Lcom/auraudio/music/ui/lyric/b;I)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/b$b;->a:Lcom/auraudio/music/ui/lyric/b;

    .line 38
    .line 39
    invoke-static {p1}, Lcom/auraudio/music/ui/lyric/b;->x(Lcom/auraudio/music/ui/lyric/b;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method
