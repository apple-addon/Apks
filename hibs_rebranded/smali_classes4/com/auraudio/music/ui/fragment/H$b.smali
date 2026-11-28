.class public Lcom/auraudio/music/ui/fragment/H$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/H;->L3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/H;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/H;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H$b;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H$b;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/H;->q2(Lcom/auraudio/music/ui/fragment/H;)LP6/A;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H$b;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 11
    .line 12
    iget-object v0, p1, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 13
    .line 14
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/H;->t2(Lcom/auraudio/music/ui/fragment/H;Landroid/content/Context;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H$b;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 21
    .line 22
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/H;->u2(Lcom/auraudio/music/ui/fragment/H;Landroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H$b;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/H;->v2(Lcom/auraudio/music/ui/fragment/H;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/H$b;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/H;->p2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    new-instance v0, LH4/D;

    .line 56
    .line 57
    sget-object v1, LH4/D;->u:Ljava/lang/String;

    .line 58
    .line 59
    const/16 v2, 0x24

    .line 60
    .line 61
    invoke-direct {v0, v1, v2}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$b;->a:Lcom/auraudio/music/ui/fragment/H;

    .line 72
    .line 73
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    const-string v1, "usb_audio_access_is_open"

    .line 78
    .line 79
    const/4 v2, 0x1

    .line 80
    invoke-virtual {p1, v1, v2, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 81
    .line 82
    .line 83
    :cond_1
    return-void
.end method
