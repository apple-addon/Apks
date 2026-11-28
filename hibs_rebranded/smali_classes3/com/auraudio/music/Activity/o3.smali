.class public final synthetic Lcom/auraudio/music/Activity/o3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

.field public final synthetic b:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/o3;->a:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/o3;->b:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/o3;->a:Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/o3;->b:Ljava/util/List;

    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;->u3(Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity;Ljava/util/List;)V

    return-void
.end method
