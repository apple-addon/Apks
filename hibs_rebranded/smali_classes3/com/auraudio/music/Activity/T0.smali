.class public final synthetic Lcom/auraudio/music/Activity/T0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/T0;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/T0;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;

    check-cast p1, Landroid/graphics/Bitmap;

    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;->b(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$f;Landroid/graphics/Bitmap;)V

    return-void
.end method
