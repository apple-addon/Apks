.class public final Lv7/F;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lv7/G;

.field public final b:Lz1/X;

.field public final c:LO0/e$a;

.field public final d:LS/e$e;

.field public final e:F

.field public final f:F

.field public final g:F

.field public final h:Lv7/H;

.field public final i:Lv7/J;

.field public final j:Lv7/I;

.field public final k:Lv7/s;

.field public final l:Lv7/t;

.field public final m:Lv7/u;


# direct methods
.method public constructor <init>(Lv7/G;Lz1/X;LO0/e$a;LS/e$e;FFFLv7/H;Lv7/J;Lv7/I;Lv7/s;Lv7/t;Lv7/u;)V
    .locals 1

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "horizontalArrangement"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lv7/F;->a:Lv7/G;

    .line 15
    .line 16
    iput-object p2, p0, Lv7/F;->b:Lz1/X;

    .line 17
    .line 18
    iput-object p3, p0, Lv7/F;->c:LO0/e$a;

    .line 19
    .line 20
    iput-object p4, p0, Lv7/F;->d:LS/e$e;

    .line 21
    .line 22
    iput p5, p0, Lv7/F;->e:F

    .line 23
    .line 24
    iput p6, p0, Lv7/F;->f:F

    .line 25
    .line 26
    iput p7, p0, Lv7/F;->g:F

    .line 27
    .line 28
    iput-object p8, p0, Lv7/F;->h:Lv7/H;

    .line 29
    .line 30
    iput-object p9, p0, Lv7/F;->i:Lv7/J;

    .line 31
    .line 32
    iput-object p10, p0, Lv7/F;->j:Lv7/I;

    .line 33
    .line 34
    iput-object p11, p0, Lv7/F;->k:Lv7/s;

    .line 35
    .line 36
    iput-object p12, p0, Lv7/F;->l:Lv7/t;

    .line 37
    .line 38
    iput-object p13, p0, Lv7/F;->m:Lv7/u;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_1

    .line 4
    .line 5
    :cond_0
    instance-of v0, p1, Lv7/F;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_1
    check-cast p1, Lv7/F;

    .line 12
    .line 13
    iget-object v0, p1, Lv7/F;->a:Lv7/G;

    .line 14
    .line 15
    iget-object v1, p0, Lv7/F;->a:Lv7/G;

    .line 16
    .line 17
    if-eq v1, v0, :cond_2

    .line 18
    .line 19
    goto/16 :goto_0

    .line 20
    .line 21
    :cond_2
    iget-object v0, p0, Lv7/F;->b:Lz1/X;

    .line 22
    .line 23
    iget-object v1, p1, Lv7/F;->b:Lz1/X;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lz1/X;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_3

    .line 30
    .line 31
    goto/16 :goto_0

    .line 32
    .line 33
    :cond_3
    iget-object v0, p0, Lv7/F;->c:LO0/e$a;

    .line 34
    .line 35
    iget-object v1, p1, Lv7/F;->c:LO0/e$a;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, LO0/e$a;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_4

    .line 42
    .line 43
    goto/16 :goto_0

    .line 44
    .line 45
    :cond_4
    iget-object v0, p0, Lv7/F;->d:LS/e$e;

    .line 46
    .line 47
    iget-object v1, p1, Lv7/F;->d:LS/e$e;

    .line 48
    .line 49
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_5

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_5
    iget v0, p0, Lv7/F;->e:F

    .line 57
    .line 58
    iget v1, p1, Lv7/F;->e:F

    .line 59
    .line 60
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_6

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_6
    iget v0, p0, Lv7/F;->f:F

    .line 68
    .line 69
    iget v1, p1, Lv7/F;->f:F

    .line 70
    .line 71
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-nez v0, :cond_7

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_7
    iget v0, p0, Lv7/F;->g:F

    .line 79
    .line 80
    iget v1, p1, Lv7/F;->g:F

    .line 81
    .line 82
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-nez v0, :cond_8

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_8
    iget-object v0, p0, Lv7/F;->h:Lv7/H;

    .line 90
    .line 91
    iget-object v1, p1, Lv7/F;->h:Lv7/H;

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Lv7/H;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-nez v0, :cond_9

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_9
    iget-object v0, p0, Lv7/F;->i:Lv7/J;

    .line 101
    .line 102
    iget-object v1, p1, Lv7/F;->i:Lv7/J;

    .line 103
    .line 104
    invoke-virtual {v0, v1}, Lv7/J;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-nez v0, :cond_a

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_a
    iget-object v0, p0, Lv7/F;->j:Lv7/I;

    .line 112
    .line 113
    iget-object v1, p1, Lv7/F;->j:Lv7/I;

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Lv7/I;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-nez v0, :cond_b

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_b
    iget-object v0, p0, Lv7/F;->k:Lv7/s;

    .line 123
    .line 124
    iget-object v1, p1, Lv7/F;->k:Lv7/s;

    .line 125
    .line 126
    invoke-virtual {v0, v1}, Lv7/s;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-nez v0, :cond_c

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_c
    iget-object v0, p0, Lv7/F;->l:Lv7/t;

    .line 134
    .line 135
    iget-object v1, p1, Lv7/F;->l:Lv7/t;

    .line 136
    .line 137
    invoke-virtual {v0, v1}, Lv7/t;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-nez v0, :cond_d

    .line 142
    .line 143
    goto :goto_0

    .line 144
    :cond_d
    iget-object p0, p0, Lv7/F;->m:Lv7/u;

    .line 145
    .line 146
    iget-object p1, p1, Lv7/F;->m:Lv7/u;

    .line 147
    .line 148
    invoke-virtual {p0, p1}, Lv7/u;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result p0

    .line 152
    if-nez p0, :cond_e

    .line 153
    .line 154
    :goto_0
    const/4 p0, 0x0

    .line 155
    return p0

    .line 156
    :cond_e
    :goto_1
    const/4 p0, 0x1

    .line 157
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lv7/F;->a:Lv7/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Lv7/F;->b:Lz1/X;

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LJ3/C;->c(IILz1/X;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Lv7/F;->c:LO0/e$a;

    .line 17
    .line 18
    iget v2, v2, LO0/e$a;->a:F

    .line 19
    .line 20
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget-object v2, p0, Lv7/F;->d:LS/e$e;

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    add-int/2addr v2, v0

    .line 31
    mul-int/2addr v2, v1

    .line 32
    iget v0, p0, Lv7/F;->e:F

    .line 33
    .line 34
    invoke-static {v0, v2, v1}, LF9/g;->b(FII)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iget v2, p0, Lv7/F;->f:F

    .line 39
    .line 40
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iget v2, p0, Lv7/F;->g:F

    .line 45
    .line 46
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iget-object v2, p0, Lv7/F;->h:Lv7/H;

    .line 51
    .line 52
    invoke-virtual {v2}, Lv7/H;->hashCode()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    add-int/2addr v2, v0

    .line 57
    mul-int/2addr v2, v1

    .line 58
    iget-object v0, p0, Lv7/F;->i:Lv7/J;

    .line 59
    .line 60
    invoke-virtual {v0}, Lv7/J;->hashCode()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    add-int/2addr v0, v2

    .line 65
    mul-int/2addr v0, v1

    .line 66
    iget-object v2, p0, Lv7/F;->j:Lv7/I;

    .line 67
    .line 68
    invoke-virtual {v2}, Lv7/I;->hashCode()I

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    add-int/2addr v2, v0

    .line 73
    mul-int/2addr v2, v1

    .line 74
    iget-object v0, p0, Lv7/F;->k:Lv7/s;

    .line 75
    .line 76
    invoke-virtual {v0}, Lv7/s;->hashCode()I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    add-int/2addr v0, v2

    .line 81
    mul-int/2addr v0, v1

    .line 82
    iget-object v2, p0, Lv7/F;->l:Lv7/t;

    .line 83
    .line 84
    invoke-virtual {v2}, Lv7/t;->hashCode()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    add-int/2addr v2, v0

    .line 89
    mul-int/2addr v2, v1

    .line 90
    iget-object p0, p0, Lv7/F;->m:Lv7/u;

    .line 91
    .line 92
    invoke-virtual {p0}, Lv7/u;->hashCode()I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    add-int/2addr p0, v2

    .line 97
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget v0, p0, Lv7/F;->e:F

    .line 2
    .line 3
    invoke-static {v0}, LO1/f;->g(F)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lv7/F;->f:F

    .line 8
    .line 9
    invoke-static {v1}, LO1/f;->g(F)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget v2, p0, Lv7/F;->g:F

    .line 14
    .line 15
    invoke-static {v2}, LO1/f;->g(F)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    new-instance v3, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    const-string v4, "CollectionHeaderLayoutConfig(mode="

    .line 22
    .line 23
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v4, p0, Lv7/F;->a:Lv7/G;

    .line 27
    .line 28
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v4, ", captionStyle="

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object v4, p0, Lv7/F;->b:Lz1/X;

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v4, ", horizontalAlignment="

    .line 42
    .line 43
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget-object v4, p0, Lv7/F;->c:LO0/e$a;

    .line 47
    .line 48
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v4, ", horizontalArrangement="

    .line 52
    .line 53
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-object v4, p0, Lv7/F;->d:LS/e$e;

    .line 57
    .line 58
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v4, ", edgePadding="

    .line 62
    .line 63
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v0, ", bottomPadding="

    .line 70
    .line 71
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v0, ", metadataHeight="

    .line 75
    .line 76
    const-string v4, ", spacing="

    .line 77
    .line 78
    invoke-static {v3, v1, v0, v2, v4}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lv7/F;->h:Lv7/H;

    .line 82
    .line 83
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v0, ", title="

    .line 87
    .line 88
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lv7/F;->i:Lv7/J;

    .line 92
    .line 93
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string v0, ", subtitle="

    .line 97
    .line 98
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Lv7/F;->j:Lv7/I;

    .line 102
    .line 103
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v0, ", artwork="

    .line 107
    .line 108
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, Lv7/F;->k:Lv7/s;

    .line 112
    .line 113
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v0, ", buttons="

    .line 117
    .line 118
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    iget-object v0, p0, Lv7/F;->l:Lv7/t;

    .line 122
    .line 123
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string v0, ", divider="

    .line 127
    .line 128
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    iget-object p0, p0, Lv7/F;->m:Lv7/u;

    .line 132
    .line 133
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string p0, ")"

    .line 137
    .line 138
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    return-object p0
.end method
