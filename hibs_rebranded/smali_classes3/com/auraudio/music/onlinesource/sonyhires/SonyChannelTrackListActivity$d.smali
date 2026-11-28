.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;->stopAllLoadPosition()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;)Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, -0x1

    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$f;->d(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;

    .line 21
    .line 22
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-ge v0, v1, :cond_1

    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;

    .line 33
    .line 34
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Ljava/lang/Integer;

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    const/4 v3, 0x3

    .line 49
    invoke-static {v1, v3, v2}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;->J3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;II)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v0, v0, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity$d;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 62
    .line 63
    .line 64
    return-void
.end method
