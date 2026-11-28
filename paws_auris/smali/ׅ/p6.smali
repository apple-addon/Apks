.class public final synthetic Lׅ/p6;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/window/OnBackInvokedCallback;


# instance fields
.field public final synthetic B:Ljava/lang/Object;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/p6;->В:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/p6;->B:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onBackInvoked()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/p6;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/p6;->B:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/lang/Runnable;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lׅ/p6;->B:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 17
    .line 18
    const-string v1, "$onBackInvoked"

    .line 19
    .line 20
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_1
    iget-object v0, p0, Lׅ/p6;->B:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lׅ/ac;

    .line 30
    .line 31
    invoke-virtual {v0}, Lׅ/ac;->А()V

    .line 32
    .line 33
    .line 34
    iget-object v1, v0, Lׅ/ac;->H:Lׅ/yb;

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    invoke-interface {v1, v3, v3, v2}, Lׅ/yb;->T(FFZ)V

    .line 41
    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_0
    iget-object v1, v0, Lׅ/ac;->y:Lׅ/sm0;

    .line 45
    .line 46
    iget v3, v1, Lׅ/oy;->A:I

    .line 47
    .line 48
    sub-int/2addr v3, v2

    .line 49
    :goto_0
    const/4 v2, -0x1

    .line 50
    if-ge v2, v3, :cond_2

    .line 51
    .line 52
    iget-object v2, v1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v2, [Lׅ/yb;

    .line 55
    .line 56
    aget-object v2, v2, v3

    .line 57
    .line 58
    if-eqz v2, :cond_1

    .line 59
    .line 60
    invoke-interface {v2}, Lׅ/yb;->r0()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    add-int/lit8 v3, v3, -0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    :goto_1
    invoke-virtual {v1}, Lׅ/sm0;->y()V

    .line 71
    .line 72
    .line 73
    :goto_2
    const/4 v1, 0x0

    .line 74
    iput-object v1, v0, Lׅ/ac;->H:Lׅ/yb;

    .line 75
    .line 76
    return-void

    .line 77
    :pswitch_2
    iget-object v0, p0, Lׅ/p6;->B:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v0, Lׅ/x6;

    .line 80
    .line 81
    invoke-virtual {v0}, Lׅ/x6;->р()Z

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
