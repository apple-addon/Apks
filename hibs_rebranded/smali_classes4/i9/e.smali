.class public Li9/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final h:I = 0x0

.field public static final i:I = 0x1

.field public static final j:I = 0x2

.field public static final k:I = 0x5

.field public static final l:I = 0x2f

.field public static final m:I = 0x3b

.field public static final n:I = 0x3d


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public c:I

.field public d:I

.field public e:Ljava/lang/String;

.field public f:Z

.field public g:C


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li9/e;->a:Ljava/lang/String;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Li9/e;->b:I

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput p1, p0, Li9/e;->c:I

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    iput p1, p0, Li9/e;->d:I

    .line 17
    .line 18
    const-string p1, ""

    .line 19
    .line 20
    iput-object p1, p0, Li9/e;->e:Ljava/lang/String;

    .line 21
    .line 22
    iput-boolean v0, p0, Li9/e;->f:Z

    .line 23
    .line 24
    const/16 p1, 0x3b

    .line 25
    .line 26
    iput-char p1, p0, Li9/e;->g:C

    .line 27
    .line 28
    return-void
.end method

.method public static a(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Ljava/lang/StringBuffer;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->ensureCapacity(I)V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-lt v2, v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const/16 v4, 0x5c

    .line 26
    .line 27
    if-eq v3, v4, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    add-int/lit8 v4, v0, -0x1

    .line 34
    .line 35
    if-ge v2, v4, :cond_2

    .line 36
    .line 37
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 48
    .line 49
    .line 50
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 51
    .line 52
    goto :goto_0
.end method

.method public static d(C)Z
    .locals 0

    .line 1
    invoke-static {p0}, Ljava/lang/Character;->isISOControl(C)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static e(C)Z
    .locals 1

    .line 1
    const/16 v0, 0x22

    .line 2
    .line 3
    if-eq p0, v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x2c

    .line 6
    .line 7
    if-eq p0, v0, :cond_0

    .line 8
    .line 9
    const/16 v0, 0x2f

    .line 10
    .line 11
    if-eq p0, v0, :cond_0

    .line 12
    .line 13
    const/16 v0, 0x28

    .line 14
    .line 15
    if-eq p0, v0, :cond_0

    .line 16
    .line 17
    const/16 v0, 0x29

    .line 18
    .line 19
    if-eq p0, v0, :cond_0

    .line 20
    .line 21
    packed-switch p0, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    packed-switch p0, :pswitch_data_1

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    :pswitch_0
    const/4 p0, 0x1

    .line 30
    :goto_0
    return p0

    .line 31
    :pswitch_data_0
    .packed-switch 0x3a
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    :pswitch_data_1
    .packed-switch 0x5b
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static f(C)Z
    .locals 1

    .line 1
    invoke-static {p0}, Li9/e;->e(C)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Li9/e;->d(C)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Li9/e;->g(C)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public static g(C)Z
    .locals 0

    .line 1
    invoke-static {p0}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static h(I)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p0, :cond_6

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_5

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_4

    .line 8
    .line 9
    const/4 v0, 0x5

    .line 10
    if-eq p0, v0, :cond_3

    .line 11
    .line 12
    const/16 v0, 0x2f

    .line 13
    .line 14
    if-eq p0, v0, :cond_2

    .line 15
    .line 16
    const/16 v0, 0x3b

    .line 17
    .line 18
    if-eq p0, v0, :cond_1

    .line 19
    .line 20
    const/16 v0, 0x3d

    .line 21
    .line 22
    if-eq p0, v0, :cond_0

    .line 23
    .line 24
    const-string p0, "really unknown"

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const-string p0, "\'=\'"

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const-string p0, "\';\'"

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const-string p0, "\'/\'"

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    const-string p0, "EOI"

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_4
    const-string p0, "string"

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_5
    const-string p0, "start"

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_6
    const-string p0, "unknown"

    .line 46
    .line 47
    :goto_0
    return-object p0
.end method


# virtual methods
.method public b()I
    .locals 1

    .line 1
    iget v0, p0, Li9/e;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Li9/e;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()I
    .locals 4

    .line 1
    iget v0, p0, Li9/e;->b:I

    .line 2
    .line 3
    iget v1, p0, Li9/e;->c:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x5

    .line 7
    if-ge v0, v1, :cond_9

    .line 8
    .line 9
    :goto_0
    iget v0, p0, Li9/e;->b:I

    .line 10
    .line 11
    iget v1, p0, Li9/e;->c:I

    .line 12
    .line 13
    if-ge v0, v1, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Li9/e;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, Li9/e;->g(C)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    iget v0, p0, Li9/e;->b:I

    .line 29
    .line 30
    add-int/lit8 v0, v0, 0x1

    .line 31
    .line 32
    iput v0, p0, Li9/e;->b:I

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    :goto_1
    iget v0, p0, Li9/e;->b:I

    .line 36
    .line 37
    iget v1, p0, Li9/e;->c:I

    .line 38
    .line 39
    if-ge v0, v1, :cond_8

    .line 40
    .line 41
    iget-object v1, p0, Li9/e;->a:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    iget-boolean v1, p0, Li9/e;->f:Z

    .line 48
    .line 49
    const/16 v2, 0x3d

    .line 50
    .line 51
    const/16 v3, 0x3b

    .line 52
    .line 53
    if-eqz v1, :cond_4

    .line 54
    .line 55
    if-eq v0, v3, :cond_3

    .line 56
    .line 57
    if-ne v0, v2, :cond_2

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    invoke-virtual {p0}, Li9/e;->j()V

    .line 61
    .line 62
    .line 63
    goto :goto_4

    .line 64
    :cond_3
    :goto_2
    iput v0, p0, Li9/e;->d:I

    .line 65
    .line 66
    new-instance v1, Ljava/lang/Character;

    .line 67
    .line 68
    invoke-direct {v1, v0}, Ljava/lang/Character;-><init>(C)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/Character;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iput-object v0, p0, Li9/e;->e:Ljava/lang/String;

    .line 76
    .line 77
    iget v0, p0, Li9/e;->b:I

    .line 78
    .line 79
    add-int/lit8 v0, v0, 0x1

    .line 80
    .line 81
    iput v0, p0, Li9/e;->b:I

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_4
    invoke-static {v0}, Li9/e;->f(C)Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_5

    .line 89
    .line 90
    invoke-virtual {p0}, Li9/e;->k()V

    .line 91
    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_5
    const/16 v1, 0x2f

    .line 95
    .line 96
    if-eq v0, v1, :cond_7

    .line 97
    .line 98
    if-eq v0, v3, :cond_7

    .line 99
    .line 100
    if-ne v0, v2, :cond_6

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_6
    const/4 v1, 0x0

    .line 104
    iput v1, p0, Li9/e;->d:I

    .line 105
    .line 106
    new-instance v1, Ljava/lang/Character;

    .line 107
    .line 108
    invoke-direct {v1, v0}, Ljava/lang/Character;-><init>(C)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1}, Ljava/lang/Character;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iput-object v0, p0, Li9/e;->e:Ljava/lang/String;

    .line 116
    .line 117
    iget v0, p0, Li9/e;->b:I

    .line 118
    .line 119
    add-int/lit8 v0, v0, 0x1

    .line 120
    .line 121
    iput v0, p0, Li9/e;->b:I

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_7
    :goto_3
    iput v0, p0, Li9/e;->d:I

    .line 125
    .line 126
    new-instance v1, Ljava/lang/Character;

    .line 127
    .line 128
    invoke-direct {v1, v0}, Ljava/lang/Character;-><init>(C)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v1}, Ljava/lang/Character;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    iput-object v0, p0, Li9/e;->e:Ljava/lang/String;

    .line 136
    .line 137
    iget v0, p0, Li9/e;->b:I

    .line 138
    .line 139
    add-int/lit8 v0, v0, 0x1

    .line 140
    .line 141
    iput v0, p0, Li9/e;->b:I

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_8
    iput v3, p0, Li9/e;->d:I

    .line 145
    .line 146
    iput-object v2, p0, Li9/e;->e:Ljava/lang/String;

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_9
    iput v3, p0, Li9/e;->d:I

    .line 150
    .line 151
    iput-object v2, p0, Li9/e;->e:Ljava/lang/String;

    .line 152
    .line 153
    :goto_4
    iget v0, p0, Li9/e;->d:I

    .line 154
    .line 155
    return v0
.end method

.method public final j()V
    .locals 5

    .line 1
    iget v0, p0, Li9/e;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    iget v2, p0, Li9/e;->b:I

    .line 5
    .line 6
    iget v3, p0, Li9/e;->c:I

    .line 7
    .line 8
    if-ge v2, v3, :cond_2

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    iget-object v3, p0, Li9/e;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v3, v2}, Ljava/lang/String;->charAt(I)C

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget-char v3, p0, Li9/e;->g:C

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    if-eq v2, v3, :cond_1

    .line 23
    .line 24
    iget v2, p0, Li9/e;->b:I

    .line 25
    .line 26
    add-int/2addr v2, v4

    .line 27
    iput v2, p0, Li9/e;->b:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v1, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    :goto_1
    const/4 v1, 0x2

    .line 33
    iput v1, p0, Li9/e;->d:I

    .line 34
    .line 35
    iget-object v1, p0, Li9/e;->a:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v1, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Li9/e;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Li9/e;->e:Ljava/lang/String;

    .line 46
    .line 47
    return-void
.end method

.method public final k()V
    .locals 3

    .line 1
    iget v0, p0, Li9/e;->b:I

    .line 2
    .line 3
    :goto_0
    iget v1, p0, Li9/e;->b:I

    .line 4
    .line 5
    iget v2, p0, Li9/e;->c:I

    .line 6
    .line 7
    if-ge v1, v2, :cond_1

    .line 8
    .line 9
    iget-object v2, p0, Li9/e;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {v1}, Li9/e;->f(C)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget v1, p0, Li9/e;->b:I

    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    iput v1, p0, Li9/e;->b:I

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :goto_1
    const/4 v1, 0x2

    .line 30
    iput v1, p0, Li9/e;->d:I

    .line 31
    .line 32
    iget-object v1, p0, Li9/e;->a:Ljava/lang/String;

    .line 33
    .line 34
    iget v2, p0, Li9/e;->b:I

    .line 35
    .line 36
    invoke-virtual {v1, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Li9/e;->e:Ljava/lang/String;

    .line 41
    .line 42
    return-void
.end method

.method public l(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Li9/e;->f:Z

    .line 2
    .line 3
    return-void
.end method
