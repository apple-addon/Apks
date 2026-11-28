.class public final synthetic Lc9/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LNj/G;Loi/l;)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    iput v0, p0, Lc9/b;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc9/b;->b:Ljava/lang/Object;

    check-cast p2, Lgi/i;

    iput-object p2, p0, Lc9/b;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p2, p0, Lc9/b;->a:I

    iput-object p1, p0, Lc9/b;->b:Ljava/lang/Object;

    iput-object p3, p0, Lc9/b;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    .line 1
    iget v0, p0, Lc9/b;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lc9/b;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lw0/F1;

    .line 9
    .line 10
    iget-object v1, v0, Lw0/F1;->a:Ljava/lang/Object;

    .line 11
    .line 12
    iget-object p0, p0, Lc9/b;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lw0/N4;

    .line 15
    .line 16
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    iget-object v1, v0, Lw0/F1;->b:Ljava/util/ArrayList;

    .line 23
    .line 24
    new-instance v2, LCk/v;

    .line 25
    .line 26
    const/16 v3, 0x8

    .line 27
    .line 28
    invoke-direct {v2, p0, v3}, LCk/v;-><init>(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    invoke-static {v1, v2}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    .line 32
    .line 33
    .line 34
    iget-object p0, v0, Lw0/F1;->c:Lz0/Q0;

    .line 35
    .line 36
    if-eqz p0, :cond_0

    .line 37
    .line 38
    invoke-interface {p0}, Lz0/Q0;->invalidate()V

    .line 39
    .line 40
    .line 41
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_0
    sget-object v0, LNj/I;->UNDISPATCHED:LNj/I;

    .line 45
    .line 46
    new-instance v1, Lm0/J;

    .line 47
    .line 48
    iget-object v2, p0, Lc9/b;->c:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v2, Lgi/i;

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    invoke-direct {v1, v2, v3}, Lm0/J;-><init>(Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 54
    .line 55
    .line 56
    const/4 v2, 0x1

    .line 57
    iget-object p0, p0, Lc9/b;->b:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p0, LNj/G;

    .line 60
    .line 61
    invoke-static {p0, v3, v0, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 62
    .line 63
    .line 64
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_1
    iget-object v0, p0, Lc9/b;->b:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v0, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 70
    .line 71
    invoke-virtual {v0}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;->invoke()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 75
    .line 76
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DELETE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 77
    .line 78
    const/4 v9, 0x0

    .line 79
    const/4 v10, 0x0

    .line 80
    iget-object p0, p0, Lc9/b;->c:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, p0

    .line 83
    check-cast v1, LN8/q;

    .line 84
    .line 85
    const-string v4, "Clear"

    .line 86
    .line 87
    const/4 v5, 0x0

    .line 88
    const/4 v6, 0x0

    .line 89
    const/4 v7, 0x0

    .line 90
    const/4 v8, 0x0

    .line 91
    const/16 v11, 0x3f0

    .line 92
    .line 93
    invoke-static/range {v1 .. v11}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 94
    .line 95
    .line 96
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 97
    .line 98
    return-object p0

    .line 99
    :pswitch_2
    iget-object v0, p0, Lc9/b;->b:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v0, Loi/l;

    .line 102
    .line 103
    iget-object p0, p0, Lc9/b;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 106
    .line 107
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    return-object p0

    .line 113
    :pswitch_3
    iget-object v0, p0, Lc9/b;->b:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v0, Loi/l;

    .line 116
    .line 117
    iget-object p0, p0, Lc9/b;->c:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast p0, Lcom/apple/android/music/icloud2/model/a$b;

    .line 120
    .line 121
    invoke-static {v0, p0}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->a(Loi/l;Lcom/apple/android/music/icloud2/model/a$b;)Lkotlin/Unit;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    return-object p0

    .line 126
    nop

    .line 127
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
