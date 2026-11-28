.class public final Lmc/O$f$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lmc/O$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.widget.WidgetHelper$refreshWidgetUI$1$1"
    f = "WidgetHelper.kt"
    l = {
        0x165,
        0x166,
        0x167,
        0x168,
        0x169,
        0x16a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lmc/O$f$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lmc/O$f$a;->b:Landroid/content/Context;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lmc/O$f$a;

    .line 2
    .line 3
    iget-object p0, p0, Lmc/O$f$a;->b:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lmc/O$f$a;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lmc/O$f$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lmc/O$f$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lmc/O$f$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lmc/O$f$a;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lmc/O$f$a;->b:Landroid/content/Context;

    .line 6
    .line 7
    packed-switch v1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 13
    .line 14
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :pswitch_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_6

    .line 22
    :pswitch_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_4

    .line 26
    :pswitch_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    goto :goto_3

    .line 30
    :pswitch_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :pswitch_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :pswitch_5
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :pswitch_6
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    sget-object p1, Lmc/O;->a:Lmc/O;

    .line 46
    .line 47
    sget-object p1, Lnc/d;->c:Lnc/d;

    .line 48
    .line 49
    const/4 v1, 0x1

    .line 50
    iput v1, p0, Lmc/O$f$a;->a:I

    .line 51
    .line 52
    invoke-static {p1, v2, p0}, LZ2/i0;->b(LZ2/f0;Landroid/content/Context;Lgi/c;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-ne p1, v0, :cond_0

    .line 57
    .line 58
    goto :goto_5

    .line 59
    :cond_0
    :goto_0
    sget-object p1, Lqc/c;->c:Lqc/c;

    .line 60
    .line 61
    const/4 v1, 0x2

    .line 62
    iput v1, p0, Lmc/O$f$a;->a:I

    .line 63
    .line 64
    invoke-static {p1, v2, p0}, LZ2/i0;->b(LZ2/f0;Landroid/content/Context;Lgi/c;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-ne p1, v0, :cond_1

    .line 69
    .line 70
    goto :goto_5

    .line 71
    :cond_1
    :goto_1
    sget-object p1, Ltc/d;->c:Ltc/d;

    .line 72
    .line 73
    const/4 v1, 0x3

    .line 74
    iput v1, p0, Lmc/O$f$a;->a:I

    .line 75
    .line 76
    invoke-static {p1, v2, p0}, LZ2/i0;->b(LZ2/f0;Landroid/content/Context;Lgi/c;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-ne p1, v0, :cond_2

    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_2
    :goto_2
    sget-object p1, Luc/e;->c:Luc/e;

    .line 84
    .line 85
    const/4 v1, 0x4

    .line 86
    iput v1, p0, Lmc/O$f$a;->a:I

    .line 87
    .line 88
    invoke-static {p1, v2, p0}, LZ2/i0;->b(LZ2/f0;Landroid/content/Context;Lgi/c;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    if-ne p1, v0, :cond_3

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_3
    :goto_3
    sget-object p1, Lvc/g;->c:Lvc/g;

    .line 96
    .line 97
    const/4 v1, 0x5

    .line 98
    iput v1, p0, Lmc/O$f$a;->a:I

    .line 99
    .line 100
    invoke-static {p1, v2, p0}, LZ2/i0;->b(LZ2/f0;Landroid/content/Context;Lgi/c;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    if-ne p1, v0, :cond_4

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_4
    :goto_4
    sget-object p1, Lrc/d;->c:Lrc/d;

    .line 108
    .line 109
    const/4 v1, 0x6

    .line 110
    iput v1, p0, Lmc/O$f$a;->a:I

    .line 111
    .line 112
    invoke-static {p1, v2, p0}, LZ2/i0;->b(LZ2/f0;Landroid/content/Context;Lgi/c;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    if-ne p0, v0, :cond_5

    .line 117
    .line 118
    :goto_5
    return-object v0

    .line 119
    :cond_5
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 120
    .line 121
    return-object p0

    .line 122
    nop

    .line 123
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
