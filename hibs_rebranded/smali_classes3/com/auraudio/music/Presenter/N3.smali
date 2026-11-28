.class public final synthetic Lcom/auraudio/music/Presenter/N3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;

.field public final synthetic b:LP6/A;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/N3;->a:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Presenter/N3;->b:LP6/A;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/N3;->a:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/N3;->b:LP6/A;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->w(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter$OnDialogActionCallback;LP6/A;Landroid/view/View;)V

    return-void
.end method
