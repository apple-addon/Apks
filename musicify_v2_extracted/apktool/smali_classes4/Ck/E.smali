.class public final synthetic LCk/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LCk/E;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/E;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LCk/E;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LCk/E;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LCk/E;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LT0/A;

    .line 9
    .line 10
    invoke-static {v0}, LT0/A;->a(LT0/A;)Z

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LCk/E;->c:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, Lp1/a1;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-interface {p0}, Lp1/a1;->a()V

    .line 20
    .line 21
    .line 22
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_0
    sget v0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->e:I

    .line 26
    .line 27
    iget-object v0, p0, LCk/E;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iget-object p0, p0, LCk/E;->c:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;

    .line 42
    .line 43
    invoke-virtual {v1, v0, p0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->performAction(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;)V

    .line 44
    .line 45
    .line 46
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0

    .line 49
    :pswitch_1
    iget-object v0, p0, LCk/E;->c:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, LSa/Q;

    .line 52
    .line 53
    iget-object v0, v0, LSa/Q;->a:Ljava/io/Serializable;

    .line 54
    .line 55
    iget-object p0, p0, LCk/E;->b:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p0, Loi/l;

    .line 58
    .line 59
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_2
    iget-object v0, p0, LCk/E;->b:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, LQ5/c;

    .line 68
    .line 69
    iget-object p0, p0, LCk/E;->c:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p0, Landroid/net/ConnectivityManager;

    .line 72
    .line 73
    sget-object v1, LQ5/h;->b:Ljava/lang/Object;

    .line 74
    .line 75
    monitor-enter v1

    .line 76
    :try_start_0
    sget-object v2, LQ5/h;->c:Ljava/util/LinkedHashMap;

    .line 77
    .line 78
    invoke-interface {v2, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_1

    .line 86
    .line 87
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    sget v2, LQ5/k;->a:I

    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    sget-object v0, LQ5/h;->a:LQ5/h;

    .line 97
    .line 98
    invoke-virtual {p0, v0}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 99
    .line 100
    .line 101
    const/4 p0, 0x0

    .line 102
    sput-boolean p0, LQ5/h;->f:Z

    .line 103
    .line 104
    const/4 v0, 0x0

    .line 105
    sput-object v0, LQ5/h;->d:Landroid/net/NetworkCapabilities;

    .line 106
    .line 107
    sput-boolean p0, LQ5/h;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :catchall_0
    move-exception p0

    .line 111
    goto :goto_1

    .line 112
    :cond_1
    :goto_0
    monitor-exit v1

    .line 113
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object p0

    .line 116
    :goto_1
    monitor-exit v1

    .line 117
    throw p0

    .line 118
    :pswitch_3
    iget-object v0, p0, LCk/E;->c:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v0, LCk/K;

    .line 121
    .line 122
    iget-object v0, v0, LCk/K;->k:Lz0/C0;

    .line 123
    .line 124
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iget-object p0, p0, LCk/E;->b:Ljava/lang/Object;

    .line 129
    .line 130
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result p0

    .line 134
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    return-object p0

    .line 139
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
