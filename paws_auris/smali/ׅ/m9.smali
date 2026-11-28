.class public Lׅ/m9;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Lׅ/l9;

.field public B:F

.field public А:Ljava/util/ArrayList;

.field public В:Lׅ/gw1;

.field public х:Z


# direct methods
.method public constructor <init>(Lׅ/s11;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lׅ/m9;->В:Lׅ/gw1;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lׅ/m9;->B:F

    .line 9
    .line 10
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lׅ/m9;->А:Ljava/util/ArrayList;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-boolean v0, p0, Lׅ/m9;->х:Z

    .line 19
    .line 20
    new-instance v0, Lׅ/e9;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lׅ/e9;-><init>(Lׅ/m9;Lׅ/s11;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public A([Z)Lׅ/gw1;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lׅ/m9;->х([ZLׅ/gw1;)Lׅ/gw1;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final B(Lׅ/gw1;Lׅ/gw1;Lׅ/gw1;I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p4, :cond_1

    .line 3
    .line 4
    if-gez p4, :cond_0

    .line 5
    .line 6
    mul-int/lit8 p4, p4, -0x1

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    :cond_0
    int-to-float p4, p4

    .line 10
    iput p4, p0, Lׅ/m9;->B:F

    .line 11
    .line 12
    :cond_1
    const/high16 p4, 0x3f800000    # 1.0f

    .line 13
    .line 14
    const/high16 v1, -0x40800000    # -1.0f

    .line 15
    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    iget-object v0, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 19
    .line 20
    invoke-interface {v0, p1, v1}, Lׅ/l9;->Х(Lׅ/gw1;F)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 24
    .line 25
    invoke-interface {p1, p2, p4}, Lׅ/l9;->Х(Lׅ/gw1;F)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 29
    .line 30
    invoke-interface {p1, p3, p4}, Lׅ/l9;->Х(Lׅ/gw1;F)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_2
    iget-object v0, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 35
    .line 36
    invoke-interface {v0, p1, p4}, Lׅ/l9;->Х(Lׅ/gw1;F)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 40
    .line 41
    invoke-interface {p1, p2, v1}, Lׅ/l9;->Х(Lׅ/gw1;F)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 45
    .line 46
    invoke-interface {p1, p3, v1}, Lׅ/l9;->Х(Lׅ/gw1;F)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final X(Lׅ/gw1;Z)V
    .locals 3

    .line 1
    iget-boolean v0, p1, Lׅ/gw1;->Х:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lׅ/l9;->А(Lׅ/gw1;)F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget v1, p0, Lׅ/m9;->B:F

    .line 13
    .line 14
    iget v2, p1, Lׅ/gw1;->х:F

    .line 15
    .line 16
    mul-float v2, v2, v0

    .line 17
    .line 18
    add-float/2addr v2, v1

    .line 19
    iput v2, p0, Lׅ/m9;->B:F

    .line 20
    .line 21
    iget-object v0, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 22
    .line 23
    invoke-interface {v0, p1, p2}, Lׅ/l9;->y(Lׅ/gw1;Z)F

    .line 24
    .line 25
    .line 26
    if-eqz p2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1, p0}, Lׅ/gw1;->B(Lׅ/m9;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/m9;->В:Lׅ/gw1;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "0"

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v1, ""

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lׅ/m9;->В:Lׅ/gw1;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :goto_0
    const-string v1, " = "

    .line 25
    .line 26
    invoke-static {v0, v1}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget v1, p0, Lׅ/m9;->B:F

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    const/4 v3, 0x1

    .line 34
    const/4 v4, 0x0

    .line 35
    cmpl-float v1, v1, v4

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    iget v0, p0, Lׅ/m9;->B:F

    .line 48
    .line 49
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const/4 v1, 0x1

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    const/4 v1, 0x0

    .line 59
    :goto_1
    iget-object v5, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 60
    .line 61
    invoke-interface {v5}, Lׅ/l9;->A()I

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    :goto_2
    if-ge v2, v5, :cond_8

    .line 66
    .line 67
    iget-object v6, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 68
    .line 69
    invoke-interface {v6, v2}, Lׅ/l9;->X(I)Lׅ/gw1;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    if-nez v6, :cond_2

    .line 74
    .line 75
    goto :goto_6

    .line 76
    :cond_2
    iget-object v7, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 77
    .line 78
    invoke-interface {v7, v2}, Lׅ/l9;->В(I)F

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    cmpl-float v8, v7, v4

    .line 83
    .line 84
    if-nez v8, :cond_3

    .line 85
    .line 86
    goto :goto_6

    .line 87
    :cond_3
    invoke-virtual {v6}, Lׅ/gw1;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    const/high16 v9, -0x40800000    # -1.0f

    .line 92
    .line 93
    if-nez v1, :cond_4

    .line 94
    .line 95
    cmpg-float v1, v7, v4

    .line 96
    .line 97
    if-gez v1, :cond_6

    .line 98
    .line 99
    const-string v1, "- "

    .line 100
    .line 101
    invoke-static {v0, v1}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    :goto_3
    mul-float v7, v7, v9

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_4
    if-lez v8, :cond_5

    .line 109
    .line 110
    const-string v1, " + "

    .line 111
    .line 112
    invoke-static {v0, v1}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    goto :goto_4

    .line 117
    :cond_5
    const-string v1, " - "

    .line 118
    .line 119
    invoke-static {v0, v1}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    goto :goto_3

    .line 124
    :cond_6
    :goto_4
    const/high16 v1, 0x3f800000    # 1.0f

    .line 125
    .line 126
    cmpl-float v1, v7, v1

    .line 127
    .line 128
    if-nez v1, :cond_7

    .line 129
    .line 130
    invoke-static {v0, v6}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    goto :goto_5

    .line 135
    :cond_7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string v0, " "

    .line 147
    .line 148
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    :goto_5
    const/4 v1, 0x1

    .line 159
    :goto_6
    add-int/lit8 v2, v2, 0x1

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_8
    if-nez v1, :cond_9

    .line 163
    .line 164
    const-string v1, "0.0"

    .line 165
    .line 166
    invoke-static {v0, v1}, Lׅ/fw1;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    :cond_9
    return-object v0
.end method

.method public x(Lׅ/m9;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lׅ/l9;->х(Lׅ/m9;Z)F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lׅ/m9;->B:F

    .line 8
    .line 9
    iget v2, p1, Lׅ/m9;->B:F

    .line 10
    .line 11
    mul-float v2, v2, v0

    .line 12
    .line 13
    add-float/2addr v2, v1

    .line 14
    iput v2, p0, Lׅ/m9;->B:F

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    iget-object p1, p1, Lׅ/m9;->В:Lׅ/gw1;

    .line 19
    .line 20
    invoke-virtual {p1, p0}, Lׅ/gw1;->B(Lׅ/m9;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final А(Lׅ/gw1;Lׅ/gw1;Lׅ/gw1;I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p4, :cond_1

    .line 3
    .line 4
    if-gez p4, :cond_0

    .line 5
    .line 6
    mul-int/lit8 p4, p4, -0x1

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    :cond_0
    int-to-float p4, p4

    .line 10
    iput p4, p0, Lׅ/m9;->B:F

    .line 11
    .line 12
    :cond_1
    const/high16 p4, 0x3f800000    # 1.0f

    .line 13
    .line 14
    const/high16 v1, -0x40800000    # -1.0f

    .line 15
    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    iget-object v0, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 19
    .line 20
    invoke-interface {v0, p1, v1}, Lׅ/l9;->Х(Lׅ/gw1;F)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 24
    .line 25
    invoke-interface {p1, p2, p4}, Lׅ/l9;->Х(Lׅ/gw1;F)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 29
    .line 30
    invoke-interface {p1, p3, v1}, Lׅ/l9;->Х(Lׅ/gw1;F)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_2
    iget-object v0, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 35
    .line 36
    invoke-interface {v0, p1, p4}, Lׅ/l9;->Х(Lׅ/gw1;F)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 40
    .line 41
    invoke-interface {p1, p2, v1}, Lׅ/l9;->Х(Lׅ/gw1;F)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 45
    .line 46
    invoke-interface {p1, p3, p4}, Lׅ/l9;->Х(Lׅ/gw1;F)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final В(Lׅ/fl0;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lׅ/fl0;->y(I)Lׅ/gw1;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/high16 v2, 0x3f800000    # 1.0f

    .line 8
    .line 9
    invoke-interface {v0, v1, v2}, Lׅ/l9;->Х(Lׅ/gw1;F)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Lׅ/fl0;->y(I)Lׅ/gw1;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/high16 p2, -0x40800000    # -1.0f

    .line 19
    .line 20
    invoke-interface {v0, p1, p2}, Lׅ/l9;->Х(Lׅ/gw1;F)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final Х(Lׅ/gw1;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/m9;->В:Lׅ/gw1;

    .line 2
    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 8
    .line 9
    invoke-interface {v2, v0, v1}, Lׅ/l9;->Х(Lׅ/gw1;F)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lׅ/m9;->В:Lׅ/gw1;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    invoke-interface {v0, p1, v2}, Lׅ/l9;->y(Lׅ/gw1;Z)F

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    mul-float v0, v0, v1

    .line 23
    .line 24
    iput-object p1, p0, Lׅ/m9;->В:Lׅ/gw1;

    .line 25
    .line 26
    const/high16 p1, 0x3f800000    # 1.0f

    .line 27
    .line 28
    cmpl-float p1, v0, p1

    .line 29
    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    iget p1, p0, Lׅ/m9;->B:F

    .line 34
    .line 35
    div-float/2addr p1, v0

    .line 36
    iput p1, p0, Lׅ/m9;->B:F

    .line 37
    .line 38
    iget-object p1, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 39
    .line 40
    invoke-interface {p1, v0}, Lׅ/l9;->x(F)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final х([ZLׅ/gw1;)Lׅ/gw1;
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 2
    .line 3
    invoke-interface {v0}, Lׅ/l9;->A()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    :goto_0
    if-ge v3, v0, :cond_3

    .line 12
    .line 13
    iget-object v5, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 14
    .line 15
    invoke-interface {v5, v3}, Lׅ/l9;->В(I)F

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    cmpg-float v6, v5, v1

    .line 20
    .line 21
    if-gez v6, :cond_2

    .line 22
    .line 23
    iget-object v6, p0, Lׅ/m9;->A:Lׅ/l9;

    .line 24
    .line 25
    invoke-interface {v6, v3}, Lׅ/l9;->X(I)Lׅ/gw1;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    iget v7, v6, Lׅ/gw1;->B:I

    .line 32
    .line 33
    aget-boolean v7, p1, v7

    .line 34
    .line 35
    if-nez v7, :cond_2

    .line 36
    .line 37
    :cond_0
    if-eq v6, p2, :cond_2

    .line 38
    .line 39
    iget v7, v6, Lׅ/gw1;->K:I

    .line 40
    .line 41
    const/4 v8, 0x3

    .line 42
    if-eq v7, v8, :cond_1

    .line 43
    .line 44
    const/4 v8, 0x4

    .line 45
    if-ne v7, v8, :cond_2

    .line 46
    .line 47
    :cond_1
    cmpg-float v7, v5, v4

    .line 48
    .line 49
    if-gez v7, :cond_2

    .line 50
    .line 51
    move v4, v5

    .line 52
    move-object v2, v6

    .line 53
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    return-object v2
.end method
