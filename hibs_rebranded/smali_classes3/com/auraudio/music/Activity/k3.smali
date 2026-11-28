.class public final synthetic Lcom/auraudio/music/Activity/k3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

.field public final synthetic b:Landroid/widget/FrameLayout;

.field public final synthetic c:Lcom/auraudio/music/peq/view/LineView;

.field public final synthetic d:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Landroid/widget/FrameLayout;Lcom/auraudio/music/peq/view/LineView;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/k3;->a:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/k3;->b:Landroid/widget/FrameLayout;

    iput-object p3, p0, Lcom/auraudio/music/Activity/k3;->c:Lcom/auraudio/music/peq/view/LineView;

    iput-object p4, p0, Lcom/auraudio/music/Activity/k3;->d:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/k3;->a:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/k3;->b:Landroid/widget/FrameLayout;

    iget-object v2, p0, Lcom/auraudio/music/Activity/k3;->c:Lcom/auraudio/music/peq/view/LineView;

    iget-object v3, p0, Lcom/auraudio/music/Activity/k3;->d:Ljava/util/List;

    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->A3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Landroid/widget/FrameLayout;Lcom/auraudio/music/peq/view/LineView;Ljava/util/List;)V

    return-void
.end method
