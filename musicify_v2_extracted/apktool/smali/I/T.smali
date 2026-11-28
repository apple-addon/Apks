.class public final synthetic LI/T;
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
    iput p2, p0, LI/T;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI/T;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LI/T;->c:Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget-object v0, p0, LI/T;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LI/T;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LI/T;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    sget p1, Lcom/apple/android/music/profiles/CuratorLabelFragment;->c:I

    .line 17
    .line 18
    check-cast v1, Lcom/apple/android/music/profiles/CuratorLabelFragment;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    check-cast v0, Lcom/apple/android/music/profiles/W$d;

    .line 27
    .line 28
    iget-object p0, v0, Lcom/apple/android/music/profiles/W$d;->c:Lcom/apple/android/music/profiles/d0;

    .line 29
    .line 30
    iget-boolean p0, p0, Lcom/apple/android/music/profiles/d0;->h:Z

    .line 31
    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    sget-object p0, Lcom/apple/android/music/viewmodel/h;->DARK:Lcom/apple/android/music/viewmodel/h;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    sget-object p0, Lcom/apple/android/music/viewmodel/h;->LIGHT:Lcom/apple/android/music/viewmodel/h;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    sget-object p0, Lcom/apple/android/music/viewmodel/h;->AUTO:Lcom/apple/android/music/viewmodel/h;

    .line 41
    .line 42
    :goto_0
    invoke-virtual {p1, p0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setSystemBarAppearance(Lcom/apple/android/music/viewmodel/h;)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_0
    check-cast v0, LNj/O;

    .line 49
    .line 50
    check-cast p1, Ljava/lang/Throwable;

    .line 51
    .line 52
    check-cast v1, LPb/a;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    if-nez p1, :cond_2

    .line 58
    .line 59
    const-string p0, "null"

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    move-object p0, p1

    .line 63
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    if-nez p1, :cond_3

    .line 67
    .line 68
    :try_start_0
    invoke-virtual {v0}, LNj/x0;->Y()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, Lcom/apple/android/music/storeapi/model/Bag;

    .line 73
    .line 74
    iget-object p1, v1, LPb/a;->b:Lw2/a;

    .line 75
    .line 76
    if-eqz p1, :cond_4

    .line 77
    .line 78
    invoke-interface {p1, p0}, Lw2/a;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :catch_0
    move-exception p0

    .line 83
    invoke-virtual {v1, p0}, LPb/a;->a(Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_3
    invoke-virtual {v1, p1}, LPb/a;->a(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0

    .line 93
    :pswitch_1
    check-cast p1, Lz0/S;

    .line 94
    .line 95
    check-cast v1, LI/O;

    .line 96
    .line 97
    iget-object p0, v1, LI/O;->a:LB0/c;

    .line 98
    .line 99
    check-cast v0, LI/O$a;

    .line 100
    .line 101
    invoke-virtual {p0, v0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 105
    .line 106
    iget-object p1, v1, LI/O;->b:Lz0/C0;

    .line 107
    .line 108
    invoke-virtual {p1, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    new-instance p0, LI/U;

    .line 112
    .line 113
    invoke-direct {p0, v1, v0}, LI/U;-><init>(LI/O;LI/O$a;)V

    .line 114
    .line 115
    .line 116
    return-object p0

    .line 117
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
