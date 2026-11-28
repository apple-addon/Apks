.class public final Lׅ/bd1;
.super Lׅ/sh1;
.source "_"


# instance fields
.field public final synthetic A:I

.field public final synthetic X:Lׅ/gd1;


# direct methods
.method public synthetic constructor <init>(Lׅ/gd1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/bd1;->A:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/bd1;->X:Lׅ/gd1;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lׅ/sh1;-><init>(Lׅ/ph1;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final F0(Ljava/lang/String;)Lׅ/ph1;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/bd1;->A:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "files"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lׅ/bd1;->X:Lׅ/gd1;

    .line 15
    .line 16
    check-cast p1, Lׅ/li1;

    .line 17
    .line 18
    iget-object p1, p1, Lׅ/li1;->p:Lkotlin/Lazy;

    .line 19
    .line 20
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lׅ/ni1;

    .line 25
    .line 26
    iget-object p1, p1, Lׅ/ni1;->C:Lׅ/dd1;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    :goto_0
    return-object p1

    .line 31
    :pswitch_0
    const-string v0, "files"

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    iget-object p1, p0, Lׅ/bd1;->X:Lׅ/gd1;

    .line 40
    .line 41
    check-cast p1, Lׅ/ve1;

    .line 42
    .line 43
    iget-object p1, p1, Lׅ/ve1;->p:Lkotlin/Lazy;

    .line 44
    .line 45
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Lׅ/we1;

    .line 50
    .line 51
    iget-object p1, p1, Lׅ/we1;->C:Lׅ/dd1;

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    const/4 p1, 0x0

    .line 55
    :goto_1
    return-object p1

    .line 56
    :pswitch_1
    const-string v0, "files"

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_2

    .line 63
    .line 64
    iget-object p1, p0, Lׅ/bd1;->X:Lׅ/gd1;

    .line 65
    .line 66
    check-cast p1, Lׅ/xd1;

    .line 67
    .line 68
    iget-object p1, p1, Lׅ/xd1;->p:Lkotlin/Lazy;

    .line 69
    .line 70
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Lׅ/yd1;

    .line 75
    .line 76
    iget-object p1, p1, Lׅ/yd1;->C:Lׅ/dd1;

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_2
    const/4 p1, 0x0

    .line 80
    :goto_2
    return-object p1

    .line 81
    :pswitch_2
    const-string v0, "files"

    .line 82
    .line 83
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_3

    .line 88
    .line 89
    iget-object p1, p0, Lׅ/bd1;->X:Lׅ/gd1;

    .line 90
    .line 91
    check-cast p1, Lׅ/pd1;

    .line 92
    .line 93
    iget-object p1, p1, Lׅ/pd1;->p:Lkotlin/Lazy;

    .line 94
    .line 95
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    check-cast p1, Lׅ/qd1;

    .line 100
    .line 101
    iget-object p1, p1, Lׅ/qd1;->C:Lׅ/dd1;

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_3
    const/4 p1, 0x0

    .line 105
    :goto_3
    return-object p1

    .line 106
    :pswitch_3
    const-string v0, "files"

    .line 107
    .line 108
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-eqz p1, :cond_4

    .line 113
    .line 114
    iget-object p1, p0, Lׅ/bd1;->X:Lׅ/gd1;

    .line 115
    .line 116
    check-cast p1, Lׅ/cd1;

    .line 117
    .line 118
    iget-object p1, p1, Lׅ/cd1;->p:Lkotlin/Lazy;

    .line 119
    .line 120
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    check-cast p1, Lׅ/ed1;

    .line 125
    .line 126
    iget-object p1, p1, Lׅ/ed1;->C:Lׅ/dd1;

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_4
    const/4 p1, 0x0

    .line 130
    :goto_4
    return-object p1

    .line 131
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
