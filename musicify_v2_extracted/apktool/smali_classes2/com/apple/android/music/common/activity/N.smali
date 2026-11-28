.class public final synthetic Lcom/apple/android/music/common/activity/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/settings/fragment/p$a;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/common/activity/N;->a:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Landroid/view/View;Z)V
    .locals 2

    .line 1
    sget-boolean v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->a1:Z

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/common/activity/N;->a:I

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p0, v0, :cond_0

    .line 7
    .line 8
    invoke-static {p2}, Lja/U;->d(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p2, :cond_5

    .line 16
    .line 17
    invoke-static {}, Lja/L0;->f()Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_1

    .line 22
    .line 23
    const p0, 0x7f0a008c

    .line 24
    .line 25
    .line 26
    invoke-static {p1, p0}, LM9/p;->a(Landroid/content/Context;I)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    const/4 p2, 0x2

    .line 31
    const/16 v1, 0x8

    .line 32
    .line 33
    if-ne p0, p2, :cond_3

    .line 34
    .line 35
    invoke-static {}, Lcom/apple/android/music/utils/i;->z()Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-nez p0, :cond_2

    .line 40
    .line 41
    instance-of p0, p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 42
    .line 43
    if-eqz p0, :cond_4

    .line 44
    .line 45
    check-cast p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 46
    .line 47
    new-instance p0, Lcom/apple/android/music/utils/K0;

    .line 48
    .line 49
    const-string p2, "korAgeVerificationUrl"

    .line 50
    .line 51
    invoke-direct {p0, p2}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object p2, p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;->W0:Ljava/lang/String;

    .line 55
    .line 56
    iput-object p2, p0, Lcom/apple/android/music/utils/K0;->c:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/activity/BaseActivity;->q0(Lcom/apple/android/music/utils/K0;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_2
    invoke-static {}, Lcom/apple/android/music/utils/i;->z()Z

    .line 63
    .line 64
    .line 65
    invoke-static {v0}, Lja/L0;->g(Z)V

    .line 66
    .line 67
    .line 68
    invoke-static {p1, v0}, Lcom/apple/android/music/utils/i;->A(Landroid/content/Context;Z)V

    .line 69
    .line 70
    .line 71
    instance-of p0, p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 72
    .line 73
    if-eqz p0, :cond_4

    .line 74
    .line 75
    check-cast p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 76
    .line 77
    invoke-virtual {p1, v1}, Lcom/apple/android/music/common/activity/BaseActivity;->A0(I)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_3
    invoke-static {v0}, Lja/L0;->g(Z)V

    .line 82
    .line 83
    .line 84
    invoke-static {p1, v0}, Lcom/apple/android/music/utils/i;->A(Landroid/content/Context;Z)V

    .line 85
    .line 86
    .line 87
    instance-of p0, p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 88
    .line 89
    if-eqz p0, :cond_4

    .line 90
    .line 91
    check-cast p1, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 92
    .line 93
    invoke-virtual {p1, v1}, Lcom/apple/android/music/common/activity/BaseActivity;->A0(I)V

    .line 94
    .line 95
    .line 96
    :cond_4
    return-void

    .line 97
    :cond_5
    const/4 p0, 0x0

    .line 98
    invoke-static {p0}, Lja/L0;->g(Z)V

    .line 99
    .line 100
    .line 101
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/i;->A(Landroid/content/Context;Z)V

    .line 102
    .line 103
    .line 104
    return-void
.end method
