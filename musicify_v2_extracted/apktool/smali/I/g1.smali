.class public final synthetic LI/g1;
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
    iput p1, p0, LI/g1;->a:I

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
    .locals 4

    .line 1
    iget p0, p0, LI/g1;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string p0, "null cannot be cast to non-null type kotlin.Float"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/lang/Float;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    new-instance p1, LK1/a;

    .line 18
    .line 19
    invoke-direct {p1, p0}, LK1/a;-><init>(F)V

    .line 20
    .line 21
    .line 22
    return-object p1

    .line 23
    :pswitch_0
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;->a(Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :pswitch_1
    check-cast p1, Ljava/lang/Throwable;

    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_2
    check-cast p1, Lo5/a;

    .line 36
    .line 37
    const-string p0, "_connection"

    .line 38
    .line 39
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string p0, "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)"

    .line 43
    .line 44
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    :try_start_0
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 49
    .line 50
    .line 51
    invoke-static {p1}, LD0/n;->g(Lo5/a;)I

    .line 52
    .line 53
    .line 54
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 56
    .line 57
    .line 58
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :catchall_0
    move-exception p1

    .line 64
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 65
    .line 66
    .line 67
    throw p1

    .line 68
    :pswitch_3
    check-cast p1, LS0/f;

    .line 69
    .line 70
    const-string p0, "$this$drawWithCache"

    .line 71
    .line 72
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    new-instance p0, LDc/a;

    .line 76
    .line 77
    const/4 v0, 0x4

    .line 78
    invoke-direct {p0, v0}, LDc/a;-><init>(I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, p0}, LS0/f;->b(Loi/l;)Llh/f;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :pswitch_4
    check-cast p1, Ljava/lang/Throwable;

    .line 87
    .line 88
    invoke-static {p1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->r(Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0

    .line 93
    :pswitch_5
    check-cast p1, Ljava/lang/Boolean;

    .line 94
    .line 95
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 96
    .line 97
    .line 98
    move-result p0

    .line 99
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->g(Z)Lkotlin/Unit;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0

    .line 104
    :pswitch_6
    sget-object p0, LM0/n;->c:Ljava/lang/Object;

    .line 105
    .line 106
    monitor-enter p0

    .line 107
    :try_start_1
    sget-object v0, LM0/n;->i:Ljava/lang/Object;

    .line 108
    .line 109
    move-object v1, v0

    .line 110
    check-cast v1, Ljava/util/Collection;

    .line 111
    .line 112
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    const/4 v2, 0x0

    .line 117
    :goto_0
    if-ge v2, v1, :cond_0

    .line 118
    .line 119
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    check-cast v3, Loi/l;

    .line 124
    .line 125
    invoke-interface {v3, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 126
    .line 127
    .line 128
    add-int/lit8 v2, v2, 0x1

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :catchall_1
    move-exception p1

    .line 132
    goto :goto_1

    .line 133
    :cond_0
    monitor-exit p0

    .line 134
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object p0

    .line 137
    :goto_1
    monitor-exit p0

    .line 138
    throw p1

    .line 139
    :pswitch_7
    check-cast p1, LU0/d;

    .line 140
    .line 141
    new-instance p0, LI/r;

    .line 142
    .line 143
    iget v0, p1, LU0/d;->a:F

    .line 144
    .line 145
    iget v1, p1, LU0/d;->d:F

    .line 146
    .line 147
    iget v2, p1, LU0/d;->b:F

    .line 148
    .line 149
    iget p1, p1, LU0/d;->c:F

    .line 150
    .line 151
    invoke-direct {p0, v0, v2, p1, v1}, LI/r;-><init>(FFFF)V

    .line 152
    .line 153
    .line 154
    return-object p0

    .line 155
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
