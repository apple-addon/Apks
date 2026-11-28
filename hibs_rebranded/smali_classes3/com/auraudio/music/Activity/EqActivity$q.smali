.class public Lcom/auraudio/music/Activity/EqActivity$q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemSelectedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/EqActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "q"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/EqActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/EqActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$q;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$q;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/EqActivity;->u4(Lcom/auraudio/music/Activity/EqActivity;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eq p1, p3, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity$q;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 10
    .line 11
    invoke-static {p2}, Lcom/auraudio/music/Activity/EqActivity;->y4(Lcom/auraudio/music/Activity/EqActivity;)[F

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object p4, p0, Lcom/auraudio/music/Activity/EqActivity$q;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 16
    .line 17
    invoke-static {p1, p2, p4}, Lcom/auraudio/music/tools/Util;->saveprogress(I[FLandroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$q;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 21
    .line 22
    invoke-static {p3, p1}, Lcom/auraudio/music/tools/Util;->getprogress(ILandroid/content/Context;)[F

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/EqActivity;->z4(Lcom/auraudio/music/Activity/EqActivity;[F)[F

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity$q;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 34
    .line 35
    invoke-static {p2}, Lcom/auraudio/music/Activity/EqActivity;->y4(Lcom/auraudio/music/Activity/EqActivity;)[F

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    const-string p4, "preset"

    .line 40
    .line 41
    invoke-virtual {p1, p4, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setEqualizerGain(Ljava/lang/String;[F)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity$q;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 49
    .line 50
    invoke-virtual {p1, p4, p3, p2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$q;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 54
    .line 55
    invoke-static {p1}, Lcom/auraudio/music/Activity/EqActivity;->A4(Lcom/auraudio/music/Activity/EqActivity;)Lcom/kyleduo/switchbutton/SwitchButton;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_1

    .line 64
    .line 65
    new-instance p1, Landroid/content/Intent;

    .line 66
    .line 67
    const-string p2, "eq_state_change"

    .line 68
    .line 69
    invoke-direct {p1, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object p2, p0, Lcom/auraudio/music/Activity/EqActivity$q;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 73
    .line 74
    invoke-static {p2}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p2, p1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$q;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 83
    .line 84
    invoke-static {p3, p1}, Lcom/auraudio/music/tools/Util;->getprogress(ILandroid/content/Context;)[F

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/EqActivity;->z4(Lcom/auraudio/music/Activity/EqActivity;[F)[F

    .line 89
    .line 90
    .line 91
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$q;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 92
    .line 93
    invoke-static {p1}, Lcom/auraudio/music/Activity/EqActivity;->y4(Lcom/auraudio/music/Activity/EqActivity;)[F

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-virtual {p1, p2}, Lcom/auraudio/music/Activity/EqActivity;->f6([F)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public onNothingSelected(Landroid/widget/AdapterView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;)V"
        }
    .end annotation

    return-void
.end method
