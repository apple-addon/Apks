.class public final synthetic Lׅ/m6;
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
    iput p1, p0, Lׅ/m6;->В:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/m6;->B:Ljava/lang/Object;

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
    iget v0, p0, Lׅ/m6;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/m6;->B:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 9
    .line 10
    const-string v1, "$onBackInvoked"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    iget-object v0, p0, Lׅ/m6;->B:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Lׅ/zb;

    .line 22
    .line 23
    invoke-virtual {v0}, Lׅ/zb;->А()V

    .line 24
    .line 25
    .line 26
    iget-object v1, v0, Lׅ/zb;->H:Lׅ/xb;

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-interface {v1, v3, v3, v2}, Lׅ/xb;->U(FFZ)V

    .line 33
    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_0
    iget-object v1, v0, Lׅ/zb;->y:Lׅ/zl0;

    .line 37
    .line 38
    iget v3, v1, Lׅ/bx;->A:I

    .line 39
    .line 40
    sub-int/2addr v3, v2

    .line 41
    :goto_0
    const/4 v2, -0x1

    .line 42
    if-ge v2, v3, :cond_2

    .line 43
    .line 44
    iget-object v2, v1, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v2, [Lׅ/xb;

    .line 47
    .line 48
    aget-object v2, v2, v3

    .line 49
    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    invoke-interface {v2}, Lׅ/xb;->s0()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    add-int/lit8 v3, v3, -0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    :goto_1
    invoke-virtual {v1}, Lׅ/zl0;->y()V

    .line 63
    .line 64
    .line 65
    :goto_2
    const/4 v1, 0x0

    .line 66
    iput-object v1, v0, Lׅ/zb;->H:Lׅ/xb;

    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_1
    iget-object v0, p0, Lׅ/m6;->B:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v0, Lׅ/u6;

    .line 72
    .line 73
    invoke-virtual {v0}, Lׅ/u6;->P()Z

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
