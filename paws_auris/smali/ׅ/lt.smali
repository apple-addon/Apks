.class public final Lׅ/lt;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/nk0;


# instance fields
.field public final A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/lt;->B:I

    iput-object p1, p0, Lׅ/lt;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/lt;->X:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/pk0;)V
    .locals 2

    const/4 v0, 0x2

    iput v0, p0, Lׅ/lt;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lׅ/lt;->A:Ljava/lang/Object;

    .line 4
    sget-object v0, Lׅ/ul;->А:Lׅ/ul;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    .line 5
    iget-object v1, v0, Lׅ/ul;->В:Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lׅ/sl;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, v1}, Lׅ/ul;->В(Ljava/lang/Class;[Ljava/lang/reflect/Method;)Lׅ/sl;

    move-result-object v1

    .line 7
    :goto_0
    iput-object v1, p0, Lׅ/lt;->X:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final В(Lׅ/qk0;Lׅ/ik0;)V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/lt;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/lt;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/sl;

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/lt;->A:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lׅ/pk0;

    .line 13
    .line 14
    iget-object v0, v0, Lׅ/sl;->В:Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Ljava/util/List;

    .line 21
    .line 22
    invoke-static {v2, p1, p2, v1}, Lׅ/sl;->В(Ljava/util/List;Lׅ/qk0;Lׅ/ik0;Lׅ/pk0;)V

    .line 23
    .line 24
    .line 25
    sget-object v2, Lׅ/ik0;->ON_ANY:Lׅ/ik0;

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Ljava/util/List;

    .line 32
    .line 33
    invoke-static {v0, p1, p2, v1}, Lׅ/sl;->В(Ljava/util/List;Lׅ/qk0;Lׅ/ik0;Lׅ/pk0;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_0
    sget-object p1, Lׅ/ik0;->ON_START:Lׅ/ik0;

    .line 38
    .line 39
    if-ne p2, p1, :cond_0

    .line 40
    .line 41
    iget-object p1, p0, Lׅ/lt;->A:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Lׅ/kk0;

    .line 44
    .line 45
    invoke-virtual {p1, p0}, Lׅ/kk0;->B(Lׅ/pk0;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lׅ/lt;->X:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p1, Lׅ/pm1;

    .line 51
    .line 52
    invoke-virtual {p1}, Lׅ/pm1;->A()V

    .line 53
    .line 54
    .line 55
    :cond_0
    return-void

    .line 56
    :pswitch_1
    iget-object v0, p0, Lׅ/lt;->A:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Lׅ/xz;

    .line 59
    .line 60
    sget-object v1, Lׅ/kt;->В:[I

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    aget v1, v1, v2

    .line 67
    .line 68
    packed-switch v1, :pswitch_data_1

    .line 69
    .line 70
    .line 71
    new-instance p1, Lׅ/qn;

    .line 72
    .line 73
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 74
    .line 75
    .line 76
    throw p1

    .line 77
    :pswitch_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 78
    .line 79
    const-string p2, "ON_ANY must not been send by anybody"

    .line 80
    .line 81
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p1

    .line 85
    :pswitch_3
    invoke-static {}, Lׅ/cm2;->f()Landroid/os/Handler;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    new-instance v2, Lׅ/zz;

    .line 90
    .line 91
    const/4 v3, 0x0

    .line 92
    invoke-direct {v2, v3}, Lׅ/zz;-><init>(I)V

    .line 93
    .line 94
    .line 95
    const-wide/16 v3, 0x1f4

    .line 96
    .line 97
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 98
    .line 99
    .line 100
    iget-object v1, v0, Lׅ/xz;->B:Lׅ/kk0;

    .line 101
    .line 102
    invoke-virtual {v1, v0}, Lׅ/kk0;->B(Lׅ/pk0;)V

    .line 103
    .line 104
    .line 105
    :pswitch_4
    iget-object v0, p0, Lׅ/lt;->X:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v0, Lׅ/nk0;

    .line 108
    .line 109
    if-eqz v0, :cond_1

    .line 110
    .line 111
    invoke-interface {v0, p1, p2}, Lׅ/nk0;->В(Lׅ/qk0;Lׅ/ik0;)V

    .line 112
    .line 113
    .line 114
    :cond_1
    return-void

    .line 115
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_2
    .end packed-switch
.end method
