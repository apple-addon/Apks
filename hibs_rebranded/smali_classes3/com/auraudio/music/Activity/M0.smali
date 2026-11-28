.class public final synthetic Lcom/auraudio/music/Activity/M0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/M0;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/M0;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/M0;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/M0;->b:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->w3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
