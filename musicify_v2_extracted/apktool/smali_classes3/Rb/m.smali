.class public final synthetic LRb/m;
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
    iput p1, p0, LRb/m;->a:I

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
    .locals 9

    .line 1
    iget p0, p0, LRb/m;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Lw0/c4;

    .line 7
    .line 8
    sget-object v1, Lw0/b4;->a:La0/g;

    .line 9
    .line 10
    sget-object v2, Lw0/b4;->b:La0/g;

    .line 11
    .line 12
    sget-object v3, Lw0/b4;->c:La0/g;

    .line 13
    .line 14
    sget-object v4, Lw0/b4;->d:La0/g;

    .line 15
    .line 16
    sget-object v5, Lw0/b4;->f:La0/g;

    .line 17
    .line 18
    sget-object v6, Lw0/b4;->e:La0/g;

    .line 19
    .line 20
    sget-object v7, Lw0/b4;->g:La0/g;

    .line 21
    .line 22
    sget-object v8, Lw0/b4;->h:La0/g;

    .line 23
    .line 24
    invoke-direct/range {v0 .. v8}, Lw0/c4;-><init>(La0/a;La0/a;La0/a;La0/a;La0/a;La0/a;La0/a;La0/a;)V

    .line 25
    .line 26
    .line 27
    return-object v0

    .line 28
    :pswitch_0
    sget-object p0, Lw0/v;->a:Lz0/T;

    .line 29
    .line 30
    sget-object p0, Lw0/u1;->a:Lw0/u1;

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_1
    sget-object p0, Lmc/O;->a:Lmc/O;

    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lmc/O;->j()V

    .line 39
    .line 40
    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_2
    sget-object p0, Lja/L0;->a:Lja/L0;

    .line 45
    .line 46
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 51
    .line 52
    sget-object v1, Lja/L0;->d:LO2/e$a;

    .line 53
    .line 54
    invoke-virtual {p0, v1, v0}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    sget-object v1, Lja/L0;->b:LUj/d;

    .line 59
    .line 60
    sget-object v2, LQj/u0$a;->a:LE5/c;

    .line 61
    .line 62
    invoke-static {p0, v1, v2, v0}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :pswitch_3
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->g()Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :pswitch_4
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->c()Lkotlin/Unit;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0

    .line 77
    :pswitch_5
    const-string p0, "LocalAppleTypography"

    .line 78
    .line 79
    invoke-static {p0}, LRb/n;->a(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const/4 p0, 0x0

    .line 83
    throw p0

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
