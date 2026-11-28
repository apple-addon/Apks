.class public Lcom/auraudio/music/onlinesource/tidal/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/tidal/b;->k()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/tidal/b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/b$a;->a:Lcom/auraudio/music/onlinesource/tidal/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/tidal/b$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/tidal/b$a;->b()V

    return-void
.end method

.method private synthetic b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/b$a;->a:Lcom/auraudio/music/onlinesource/tidal/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/onlinesource/tidal/b;->updateDatas()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onProviderChanged(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/b$a;->a:Lcom/auraudio/music/onlinesource/tidal/b;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/tidal/b;->b:Landroid/app/Activity;

    .line 6
    .line 7
    new-instance p2, Lm6/e;

    .line 8
    .line 9
    invoke-direct {p2, p0}, Lm6/e;-><init>(Lcom/auraudio/music/onlinesource/tidal/b$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
