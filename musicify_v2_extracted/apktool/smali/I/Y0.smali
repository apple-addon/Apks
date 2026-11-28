.class public final synthetic LI/Y0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LI/Y0;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget p0, p0, LI/Y0;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string p0, "null cannot be cast to non-null type kotlin.Int"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    new-instance p1, LK1/n$a;

    .line 18
    .line 19
    invoke-direct {p1, p0}, LK1/n$a;-><init>(I)V

    .line 20
    .line 21
    .line 22
    return-object p1

    .line 23
    :pswitch_0
    const-string p0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"

    .line 24
    .line 25
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    check-cast p1, Ljava/util/List;

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    invoke-interface {p1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    sget-object v0, Lz1/H;->b:LL0/u;

    .line 36
    .line 37
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    const/4 v2, 0x0

    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    :cond_0
    move-object p0, v2

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    if-eqz p0, :cond_0

    .line 49
    .line 50
    iget-object v0, v0, LL0/u;->b:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Loi/l;

    .line 53
    .line 54
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Ljava/util/List;

    .line 59
    .line 60
    :goto_0
    const/4 v0, 0x0

    .line 61
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    move-object v2, p1

    .line 68
    check-cast v2, Ljava/lang/String;

    .line 69
    .line 70
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    new-instance p1, Lz1/c;

    .line 74
    .line 75
    invoke-direct {p1, p0, v2}, Lz1/c;-><init>(Ljava/util/List;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-object p1

    .line 79
    :pswitch_1
    check-cast p1, Lgk/z;

    .line 80
    .line 81
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/VerifySMSViewKt;->j(Lgk/z;)Lkotlin/Unit;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :pswitch_2
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/AnyMapReferenceWrapper;

    .line 87
    .line 88
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/marketing/MarketingItem;->a(Lcom/apple/mediaservices/amskit/bindings/AnyMapReferenceWrapper;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0

    .line 93
    :pswitch_3
    check-cast p1, Ljava/lang/Boolean;

    .line 94
    .line 95
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 96
    .line 97
    .line 98
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 99
    .line 100
    return-object p0

    .line 101
    :pswitch_4
    check-cast p1, Lp1/I0;

    .line 102
    .line 103
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    return-object p0

    .line 109
    :pswitch_5
    check-cast p1, Ls3/a;

    .line 110
    .line 111
    const-string p0, "$this$initializer"

    .line 112
    .line 113
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    new-instance p0, LR4/c$a;

    .line 117
    .line 118
    invoke-static {p1}, Landroidx/lifecycle/U;->a(Ls3/a;)Landroidx/lifecycle/SavedStateHandle;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-direct {p0, p1}, LR4/c$a;-><init>(Landroidx/lifecycle/SavedStateHandle;)V

    .line 123
    .line 124
    .line 125
    return-object p0

    .line 126
    :pswitch_6
    check-cast p1, Landroid/content/Context;

    .line 127
    .line 128
    const-string p0, "it"

    .line 129
    .line 130
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    instance-of p0, p1, Landroid/content/ContextWrapper;

    .line 134
    .line 135
    const/4 v0, 0x0

    .line 136
    if-eqz p0, :cond_3

    .line 137
    .line 138
    check-cast p1, Landroid/content/ContextWrapper;

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_3
    move-object p1, v0

    .line 142
    :goto_1
    if-eqz p1, :cond_4

    .line 143
    .line 144
    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    :cond_4
    return-object v0

    .line 149
    :pswitch_7
    check-cast p1, LI/o;

    .line 150
    .line 151
    iget p0, p1, LI/o;->a:F

    .line 152
    .line 153
    new-instance p1, LO1/f;

    .line 154
    .line 155
    invoke-direct {p1, p0}, LO1/f;-><init>(F)V

    .line 156
    .line 157
    .line 158
    return-object p1

    .line 159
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
