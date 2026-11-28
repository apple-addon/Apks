.class public final synthetic Lcom/auraudio/music/Activity/Y2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/PEQActivity;

.field public final synthetic b:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/PEQActivity;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/Y2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/Y2;->b:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Y2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/Y2;->b:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Activity/PEQActivity;->Z3(Lcom/auraudio/music/Activity/PEQActivity;Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$d;Landroid/view/View;)V

    return-void
.end method
