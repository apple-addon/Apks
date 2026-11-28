.class public LM6/K0$r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM6/K0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "r"
.end annotation


# instance fields
.field public final synthetic a:LM6/K0;


# direct methods
.method public constructor <init>(LM6/K0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/K0$r;->a:LM6/K0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LM6/K0;LM6/K0$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LM6/K0$r;-><init>(LM6/K0;)V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, LM6/K0$r;->a:LM6/K0;

    .line 2
    .line 3
    invoke-static {p1}, LM6/K0;->G1(LM6/K0;)Lcom/kyleduo/switchbutton/SwitchButton;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, LM6/K0$r;->a:LM6/K0;

    .line 12
    .line 13
    invoke-static {v0}, LM6/K0;->H1(LM6/K0;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isWifiConnected(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, LM6/K0$r;->a:LM6/K0;

    .line 22
    .line 23
    invoke-static {v1}, LM6/K0;->H1(LM6/K0;)Landroid/app/Activity;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1}, Lcom/hiby/music/smartlink/client/ServerDiscoverUtil;->isBleEnable(Landroid/content/Context;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    if-nez v0, :cond_2

    .line 39
    .line 40
    if-nez v1, :cond_2

    .line 41
    .line 42
    iget-object p1, p0, LM6/K0$r;->a:LM6/K0;

    .line 43
    .line 44
    invoke-static {p1}, LM6/K0;->H1(LM6/K0;)Landroid/app/Activity;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const v0, 0x7f1307b5

    .line 49
    .line 50
    .line 51
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    :goto_0
    iget-object v0, p0, LM6/K0$r;->a:LM6/K0;

    .line 56
    .line 57
    xor-int/lit8 p1, p1, 0x1

    .line 58
    .line 59
    invoke-static {v0, p1}, LM6/K0;->M1(LM6/K0;Z)V

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_1
    return-void
.end method
