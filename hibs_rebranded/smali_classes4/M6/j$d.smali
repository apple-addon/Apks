.class public LM6/j$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/j;->T1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/j;


# direct methods
.method public constructor <init>(LM6/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/j$d;->a:LM6/j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(LM6/j$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/j$d;->b()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic b()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/j$d;->a:LM6/j;

    .line 2
    .line 3
    invoke-static {v0}, LM6/j;->Q1(LM6/j;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onProviderChanged(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p1, p0, LM6/j$d;->a:LM6/j;

    .line 5
    .line 6
    iget-object p1, p1, LM6/j;->H:Landroid/os/Handler;

    .line 7
    .line 8
    new-instance p2, LM6/k;

    .line 9
    .line 10
    invoke-direct {p2, p0}, LM6/k;-><init>(LM6/j$d;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method
