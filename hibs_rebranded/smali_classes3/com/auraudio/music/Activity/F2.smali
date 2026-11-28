.class public final synthetic Lcom/auraudio/music/Activity/F2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/PEQActivity;

.field public final synthetic b:Lcom/auraudio/music/soundeffect/SoundEffectConfig;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/PEQActivity;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/F2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/F2;->b:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/F2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/F2;->b:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/PEQActivity;->E3(Lcom/auraudio/music/Activity/PEQActivity;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method
