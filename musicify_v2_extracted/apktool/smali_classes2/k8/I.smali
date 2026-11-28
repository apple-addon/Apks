.class public final synthetic Lk8/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lk8/I;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lk8/I;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lk8/I;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lk8/I;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v0, p0, Lk8/I;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lk8/I;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lk8/I;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, Lk8/I;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast p1, Lmh/o;

    .line 13
    .line 14
    const-string p0, "$this$hazeEffect"

    .line 15
    .line 16
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sget-object p0, Lla/b;->a:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {p1}, Lmh/o;->G1()V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1}, Lmh/o;->J0()V

    .line 25
    .line 26
    .line 27
    check-cast v2, Lmh/p;

    .line 28
    .line 29
    invoke-interface {p1, v2}, Lmh/o;->j1(Lmh/p;)V

    .line 30
    .line 31
    .line 32
    check-cast v1, Ljava/util/List;

    .line 33
    .line 34
    invoke-interface {p1, v1}, Lmh/o;->y(Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    check-cast v0, LV0/d0;

    .line 38
    .line 39
    const-string p0, "brush"

    .line 40
    .line 41
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    new-instance p0, Lmh/q$a;

    .line 45
    .line 46
    invoke-direct {p0, v0}, Lmh/q$a;-><init>(LV0/v;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1, p0}, Lmh/o;->l0(Lmh/q$a;)V

    .line 50
    .line 51
    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Ticket;

    .line 56
    .line 57
    const-string p0, "ticket"

    .line 58
    .line 59
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Ticket;->getUrl()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-eqz p0, :cond_0

    .line 67
    .line 68
    check-cast v2, Loi/l;

    .line 69
    .line 70
    invoke-interface {v2, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 74
    .line 75
    check-cast v1, Lz0/t0;

    .line 76
    .line 77
    invoke-interface {v1, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 81
    .line 82
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Ticket;->getVendor()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Ticket;->getVendor()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    move-object v2, v0

    .line 93
    check-cast v2, LN8/q;

    .line 94
    .line 95
    const/4 v10, 0x0

    .line 96
    const/4 v11, 0x0

    .line 97
    const/4 v7, 0x0

    .line 98
    const/4 v8, 0x0

    .line 99
    const/4 v9, 0x0

    .line 100
    const/16 v12, 0x3e0

    .line 101
    .line 102
    invoke-static/range {v2 .. v12}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 103
    .line 104
    .line 105
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    return-object p0

    .line 108
    nop

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
