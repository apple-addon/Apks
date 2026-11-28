.class public final synthetic Lcom/auraudio/music/Presenter/u3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Activity/SoundEffectPrefabsActivity$e;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/u3;->a:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/u3;->a:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    invoke-static {v0, p1, p2}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->E(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    return-void
.end method
