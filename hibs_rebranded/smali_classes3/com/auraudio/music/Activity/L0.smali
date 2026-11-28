.class public final synthetic Lcom/auraudio/music/Activity/L0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/b;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/L0;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/L0;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;

    check-cast p1, Ljava/lang/String;

    check-cast p2, Ljava/util/List;

    invoke-static {v0, p1, p2}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->x3(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method
