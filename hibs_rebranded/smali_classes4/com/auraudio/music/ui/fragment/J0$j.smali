.class public Lcom/auraudio/music/ui/fragment/J0$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/lyric/b$n;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/J0;->r2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/J0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/J0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$j;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$j;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    int-to-long v1, p1

    .line 4
    iput-wide v1, v0, Lcom/auraudio/music/ui/fragment/J0;->z:J

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$j;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/J0;->g2(Lcom/auraudio/music/ui/fragment/J0;Z)Z

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$j;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 23
    .line 24
    const-wide/16 v0, -0x1

    .line 25
    .line 26
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/ui/fragment/J0;->i2(Lcom/auraudio/music/ui/fragment/J0;J)J

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$j;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->j2(Lcom/auraudio/music/ui/fragment/J0;)J

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public b()V
    .locals 0

    .line 1
    return-void
.end method
