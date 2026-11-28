.class public final synthetic Lcom/auraudio/music/Activity/w0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/w0;->a:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    iput-boolean p2, p0, Lcom/auraudio/music/Activity/w0;->b:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/w0;->a:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    iget-boolean v1, p0, Lcom/auraudio/music/Activity/w0;->b:Z

    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->w3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;Z)V

    return-void
.end method
