.class public final synthetic Lcom/auraudio/music/Activity/V0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$g;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/V0;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$g;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/V0;->a:Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$g;

    check-cast p1, Landroid/graphics/Bitmap;

    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$g;->a(Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity$g;Landroid/graphics/Bitmap;)V

    return-void
.end method
