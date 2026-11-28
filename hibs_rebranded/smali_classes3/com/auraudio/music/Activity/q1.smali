.class public final synthetic Lcom/auraudio/music/Activity/q1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/EqActivity;

.field public final synthetic b:Landroid/widget/EditText;

.field public final synthetic c:Landroid/widget/EditText;

.field public final synthetic d:Landroid/widget/EditText;

.field public final synthetic e:Landroid/widget/CheckBox;

.field public final synthetic f:Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

.field public final synthetic g:Z

.field public final synthetic h:Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;

.field public final synthetic i:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/EqActivity;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/q1;->a:Lcom/auraudio/music/Activity/EqActivity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/q1;->b:Landroid/widget/EditText;

    iput-object p3, p0, Lcom/auraudio/music/Activity/q1;->c:Landroid/widget/EditText;

    iput-object p4, p0, Lcom/auraudio/music/Activity/q1;->d:Landroid/widget/EditText;

    iput-object p5, p0, Lcom/auraudio/music/Activity/q1;->e:Landroid/widget/CheckBox;

    iput-object p6, p0, Lcom/auraudio/music/Activity/q1;->f:Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    iput-boolean p7, p0, Lcom/auraudio/music/Activity/q1;->g:Z

    iput-object p8, p0, Lcom/auraudio/music/Activity/q1;->h:Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;

    iput-object p9, p0, Lcom/auraudio/music/Activity/q1;->i:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    iput-object p10, p0, Lcom/auraudio/music/Activity/q1;->j:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/q1;->a:Lcom/auraudio/music/Activity/EqActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/q1;->b:Landroid/widget/EditText;

    iget-object v2, p0, Lcom/auraudio/music/Activity/q1;->c:Landroid/widget/EditText;

    iget-object v3, p0, Lcom/auraudio/music/Activity/q1;->d:Landroid/widget/EditText;

    iget-object v4, p0, Lcom/auraudio/music/Activity/q1;->e:Landroid/widget/CheckBox;

    iget-object v5, p0, Lcom/auraudio/music/Activity/q1;->f:Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;

    iget-boolean v6, p0, Lcom/auraudio/music/Activity/q1;->g:Z

    iget-object v7, p0, Lcom/auraudio/music/Activity/q1;->h:Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;

    iget-object v8, p0, Lcom/auraudio/music/Activity/q1;->i:Lcom/auraudio/music/soundeffect/SoundEffectConfig;

    iget-object v9, p0, Lcom/auraudio/music/Activity/q1;->j:Ljava/lang/String;

    move-object v10, p1

    invoke-static/range {v0 .. v10}, Lcom/auraudio/music/Activity/EqActivity;->k4(Lcom/auraudio/music/Activity/EqActivity;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/CheckBox;Lcom/auraudio/music/soundeffect/PluginDataManager$EqData;ZLcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;Lcom/auraudio/music/soundeffect/SoundEffectConfig;Ljava/lang/String;Landroid/view/View;)V

    return-void
.end method
