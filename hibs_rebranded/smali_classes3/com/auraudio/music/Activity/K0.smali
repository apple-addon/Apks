.class public final synthetic Lcom/auraudio/music/Activity/K0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/K0;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/K0;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->y3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;Landroid/os/Message;)Z

    move-result p1

    return p1
.end method
