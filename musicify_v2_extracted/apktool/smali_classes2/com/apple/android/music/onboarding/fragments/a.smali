.class public final Lcom/apple/android/music/onboarding/fragments/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/onboarding/fragments/a;->a:Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_3

    .line 26
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/onboarding/fragments/a;->a:Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const/4 p2, 0x0

    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    const-string v0, "needs_privacy_acceptance"

    .line 36
    .line 37
    invoke-virtual {p1, v0, p2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    move v1, p1

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    move v1, p2

    .line 44
    :goto_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_3

    .line 49
    .line 50
    const-string v0, "show_whats_new"

    .line 51
    .line 52
    invoke-virtual {p1, v0, p2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    move v0, p1

    .line 57
    goto :goto_2

    .line 58
    :cond_3
    move v0, p2

    .line 59
    :goto_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-eqz p1, :cond_4

    .line 64
    .line 65
    const-string v2, "debug_ui_mode"

    .line 66
    .line 67
    invoke-virtual {p1, v2, p2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    :cond_4
    move v2, p2

    .line 72
    const p1, 0x6c4c5e02

    .line 73
    .line 74
    .line 75
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v4, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    if-nez p1, :cond_5

    .line 87
    .line 88
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 89
    .line 90
    if-ne p2, p1, :cond_6

    .line 91
    .line 92
    :cond_5
    new-instance p2, LCk/d0;

    .line 93
    .line 94
    const/4 p1, 0x2

    .line 95
    invoke-direct {p2, p0, p1}, LCk/d0;-><init>(Ljava/lang/Object;I)V

    .line 96
    .line 97
    .line 98
    invoke-interface {v4, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    :cond_6
    move-object v3, p2

    .line 102
    check-cast v3, Loi/a;

    .line 103
    .line 104
    invoke-interface {v4}, Lz0/n;->J()V

    .line 105
    .line 106
    .line 107
    const/4 v5, 0x0

    .line 108
    invoke-static/range {v0 .. v5}, LQ9/m;->b(ZZZLoi/a;Lz0/n;I)V

    .line 109
    .line 110
    .line 111
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0
.end method
