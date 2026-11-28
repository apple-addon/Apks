.class public final synthetic LBa/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LBa/N;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBa/N;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LBa/N;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LBa/N;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Ll0/t0;

    .line 9
    .line 10
    iget-object p0, v0, Ll0/t0;->a:Landroid/view/View;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v0, "input_method"

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const-string v0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"

    .line 23
    .line 24
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast p0, Landroid/view/inputmethod/InputMethodManager;

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_0
    check-cast v0, LU/L;

    .line 31
    .line 32
    iget-object p0, v0, LU/L;->i:LO/D;

    .line 33
    .line 34
    invoke-virtual {p0}, LO/D;->b()Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :pswitch_1
    check-cast v0, Lcom/apple/android/music/social/fragments/SocialUpsellFragment;

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 46
    .line 47
    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0

    .line 51
    :pswitch_2
    sget p0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->f:I

    .line 52
    .line 53
    sget-object p0, Lcom/apple/android/music/settings2/model/a;->CELLULAR:Lcom/apple/android/music/settings2/model/a;

    .line 54
    .line 55
    check-cast v0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;

    .line 56
    .line 57
    invoke-virtual {v0, p0}, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->s1(Lcom/apple/android/music/settings2/model/a;)V

    .line 58
    .line 59
    .line 60
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0

    .line 63
    :pswitch_3
    check-cast v0, LX/d;

    .line 64
    .line 65
    iget-object p0, v0, LX/U;->u:Lz0/M;

    .line 66
    .line 67
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    check-cast p0, Ljava/lang/Number;

    .line 72
    .line 73
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0

    .line 82
    :pswitch_4
    const/4 p0, 0x0

    .line 83
    check-cast v0, Lm0/q;

    .line 84
    .line 85
    invoke-virtual {v0, p0, p0}, Lm0/q;->p(ZZ)Lm0/e;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    :pswitch_5
    sget-object p0, Lja/c;->a:Lja/c;

    .line 91
    .line 92
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 100
    .line 101
    sget-object v2, Lja/c;->C:LO2/e$a;

    .line 102
    .line 103
    invoke-virtual {p0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    sget-object p0, LSb/T4;->NONE:LSb/T4;

    .line 107
    .line 108
    check-cast v0, Lz0/t0;

    .line 109
    .line 110
    invoke-interface {v0, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object p0

    .line 116
    :pswitch_6
    check-cast v0, LK1/k;

    .line 117
    .line 118
    return-object v0

    .line 119
    :pswitch_7
    const p0, 0x7f0a008c

    .line 120
    .line 121
    .line 122
    const/4 v1, 0x0

    .line 123
    check-cast v0, Landroid/content/Context;

    .line 124
    .line 125
    const/4 v2, 0x6

    .line 126
    invoke-static {v0, p0, v1, v2}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 127
    .line 128
    .line 129
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    .line 131
    return-object p0

    .line 132
    nop

    .line 133
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
