.class public final Lׅ/m80;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final synthetic В:Lׅ/q80;


# direct methods
.method public synthetic constructor <init>(Lׅ/q80;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/m80;->В:Lׅ/q80;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public В(Lׅ/ir0;Lׅ/er0;Ljava/util/Collection;)V
    .locals 9

    .line 1
    iget-object v1, p0, Lׅ/m80;->В:Lׅ/q80;

    .line 2
    .line 3
    iget-object v0, v1, Lׅ/q80;->c:Lׅ/ir0;

    .line 4
    .line 5
    const/4 v8, 0x0

    .line 6
    if-ne p1, v0, :cond_2

    .line 7
    .line 8
    if-eqz p2, :cond_2

    .line 9
    .line 10
    iget-object p1, v1, Lׅ/q80;->С:Lׅ/tr0;

    .line 11
    .line 12
    iget-object p1, p1, Lׅ/tr0;->В:Lׅ/sr0;

    .line 13
    .line 14
    invoke-virtual {p2}, Lׅ/er0;->A()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v1, p1, v0}, Lׅ/q80;->B(Lׅ/sr0;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    move-object v3, v2

    .line 23
    new-instance v2, Lׅ/qr0;

    .line 24
    .line 25
    invoke-direct {v2, p1, v0, v3}, Lׅ/qr0;-><init>(Lׅ/sr0;Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, p2}, Lׅ/tr0;->y(Lׅ/er0;)I

    .line 29
    .line 30
    .line 31
    iget-object p1, v1, Lׅ/q80;->A:Lׅ/tr0;

    .line 32
    .line 33
    if-ne p1, v2, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v3, v1, Lׅ/q80;->c:Lׅ/ir0;

    .line 37
    .line 38
    iget-object v6, v1, Lׅ/q80;->С:Lׅ/tr0;

    .line 39
    .line 40
    iget-object p1, v1, Lׅ/q80;->Х:Lׅ/rr0;

    .line 41
    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    invoke-virtual {p1}, Lׅ/rr0;->В()V

    .line 45
    .line 46
    .line 47
    iput-object v8, v1, Lׅ/q80;->Х:Lׅ/rr0;

    .line 48
    .line 49
    :cond_1
    new-instance v0, Lׅ/rr0;

    .line 50
    .line 51
    const/4 v4, 0x3

    .line 52
    const/4 v5, 0x1

    .line 53
    move-object v7, p3

    .line 54
    invoke-direct/range {v0 .. v7}, Lׅ/rr0;-><init>(Lׅ/q80;Lׅ/tr0;Lׅ/jr0;IZLׅ/tr0;Ljava/util/Collection;)V

    .line 55
    .line 56
    .line 57
    iput-object v0, v1, Lׅ/q80;->Х:Lׅ/rr0;

    .line 58
    .line 59
    invoke-virtual {v0}, Lׅ/rr0;->B()V

    .line 60
    .line 61
    .line 62
    iput-object v8, v1, Lׅ/q80;->С:Lׅ/tr0;

    .line 63
    .line 64
    iput-object v8, v1, Lׅ/q80;->c:Lׅ/ir0;

    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    move-object v7, p3

    .line 68
    iget-object p3, v1, Lׅ/q80;->х:Lׅ/jr0;

    .line 69
    .line 70
    if-ne p1, p3, :cond_5

    .line 71
    .line 72
    if-eqz p2, :cond_3

    .line 73
    .line 74
    iget-object p1, v1, Lׅ/q80;->A:Lׅ/tr0;

    .line 75
    .line 76
    invoke-virtual {v1, p1, p2}, Lׅ/q80;->H(Lׅ/tr0;Lׅ/er0;)I

    .line 77
    .line 78
    .line 79
    :cond_3
    iget-object p1, v1, Lׅ/q80;->A:Lׅ/tr0;

    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    instance-of p2, p1, Lׅ/qr0;

    .line 85
    .line 86
    if-eqz p2, :cond_4

    .line 87
    .line 88
    move-object v8, p1

    .line 89
    check-cast v8, Lׅ/qr0;

    .line 90
    .line 91
    :cond_4
    if-eqz v8, :cond_5

    .line 92
    .line 93
    invoke-virtual {v8, v7}, Lׅ/qr0;->H(Ljava/util/Collection;)V

    .line 94
    .line 95
    .line 96
    :cond_5
    :goto_0
    return-void
.end method
