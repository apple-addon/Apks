.class public final synthetic Lcom/auraudio/music/Presenter/y2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

.field public final synthetic b:Landroid/widget/EditText;

.field public final synthetic c:Landroid/widget/EditText;

.field public final synthetic d:Landroid/widget/EditText;

.field public final synthetic e:Landroid/widget/CheckBox;

.field public final synthetic f:Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

.field public final synthetic g:Z

.field public final synthetic h:Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;

.field public final synthetic i:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/y2;->a:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/y2;->b:Landroid/widget/EditText;

    iput-object p3, p0, Lcom/auraudio/music/Presenter/y2;->c:Landroid/widget/EditText;

    iput-object p4, p0, Lcom/auraudio/music/Presenter/y2;->d:Landroid/widget/EditText;

    iput-object p5, p0, Lcom/auraudio/music/Presenter/y2;->e:Landroid/widget/CheckBox;

    iput-object p6, p0, Lcom/auraudio/music/Presenter/y2;->f:Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    iput-boolean p7, p0, Lcom/auraudio/music/Presenter/y2;->g:Z

    iput-object p8, p0, Lcom/auraudio/music/Presenter/y2;->h:Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;

    iput-object p9, p0, Lcom/auraudio/music/Presenter/y2;->i:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    iput-object p10, p0, Lcom/auraudio/music/Presenter/y2;->j:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/y2;->a:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/y2;->b:Landroid/widget/EditText;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/y2;->c:Landroid/widget/EditText;

    iget-object v3, p0, Lcom/auraudio/music/Presenter/y2;->d:Landroid/widget/EditText;

    iget-object v4, p0, Lcom/auraudio/music/Presenter/y2;->e:Landroid/widget/CheckBox;

    iget-object v5, p0, Lcom/auraudio/music/Presenter/y2;->f:Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    iget-boolean v6, p0, Lcom/auraudio/music/Presenter/y2;->g:Z

    iget-object v7, p0, Lcom/auraudio/music/Presenter/y2;->h:Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;

    iget-object v8, p0, Lcom/auraudio/music/Presenter/y2;->i:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    iget-object v9, p0, Lcom/auraudio/music/Presenter/y2;->j:Ljava/lang/String;

    move-object v10, p1

    invoke-static/range {v0 .. v10}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->i(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Landroid/view/View;)V

    return-void
.end method
