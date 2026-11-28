.class public final synthetic Lcom/auraudio/music/Presenter/U3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:I

.field public final synthetic g:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/U3;->a:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/U3;->b:Ljava/lang/String;

    iput-object p3, p0, Lcom/auraudio/music/Presenter/U3;->c:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    iput-object p4, p0, Lcom/auraudio/music/Presenter/U3;->d:Ljava/lang/String;

    iput-object p5, p0, Lcom/auraudio/music/Presenter/U3;->e:Ljava/lang/String;

    iput p6, p0, Lcom/auraudio/music/Presenter/U3;->f:I

    iput-object p7, p0, Lcom/auraudio/music/Presenter/U3;->g:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/U3;->a:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/U3;->b:Ljava/lang/String;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/U3;->c:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    iget-object v3, p0, Lcom/auraudio/music/Presenter/U3;->d:Ljava/lang/String;

    iget-object v4, p0, Lcom/auraudio/music/Presenter/U3;->e:Ljava/lang/String;

    iget v5, p0, Lcom/auraudio/music/Presenter/U3;->f:I

    iget-object v6, p0, Lcom/auraudio/music/Presenter/U3;->g:Ljava/util/List;

    invoke-static/range {v0 .. v6}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->M(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Ljava/lang/String;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V

    return-void
.end method
