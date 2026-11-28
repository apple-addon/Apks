.class public final synthetic LF7/o;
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
    iput p2, p0, LF7/o;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LF7/o;->b:Ljava/lang/Object;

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
    .locals 7

    .line 1
    iget-object v0, p0, LF7/o;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LF7/o;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lz0/q0;

    .line 9
    .line 10
    invoke-interface {v0}, Lz0/q0;->a()F

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :pswitch_0
    sget p0, Lw7/i0;->a:I

    .line 20
    .line 21
    check-cast v0, Loi/a;

    .line 22
    .line 23
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_1
    check-cast v0, LU/L;

    .line 30
    .line 31
    invoke-virtual {v0}, LU/L;->h()I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-nez p0, :cond_0

    .line 36
    .line 37
    invoke-virtual {v0}, LU/L;->i()I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    int-to-float p0, p0

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const p0, 0x7f7fffff    # Float.MAX_VALUE

    .line 44
    .line 45
    .line 46
    :goto_0
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :pswitch_2
    check-cast v0, Lla/v0;

    .line 52
    .line 53
    iget-object p0, v0, Lla/v0;->i:Loi/a;

    .line 54
    .line 55
    if-eqz p0, :cond_1

    .line 56
    .line 57
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0

    .line 63
    :pswitch_3
    check-cast v0, Landroidx/room/a$a;

    .line 64
    .line 65
    const-string p0, ":memory:"

    .line 66
    .line 67
    invoke-virtual {v0, p0}, Landroidx/room/a$a;->a(Ljava/lang/String;)Lo5/a;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :pswitch_4
    sget p0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 73
    .line 74
    check-cast v0, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 75
    .line 76
    invoke-static {v0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    const/4 v4, 0x0

    .line 81
    const/4 v5, 0x0

    .line 82
    const v2, 0x7f0a0a11

    .line 83
    .line 84
    .line 85
    const/4 v3, 0x0

    .line 86
    const/16 v6, 0xe

    .line 87
    .line 88
    invoke-static/range {v1 .. v6}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 89
    .line 90
    .line 91
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0

    .line 94
    :pswitch_5
    check-cast v0, Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 95
    .line 96
    invoke-virtual {v0}, Lcom/apple/android/music/account/DialogConnectorViewModel;->hideAMSAuthWithType()V

    .line 97
    .line 98
    .line 99
    sget-object p0, Lcom/apple/android/music/utils/W;->a:LPj/c;

    .line 100
    .line 101
    sget-object p0, Lcom/apple/android/music/utils/O;->a:Lcom/apple/android/music/utils/O;

    .line 102
    .line 103
    invoke-static {p0}, Lcom/apple/android/music/utils/W;->a(Lcom/apple/android/music/utils/V;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Lcom/apple/android/music/account/DialogConnectorViewModel;->cancelAction()V

    .line 107
    .line 108
    .line 109
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 110
    .line 111
    return-object p0

    .line 112
    :pswitch_6
    check-cast v0, LO4/E;

    .line 113
    .line 114
    iget-object p0, v0, LO4/E;->a:Ljava/lang/String;

    .line 115
    .line 116
    if-eqz p0, :cond_2

    .line 117
    .line 118
    sget-object v0, LO4/E;->v:LGj/n;

    .line 119
    .line 120
    invoke-virtual {v0, p0}, LGj/n;->e(Ljava/lang/CharSequence;)Z

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    if-eqz p0, :cond_2

    .line 125
    .line 126
    const/4 p0, 0x1

    .line 127
    goto :goto_1

    .line 128
    :cond_2
    const/4 p0, 0x0

    .line 129
    :goto_1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    return-object p0

    .line 134
    :pswitch_7
    check-cast v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 135
    .line 136
    invoke-static {v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->c(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/x0;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0

    .line 141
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
