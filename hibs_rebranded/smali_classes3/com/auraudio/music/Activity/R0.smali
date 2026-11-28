.class public final synthetic Lcom/auraudio/music/Activity/R0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$e;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/R0;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$e;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/R0;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$e;

    check-cast p1, Landroid/graphics/Bitmap;

    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$e;->a(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$e;Landroid/graphics/Bitmap;)V

    return-void
.end method
