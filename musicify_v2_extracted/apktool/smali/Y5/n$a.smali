.class public final LY5/n$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LY5/m;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY5/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# virtual methods
.method public final a(Ljava/lang/Object;)I
    .locals 3

    .line 1
    instance-of p0, p1, Li6/g;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p0, :cond_1

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0

    .line 13
    :cond_0
    return v0

    .line 14
    :cond_1
    check-cast p1, Li6/g;

    .line 15
    .line 16
    iget-object p0, p1, Li6/g;->a:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    const/16 v1, 0x1f

    .line 23
    .line 24
    mul-int/2addr p0, v1

    .line 25
    iget-object v2, p1, Li6/g;->b:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    add-int/2addr v2, p0

    .line 32
    mul-int/lit16 v2, v2, 0x745f

    .line 33
    .line 34
    iget-object p0, p1, Li6/g;->d:Ljava/lang/String;

    .line 35
    .line 36
    if-eqz p0, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    :cond_2
    add-int/2addr v2, v0

    .line 43
    mul-int/2addr v2, v1

    .line 44
    iget-object p0, p1, Li6/g;->e:Landroid/graphics/Bitmap$Config;

    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    add-int/2addr p0, v2

    .line 51
    mul-int/lit16 p0, p0, 0x3c1

    .line 52
    .line 53
    iget-object v0, p1, Li6/g;->g:Ljava/util/List;

    .line 54
    .line 55
    invoke-static {p0, v1, v0}, LF9/i;->d(IILjava/util/List;)I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    iget-object v0, p1, Li6/g;->i:Ljk/t;

    .line 60
    .line 61
    iget-object v0, v0, Ljk/t;->a:[Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    add-int/2addr p0, v0

    .line 68
    mul-int/2addr p0, v1

    .line 69
    iget-boolean v0, p1, Li6/g;->k:Z

    .line 70
    .line 71
    invoke-static {p0, v1, v0}, LF9/j;->b(IIZ)I

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    iget-boolean v0, p1, Li6/g;->l:Z

    .line 76
    .line 77
    invoke-static {p0, v1, v0}, LF9/j;->b(IIZ)I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    iget-boolean v0, p1, Li6/g;->m:Z

    .line 82
    .line 83
    invoke-static {p0, v1, v0}, LF9/j;->b(IIZ)I

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    iget-boolean v0, p1, Li6/g;->n:Z

    .line 88
    .line 89
    invoke-static {p0, v1, v0}, LF9/j;->b(IIZ)I

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    iget-object v0, p1, Li6/g;->o:Li6/b;

    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    add-int/2addr v0, p0

    .line 100
    mul-int/2addr v0, v1

    .line 101
    iget-object p0, p1, Li6/g;->p:Li6/b;

    .line 102
    .line 103
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    add-int/2addr p0, v0

    .line 108
    mul-int/2addr p0, v1

    .line 109
    iget-object v0, p1, Li6/g;->q:Li6/b;

    .line 110
    .line 111
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    add-int/2addr v0, p0

    .line 116
    mul-int/2addr v0, v1

    .line 117
    iget-object p0, p1, Li6/g;->w:Lj6/h;

    .line 118
    .line 119
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 120
    .line 121
    .line 122
    move-result p0

    .line 123
    add-int/2addr p0, v0

    .line 124
    mul-int/2addr p0, v1

    .line 125
    iget-object v0, p1, Li6/g;->x:Lj6/f;

    .line 126
    .line 127
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    add-int/2addr v0, p0

    .line 132
    mul-int/2addr v0, v1

    .line 133
    iget-object p0, p1, Li6/g;->f:Lj6/c;

    .line 134
    .line 135
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 136
    .line 137
    .line 138
    move-result p0

    .line 139
    add-int/2addr p0, v0

    .line 140
    mul-int/2addr p0, v1

    .line 141
    iget-object p1, p1, Li6/g;->y:Li6/l;

    .line 142
    .line 143
    iget-object p1, p1, Li6/l;->a:Ljava/util/Map;

    .line 144
    .line 145
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    add-int/2addr p1, p0

    .line 150
    return p1
.end method

.method public final b(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p1, p2, :cond_0

    .line 2
    .line 3
    goto/16 :goto_0

    .line 4
    .line 5
    :cond_0
    instance-of p0, p1, Li6/g;

    .line 6
    .line 7
    if-eqz p0, :cond_3

    .line 8
    .line 9
    instance-of p0, p2, Li6/g;

    .line 10
    .line 11
    if-nez p0, :cond_1

    .line 12
    .line 13
    goto/16 :goto_1

    .line 14
    .line 15
    :cond_1
    check-cast p1, Li6/g;

    .line 16
    .line 17
    iget-object p0, p1, Li6/g;->a:Landroid/content/Context;

    .line 18
    .line 19
    check-cast p2, Li6/g;

    .line 20
    .line 21
    iget-object v0, p2, Li6/g;->a:Landroid/content/Context;

    .line 22
    .line 23
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    iget-object p0, p1, Li6/g;->b:Ljava/lang/Object;

    .line 30
    .line 31
    iget-object v0, p2, Li6/g;->b:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    iget-object p0, p1, Li6/g;->d:Ljava/lang/String;

    .line 40
    .line 41
    iget-object v0, p2, Li6/g;->d:Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_2

    .line 48
    .line 49
    iget-object p0, p1, Li6/g;->e:Landroid/graphics/Bitmap$Config;

    .line 50
    .line 51
    iget-object v0, p2, Li6/g;->e:Landroid/graphics/Bitmap$Config;

    .line 52
    .line 53
    if-ne p0, v0, :cond_2

    .line 54
    .line 55
    iget-object p0, p1, Li6/g;->g:Ljava/util/List;

    .line 56
    .line 57
    iget-object v0, p2, Li6/g;->g:Ljava/util/List;

    .line 58
    .line 59
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-eqz p0, :cond_2

    .line 64
    .line 65
    iget-object p0, p1, Li6/g;->i:Ljk/t;

    .line 66
    .line 67
    iget-object v0, p2, Li6/g;->i:Ljk/t;

    .line 68
    .line 69
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-eqz p0, :cond_2

    .line 74
    .line 75
    iget-boolean p0, p1, Li6/g;->k:Z

    .line 76
    .line 77
    iget-boolean v0, p2, Li6/g;->k:Z

    .line 78
    .line 79
    if-ne p0, v0, :cond_2

    .line 80
    .line 81
    iget-boolean p0, p1, Li6/g;->l:Z

    .line 82
    .line 83
    iget-boolean v0, p2, Li6/g;->l:Z

    .line 84
    .line 85
    if-ne p0, v0, :cond_2

    .line 86
    .line 87
    iget-boolean p0, p1, Li6/g;->m:Z

    .line 88
    .line 89
    iget-boolean v0, p2, Li6/g;->m:Z

    .line 90
    .line 91
    if-ne p0, v0, :cond_2

    .line 92
    .line 93
    iget-boolean p0, p1, Li6/g;->n:Z

    .line 94
    .line 95
    iget-boolean v0, p2, Li6/g;->n:Z

    .line 96
    .line 97
    if-ne p0, v0, :cond_2

    .line 98
    .line 99
    iget-object p0, p1, Li6/g;->o:Li6/b;

    .line 100
    .line 101
    iget-object v0, p2, Li6/g;->o:Li6/b;

    .line 102
    .line 103
    if-ne p0, v0, :cond_2

    .line 104
    .line 105
    iget-object p0, p1, Li6/g;->p:Li6/b;

    .line 106
    .line 107
    iget-object v0, p2, Li6/g;->p:Li6/b;

    .line 108
    .line 109
    if-ne p0, v0, :cond_2

    .line 110
    .line 111
    iget-object p0, p1, Li6/g;->q:Li6/b;

    .line 112
    .line 113
    iget-object v0, p2, Li6/g;->q:Li6/b;

    .line 114
    .line 115
    if-ne p0, v0, :cond_2

    .line 116
    .line 117
    iget-object p0, p1, Li6/g;->w:Lj6/h;

    .line 118
    .line 119
    iget-object v0, p2, Li6/g;->w:Lj6/h;

    .line 120
    .line 121
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    if-eqz p0, :cond_2

    .line 126
    .line 127
    iget-object p0, p1, Li6/g;->x:Lj6/f;

    .line 128
    .line 129
    iget-object v0, p2, Li6/g;->x:Lj6/f;

    .line 130
    .line 131
    if-ne p0, v0, :cond_2

    .line 132
    .line 133
    iget-object p0, p1, Li6/g;->f:Lj6/c;

    .line 134
    .line 135
    iget-object v0, p2, Li6/g;->f:Lj6/c;

    .line 136
    .line 137
    if-ne p0, v0, :cond_2

    .line 138
    .line 139
    iget-object p0, p1, Li6/g;->y:Li6/l;

    .line 140
    .line 141
    iget-object p1, p2, Li6/g;->y:Li6/l;

    .line 142
    .line 143
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result p0

    .line 147
    if-eqz p0, :cond_2

    .line 148
    .line 149
    :goto_0
    const/4 p0, 0x1

    .line 150
    return p0

    .line 151
    :cond_2
    const/4 p0, 0x0

    .line 152
    return p0

    .line 153
    :cond_3
    :goto_1
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    return p0
.end method
