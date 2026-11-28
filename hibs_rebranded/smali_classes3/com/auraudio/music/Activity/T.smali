.class public final synthetic Lcom/auraudio/music/Activity/T;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/V$c;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AudioPlayActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/AudioPlayActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/T;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    return-void
.end method


# virtual methods
.method public final a(Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/T;->a:Lcom/auraudio/music/Activity/AudioPlayActivity;

    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->N3(Lcom/auraudio/music/Activity/AudioPlayActivity;Lcom/hiby/dlna/dlnaserver/DlnaDevice;)V

    return-void
.end method
