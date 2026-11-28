.class public final synthetic Lcom/hiby/music/sdk/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/hiby/music/sdk/MediaPlayer;


# direct methods
.method public synthetic constructor <init>(Lcom/hiby/music/sdk/MediaPlayer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/hiby/music/sdk/a;->a:Lcom/hiby/music/sdk/MediaPlayer;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/a;->a:Lcom/hiby/music/sdk/MediaPlayer;

    invoke-static {v0}, Lcom/hiby/music/sdk/MediaPlayer;->a(Lcom/hiby/music/sdk/MediaPlayer;)V

    return-void
.end method
