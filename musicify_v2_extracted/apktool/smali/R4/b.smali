.class public final synthetic LR4/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LR4/b;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget p0, p0, LR4/b;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p0, LE1/L;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const-wide/16 v1, 0x0

    .line 10
    .line 11
    const/4 v3, 0x7

    .line 12
    invoke-direct {p0, v3, v1, v2, v0}, LE1/L;-><init>(IJLjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {p0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :pswitch_0
    sget-object p0, Lsb/d;->a:Lsb/d$b;

    .line 21
    .line 22
    const-string v0, "impl"

    .line 23
    .line 24
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sget-object v0, Lsb/d$b;->AndroidAsync:Lsb/d$b;

    .line 28
    .line 29
    if-ne p0, v0, :cond_0

    .line 30
    .line 31
    new-instance p0, Lsb/e;

    .line 32
    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    sget-object v0, Lsb/d$b;->Ktor:Lsb/d$b;

    .line 38
    .line 39
    if-ne p0, v0, :cond_1

    .line 40
    .line 41
    new-instance p0, Lsb/f;

    .line 42
    .line 43
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    new-instance p0, Lsb/g;

    .line 48
    .line 49
    invoke-direct {p0}, Lsb/g;-><init>()V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-object p0

    .line 53
    :pswitch_1
    sget-object p0, Lcom/apple/android/music/browse/m;->a:Lcom/apple/android/music/browse/m;

    .line 54
    .line 55
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 56
    .line 57
    sget-object v0, Lcom/apple/android/music/browse/m;->b:Lz0/C0;

    .line 58
    .line 59
    invoke-virtual {v0, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_2
    invoke-static {}, Lcom/apple/android/music/applecurator/AppleCuratorViewModel;->c()Landroid/os/Bundle;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :pswitch_3
    invoke-static {}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->m()Lkotlin/Unit;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0

    .line 75
    :pswitch_4
    new-instance p0, Ls3/c;

    .line 76
    .line 77
    invoke-direct {p0}, Ls3/c;-><init>()V

    .line 78
    .line 79
    .line 80
    new-instance v0, LI/Y0;

    .line 81
    .line 82
    const/4 v1, 0x2

    .line 83
    invoke-direct {v0, v1}, LI/Y0;-><init>(I)V

    .line 84
    .line 85
    .line 86
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 87
    .line 88
    const-class v2, LR4/c$a;

    .line 89
    .line 90
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {p0, v1, v0}, Ls3/c;->a(Lvi/d;Loi/l;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Ls3/c;->b()Ls3/b;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0

    .line 102
    nop

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
