.class public Lcom/auraudio/music/onlinesource/sonyhires/d$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/onlinesource/sonyhires/d$s;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/d;->G(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic b:I

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/d$k;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/d$k;->b:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/d$k;->c:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/d$k;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/d$k;->b:I

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/d$k$a;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/d$k$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/d$k;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
