.class public final synthetic Lcom/auraudio/music/Presenter/q3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

.field public final synthetic b:Landroid/widget/EditText;

.field public final synthetic c:Landroid/widget/EditText;

.field public final synthetic d:Landroid/widget/EditText;

.field public final synthetic e:Landroid/widget/CheckBox;

.field public final synthetic f:Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;

.field public final synthetic g:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

.field public final synthetic h:Z

.field public final synthetic i:Landroid/app/Dialog;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;Lcom/auraudio/music/soundeffect/SoundEffectConfig;ZLandroid/app/Dialog;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/q3;->a:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/q3;->b:Landroid/widget/EditText;

    iput-object p3, p0, Lcom/auraudio/music/Presenter/q3;->c:Landroid/widget/EditText;

    iput-object p4, p0, Lcom/auraudio/music/Presenter/q3;->d:Landroid/widget/EditText;

    iput-object p5, p0, Lcom/auraudio/music/Presenter/q3;->e:Landroid/widget/CheckBox;

    iput-object p6, p0, Lcom/auraudio/music/Presenter/q3;->f:Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;

    iput-object p7, p0, Lcom/auraudio/music/Presenter/q3;->g:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    iput-boolean p8, p0, Lcom/auraudio/music/Presenter/q3;->h:Z

    iput-object p9, p0, Lcom/auraudio/music/Presenter/q3;->i:Landroid/app/Dialog;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/q3;->a:Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/q3;->b:Landroid/widget/EditText;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/q3;->c:Landroid/widget/EditText;

    iget-object v3, p0, Lcom/auraudio/music/Presenter/q3;->d:Landroid/widget/EditText;

    iget-object v4, p0, Lcom/auraudio/music/Presenter/q3;->e:Landroid/widget/CheckBox;

    iget-object v5, p0, Lcom/auraudio/music/Presenter/q3;->f:Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;

    iget-object v6, p0, Lcom/auraudio/music/Presenter/q3;->g:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    iget-boolean v7, p0, Lcom/auraudio/music/Presenter/q3;->h:Z

    iget-object v8, p0, Lcom/auraudio/music/Presenter/q3;->i:Landroid/app/Dialog;

    move-object v9, p1

    invoke-static/range {v0 .. v9}, Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;->h(Lcom/auraudio/music/Presenter/SoundEffectPrefabsPresenter;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$BaseData;Lcom/auraudio/music/soundeffect/SoundEffectConfig;ZLandroid/app/Dialog;Landroid/view/View;)V

    return-void
.end method
