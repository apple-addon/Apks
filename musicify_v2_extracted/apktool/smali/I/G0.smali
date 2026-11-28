.class public final synthetic LI/G0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LI/G0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI/G0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LI/G0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p0, LI/G0;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LI/G0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LI/G0;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Ljava/util/List;

    .line 11
    .line 12
    new-instance v2, Lw0/p1;

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    invoke-interface {p1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    move-object v3, p0

    .line 20
    check-cast v3, Ljava/lang/Long;

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    invoke-interface {p1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    check-cast v4, Ljava/lang/Long;

    .line 28
    .line 29
    const/4 v5, 0x2

    .line 30
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    check-cast v5, Ljava/lang/Long;

    .line 35
    .line 36
    new-instance v6, Lui/f;

    .line 37
    .line 38
    const/4 v7, 0x3

    .line 39
    invoke-interface {p1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    const-string v8, "null cannot be cast to non-null type kotlin.Int"

    .line 44
    .line 45
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    check-cast v7, Ljava/lang/Integer;

    .line 49
    .line 50
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    const/4 v9, 0x4

    .line 55
    invoke-interface {p1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v9

    .line 59
    invoke-static {v9, v8}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    check-cast v9, Ljava/lang/Integer;

    .line 63
    .line 64
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 65
    .line 66
    .line 67
    move-result v9

    .line 68
    invoke-direct {v6, v7, v9, p0}, Lui/d;-><init>(III)V

    .line 69
    .line 70
    .line 71
    const/4 p0, 0x5

    .line 72
    invoke-interface {p1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-static {p0, v8}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    check-cast p0, Ljava/lang/Integer;

    .line 80
    .line 81
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    move-object v8, v1

    .line 86
    check-cast v8, Lw0/Z3;

    .line 87
    .line 88
    move-object v9, v0

    .line 89
    check-cast v9, Ljava/util/Locale;

    .line 90
    .line 91
    invoke-direct/range {v2 .. v9}, Lw0/p1;-><init>(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lui/f;ILw0/Z3;Ljava/util/Locale;)V

    .line 92
    .line 93
    .line 94
    return-object v2

    .line 95
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 96
    .line 97
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->h:I

    .line 98
    .line 99
    check-cast v1, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;

    .line 100
    .line 101
    check-cast v0, Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;

    .line 102
    .line 103
    invoke-virtual {v1, v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment;->u1(Lcom/apple/android/music/commerce/subscription/ManageSubscriptionsBaseVM;)V

    .line 104
    .line 105
    .line 106
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    return-object p0

    .line 109
    :pswitch_1
    check-cast v0, Loi/l;

    .line 110
    .line 111
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    check-cast v1, Landroidx/lifecycle/MediatorLiveData;

    .line 116
    .line 117
    invoke-virtual {v1, p0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0

    .line 123
    :pswitch_2
    check-cast p1, Lz0/S;

    .line 124
    .line 125
    new-instance p0, LI/M0;

    .line 126
    .line 127
    check-cast v1, LI/C0;

    .line 128
    .line 129
    check-cast v0, LI/C0$a;

    .line 130
    .line 131
    invoke-direct {p0, v1, v0}, LI/M0;-><init>(LI/C0;LI/C0$a;)V

    .line 132
    .line 133
    .line 134
    return-object p0

    .line 135
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
