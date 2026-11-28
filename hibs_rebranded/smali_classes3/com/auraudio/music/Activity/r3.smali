.class public final synthetic Lcom/auraudio/music/Activity/r3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;

.field public final synthetic b:Lcom/auraudio/music/soundeffect/SoundEffectConfig;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/r3;->a:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;

    iput-object p2, p0, Lcom/auraudio/music/Activity/r3;->b:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/r3;->a:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;

    iget-object v1, p0, Lcom/auraudio/music/Activity/r3;->b:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;->m(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$a;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Landroid/view/View;)V

    return-void
.end method
