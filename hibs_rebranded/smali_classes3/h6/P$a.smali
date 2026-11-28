.class public Lh6/P$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh6/P;->j()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lh6/P;


# direct methods
.method public constructor <init>(Lh6/P;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh6/P$a;->a:Lh6/P;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lh6/P$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lh6/P$a;->b()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lh6/P$a;->a:Lh6/P;

    .line 2
    .line 3
    invoke-virtual {v0}, Lh6/P;->updateDatas()V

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
    iget-object p1, p0, Lh6/P$a;->a:Lh6/P;

    .line 4
    .line 5
    iget-object p1, p1, Lh6/P;->b:Landroid/app/Activity;

    .line 6
    .line 7
    new-instance p2, Lh6/O;

    .line 8
    .line 9
    invoke-direct {p2, p0}, Lh6/O;-><init>(Lh6/P$a;)V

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
