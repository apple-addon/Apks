.class public Lh6/a0$a$b;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh6/a0$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lh6/a0$a;


# direct methods
.method public constructor <init>(Lh6/a0$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh6/a0$a$b;->a:Lh6/a0$a;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/tools/OnMultiClickListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onMultiClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a080f

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_2

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/auraudio/music/online/sony/SonyVipInfo;

    .line 15
    .line 16
    iget-object v0, p0, Lh6/a0$a$b;->a:Lh6/a0$a;

    .line 17
    .line 18
    iget-object v0, v0, Lh6/a0$a;->b:Lh6/a0;

    .line 19
    .line 20
    invoke-static {v0}, Lh6/a0;->z1(Lh6/a0;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/SonyUserVipData;->isPlatRenewal()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    iget-object p1, p0, Lh6/a0$a$b;->a:Lh6/a0$a;

    .line 47
    .line 48
    iget-object p1, p1, Lh6/a0$a;->b:Lh6/a0;

    .line 49
    .line 50
    invoke-static {p1}, Lh6/a0;->A1(Lh6/a0;)Landroid/app/Activity;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const v0, 0x7f130645

    .line 55
    .line 56
    .line 57
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_0
    iget-object v0, p0, Lh6/a0$a$b;->a:Lh6/a0$a;

    .line 62
    .line 63
    iget-object v0, v0, Lh6/a0$a;->b:Lh6/a0;

    .line 64
    .line 65
    invoke-static {v0}, Lh6/a0;->B1(Lh6/a0;)Landroid/widget/CheckBox;

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/tools/HibyPayTool;->getInstance()Lcom/auraudio/music/tools/HibyPayTool;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iget-object v1, p0, Lh6/a0$a$b;->a:Lh6/a0$a;

    .line 73
    .line 74
    iget-object v1, v1, Lh6/a0$a;->b:Lh6/a0;

    .line 75
    .line 76
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/tools/HibyPayTool;->requestSonyHiresPay(Landroid/app/Activity;Lcom/auraudio/music/online/sony/SonyVipInfo;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    new-instance p1, Landroid/content/Intent;

    .line 85
    .line 86
    iget-object v0, p0, Lh6/a0$a$b;->a:Lh6/a0$a;

    .line 87
    .line 88
    iget-object v0, v0, Lh6/a0$a;->b:Lh6/a0;

    .line 89
    .line 90
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const-class v1, Lcom/auraudio/music/Activity/Activity3/ChangeBindMobileActivity;

    .line 95
    .line 96
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lh6/a0$a$b;->a:Lh6/a0$a;

    .line 100
    .line 101
    iget-object v0, v0, Lh6/a0$a;->b:Lh6/a0;

    .line 102
    .line 103
    invoke-virtual {v0, p1}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 104
    .line 105
    .line 106
    :cond_2
    :goto_0
    return-void
.end method
