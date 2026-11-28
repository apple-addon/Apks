.class public final Lׅ/w90;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final synthetic В:Lׅ/aa0;


# direct methods
.method public synthetic constructor <init>(Lׅ/aa0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/w90;->В:Lׅ/aa0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public В(Lׅ/cs0;Lׅ/yr0;Ljava/util/Collection;)V
    .locals 9

    .line 1
    iget-object v1, p0, Lׅ/w90;->В:Lׅ/aa0;

    .line 2
    .line 3
    iget-object v0, v1, Lׅ/aa0;->c:Lׅ/cs0;

    .line 4
    .line 5
    const/4 v8, 0x0

    .line 6
    if-ne p1, v0, :cond_4

    .line 7
    .line 8
    if-eqz p2, :cond_4

    .line 9
    .line 10
    iget-object p1, v1, Lׅ/aa0;->С:Lׅ/ns0;

    .line 11
    .line 12
    iget-object p1, p1, Lׅ/ns0;->В:Lׅ/ms0;

    .line 13
    .line 14
    invoke-virtual {p2}, Lׅ/yr0;->A()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v1, p1, v0}, Lׅ/aa0;->B(Lׅ/ms0;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    move-object v3, v2

    .line 23
    new-instance v2, Lׅ/ks0;

    .line 24
    .line 25
    invoke-direct {v2, p1, v0, v3}, Lׅ/ks0;-><init>(Lׅ/ms0;Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, p2}, Lׅ/ns0;->y(Lׅ/yr0;)I

    .line 29
    .line 30
    .line 31
    iget-object p1, v1, Lׅ/aa0;->A:Lׅ/ns0;

    .line 32
    .line 33
    if-ne p1, v2, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    iget-object v3, v1, Lׅ/aa0;->c:Lׅ/cs0;

    .line 37
    .line 38
    iget-object v6, v1, Lׅ/aa0;->С:Lׅ/ns0;

    .line 39
    .line 40
    iget-object p1, v1, Lׅ/aa0;->Х:Lׅ/ls0;

    .line 41
    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    iget-object p2, p1, Lׅ/ls0;->В:Lׅ/ds0;

    .line 45
    .line 46
    iget-boolean v0, p1, Lׅ/ls0;->y:Z

    .line 47
    .line 48
    if-nez v0, :cond_2

    .line 49
    .line 50
    iget-boolean v0, p1, Lׅ/ls0;->у:Z

    .line 51
    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 v0, 0x1

    .line 56
    iput-boolean v0, p1, Lׅ/ls0;->у:Z

    .line 57
    .line 58
    if-eqz p2, :cond_2

    .line 59
    .line 60
    const/4 p1, 0x0

    .line 61
    invoke-virtual {p2, p1}, Lׅ/ds0;->x(I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2}, Lׅ/ds0;->A()V

    .line 65
    .line 66
    .line 67
    :cond_2
    :goto_0
    iput-object v8, v1, Lׅ/aa0;->Х:Lׅ/ls0;

    .line 68
    .line 69
    :cond_3
    new-instance v0, Lׅ/ls0;

    .line 70
    .line 71
    const/4 v4, 0x3

    .line 72
    const/4 v5, 0x1

    .line 73
    move-object v7, p3

    .line 74
    invoke-direct/range {v0 .. v7}, Lׅ/ls0;-><init>(Lׅ/aa0;Lׅ/ns0;Lׅ/ds0;IZLׅ/ns0;Ljava/util/Collection;)V

    .line 75
    .line 76
    .line 77
    iput-object v0, v1, Lׅ/aa0;->Х:Lׅ/ls0;

    .line 78
    .line 79
    invoke-virtual {v0}, Lׅ/ls0;->В()V

    .line 80
    .line 81
    .line 82
    iput-object v8, v1, Lׅ/aa0;->С:Lׅ/ns0;

    .line 83
    .line 84
    iput-object v8, v1, Lׅ/aa0;->c:Lׅ/cs0;

    .line 85
    .line 86
    return-void

    .line 87
    :cond_4
    move-object v7, p3

    .line 88
    iget-object p3, v1, Lׅ/aa0;->х:Lׅ/ds0;

    .line 89
    .line 90
    if-ne p1, p3, :cond_7

    .line 91
    .line 92
    if-eqz p2, :cond_5

    .line 93
    .line 94
    iget-object p1, v1, Lׅ/aa0;->A:Lׅ/ns0;

    .line 95
    .line 96
    invoke-virtual {v1, p1, p2}, Lׅ/aa0;->H(Lׅ/ns0;Lׅ/yr0;)I

    .line 97
    .line 98
    .line 99
    :cond_5
    iget-object p1, v1, Lׅ/aa0;->A:Lׅ/ns0;

    .line 100
    .line 101
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    instance-of p2, p1, Lׅ/ks0;

    .line 105
    .line 106
    if-eqz p2, :cond_6

    .line 107
    .line 108
    move-object v8, p1

    .line 109
    check-cast v8, Lׅ/ks0;

    .line 110
    .line 111
    :cond_6
    if-eqz v8, :cond_7

    .line 112
    .line 113
    invoke-virtual {v8, v7}, Lׅ/ks0;->H(Ljava/util/Collection;)V

    .line 114
    .line 115
    .line 116
    :cond_7
    :goto_1
    return-void
.end method
