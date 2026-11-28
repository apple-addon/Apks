.class public final synthetic Lcom/auraudio/music/Activity/l3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

.field public final synthetic b:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

.field public final synthetic c:Landroid/widget/FrameLayout;

.field public final synthetic d:Lcom/auraudio/music/peq/view/LineView;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/widget/FrameLayout;Lcom/auraudio/music/peq/view/LineView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/l3;->a:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/l3;->b:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    iput-object p3, p0, Lcom/auraudio/music/Activity/l3;->c:Landroid/widget/FrameLayout;

    iput-object p4, p0, Lcom/auraudio/music/Activity/l3;->d:Lcom/auraudio/music/peq/view/LineView;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/l3;->a:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/l3;->b:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    iget-object v2, p0, Lcom/auraudio/music/Activity/l3;->c:Landroid/widget/FrameLayout;

    iget-object v3, p0, Lcom/auraudio/music/Activity/l3;->d:Lcom/auraudio/music/peq/view/LineView;

    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->y3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/widget/FrameLayout;Lcom/auraudio/music/peq/view/LineView;)V

    return-void
.end method
