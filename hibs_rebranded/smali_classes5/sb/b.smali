.class public abstract Lsb/b;
.super Lpb/c;
.source "SourceFile"

# interfaces
.implements Ljava/util/Enumeration;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lpb/c;",
        "Ljava/util/Enumeration<",
        "Lsb/b;",
        ">;"
    }
.end annotation


# static fields
.field public static final cb:I = 0x3d

.field public static final db:I = 0x1

.field public static final eb:I = 0x2


# instance fields
.field public I4:I

.field public R4:I

.field public R8:I

.field public Sa:I

.field public Ta:I

.field public Ua:I

.field public V2:I

.field public V3:Z

.field public Va:B

.field public volatile Wa:Z

.field public volatile Xa:Z

.field public Ya:[B

.field public Za:I

.field public ab:I

.field public b4:I

.field public ba:I

.field public bb:[LLb/k;

.field public h3:I

.field public h4:I

.field public h5:I

.field public h6:I

.field public q3:Z


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lpb/c;-><init>(Ldb/i;)V

    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lsb/b;->Wa:Z

    .line 3
    iput-boolean p1, p0, Lsb/b;->Xa:Z

    return-void
.end method

.method public constructor <init>(Ldb/i;BB)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2}, Lpb/c;-><init>(Ldb/i;B)V

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lsb/b;->Wa:Z

    .line 6
    iput-boolean p1, p0, Lsb/b;->Xa:Z

    .line 7
    iput-byte p3, p0, Lsb/b;->Va:B

    return-void
.end method


# virtual methods
.method public D0([BI)I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lsb/b;->h3:I

    .line 3
    .line 4
    iput v0, p0, Lsb/b;->V2:I

    .line 5
    .line 6
    iget v1, p0, Lsb/b;->I4:I

    .line 7
    .line 8
    if-lez v1, :cond_0

    .line 9
    .line 10
    iget v2, p0, Lsb/b;->R4:I

    .line 11
    .line 12
    iget v3, p0, Lpb/c;->c:I

    .line 13
    .line 14
    sub-int v3, p2, v3

    .line 15
    .line 16
    sub-int/2addr v2, v3

    .line 17
    iput v2, p0, Lsb/b;->V2:I

    .line 18
    .line 19
    add-int/2addr p2, v2

    .line 20
    iget-object v2, p0, Lsb/b;->Ya:[B

    .line 21
    .line 22
    iget v3, p0, Lsb/b;->Sa:I

    .line 23
    .line 24
    iget v4, p0, Lsb/b;->h5:I

    .line 25
    .line 26
    add-int/2addr v3, v4

    .line 27
    invoke-static {p1, p2, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 28
    .line 29
    .line 30
    iget v1, p0, Lsb/b;->I4:I

    .line 31
    .line 32
    add-int/2addr p2, v1

    .line 33
    :cond_0
    iget v1, p0, Lsb/b;->Ua:I

    .line 34
    .line 35
    if-lez v1, :cond_1

    .line 36
    .line 37
    iget v2, p0, Lsb/b;->h6:I

    .line 38
    .line 39
    iget v3, p0, Lpb/c;->c:I

    .line 40
    .line 41
    sub-int v3, p2, v3

    .line 42
    .line 43
    sub-int/2addr v2, v3

    .line 44
    iput v2, p0, Lsb/b;->h3:I

    .line 45
    .line 46
    add-int/2addr p2, v2

    .line 47
    iget-object v2, p0, Lsb/b;->Ya:[B

    .line 48
    .line 49
    iget v3, p0, Lsb/b;->Ta:I

    .line 50
    .line 51
    iget v4, p0, Lsb/b;->R8:I

    .line 52
    .line 53
    add-int/2addr v3, v4

    .line 54
    invoke-static {p1, p2, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 55
    .line 56
    .line 57
    :cond_1
    iget-boolean p1, p0, Lsb/b;->q3:Z

    .line 58
    .line 59
    const/4 p2, 0x1

    .line 60
    if-nez p1, :cond_2

    .line 61
    .line 62
    iget p1, p0, Lsb/b;->h5:I

    .line 63
    .line 64
    iget v1, p0, Lsb/b;->I4:I

    .line 65
    .line 66
    add-int/2addr p1, v1

    .line 67
    iget v1, p0, Lsb/b;->b4:I

    .line 68
    .line 69
    if-ne p1, v1, :cond_2

    .line 70
    .line 71
    iput-boolean p2, p0, Lsb/b;->q3:Z

    .line 72
    .line 73
    :cond_2
    iget-boolean p1, p0, Lsb/b;->V3:Z

    .line 74
    .line 75
    if-nez p1, :cond_3

    .line 76
    .line 77
    iget p1, p0, Lsb/b;->R8:I

    .line 78
    .line 79
    iget v1, p0, Lsb/b;->Ua:I

    .line 80
    .line 81
    add-int/2addr p1, v1

    .line 82
    iget v1, p0, Lsb/b;->h4:I

    .line 83
    .line 84
    if-ne p1, v1, :cond_3

    .line 85
    .line 86
    iput-boolean p2, p0, Lsb/b;->V3:Z

    .line 87
    .line 88
    :cond_3
    iget-boolean p1, p0, Lsb/b;->q3:Z

    .line 89
    .line 90
    if-eqz p1, :cond_4

    .line 91
    .line 92
    iget-boolean p1, p0, Lsb/b;->V3:Z

    .line 93
    .line 94
    if-eqz p1, :cond_4

    .line 95
    .line 96
    iget-object p1, p0, Lsb/b;->Ya:[B

    .line 97
    .line 98
    iget p2, p0, Lsb/b;->Sa:I

    .line 99
    .line 100
    iget v1, p0, Lsb/b;->b4:I

    .line 101
    .line 102
    invoke-virtual {p0, p1, p2, v1}, Lsb/b;->f1([BII)I

    .line 103
    .line 104
    .line 105
    iget-object p1, p0, Lsb/b;->Ya:[B

    .line 106
    .line 107
    iget p2, p0, Lsb/b;->Ta:I

    .line 108
    .line 109
    iget v1, p0, Lsb/b;->h4:I

    .line 110
    .line 111
    invoke-virtual {p0, p1, p2, v1}, Lsb/b;->e1([BII)I

    .line 112
    .line 113
    .line 114
    iput-boolean v0, p0, Lsb/b;->Wa:Z

    .line 115
    .line 116
    :cond_4
    iget p1, p0, Lsb/b;->V2:I

    .line 117
    .line 118
    iget p2, p0, Lsb/b;->I4:I

    .line 119
    .line 120
    add-int/2addr p1, p2

    .line 121
    iget p2, p0, Lsb/b;->h3:I

    .line 122
    .line 123
    add-int/2addr p1, p2

    .line 124
    iget p2, p0, Lsb/b;->Ua:I

    .line 125
    .line 126
    add-int/2addr p1, p2

    .line 127
    return p1
.end method

.method public F0([BI)I
    .locals 2

    .line 1
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lsb/b;->b4:I

    .line 6
    .line 7
    iget v1, p0, Lsb/b;->Ta:I

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    iput v0, p0, Lsb/b;->Ta:I

    .line 12
    .line 13
    :cond_0
    add-int/lit8 v0, p2, 0x2

    .line 14
    .line 15
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput v0, p0, Lsb/b;->h4:I

    .line 20
    .line 21
    add-int/lit8 v0, p2, 0x6

    .line 22
    .line 23
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iput v0, p0, Lsb/b;->I4:I

    .line 28
    .line 29
    add-int/lit8 v0, p2, 0x8

    .line 30
    .line 31
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iput v0, p0, Lsb/b;->R4:I

    .line 36
    .line 37
    add-int/lit8 v0, p2, 0xa

    .line 38
    .line 39
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iput v0, p0, Lsb/b;->h5:I

    .line 44
    .line 45
    add-int/lit8 v0, p2, 0xc

    .line 46
    .line 47
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    iput v0, p0, Lsb/b;->Ua:I

    .line 52
    .line 53
    add-int/lit8 v0, p2, 0xe

    .line 54
    .line 55
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iput v0, p0, Lsb/b;->h6:I

    .line 60
    .line 61
    add-int/lit8 v0, p2, 0x10

    .line 62
    .line 63
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    iput v0, p0, Lsb/b;->R8:I

    .line 68
    .line 69
    add-int/lit8 v0, p2, 0x12

    .line 70
    .line 71
    aget-byte p1, p1, v0

    .line 72
    .line 73
    and-int/lit16 p1, p1, 0xff

    .line 74
    .line 75
    iput p1, p0, Lsb/b;->ba:I

    .line 76
    .line 77
    add-int/lit8 p1, p2, 0x14

    .line 78
    .line 79
    sub-int/2addr p1, p2

    .line 80
    return p1
.end method

.method public T0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public V0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final Y0()I
    .locals 1

    .line 1
    iget v0, p0, Lsb/b;->Ua:I

    .line 2
    .line 3
    return v0
.end method

.method public final Z0()I
    .locals 1

    .line 1
    iget v0, p0, Lsb/b;->ab:I

    .line 2
    .line 3
    return v0
.end method

.method public final a1()[LLb/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lsb/b;->bb:[LLb/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b1()I
    .locals 1

    .line 1
    iget v0, p0, Lsb/b;->Za:I

    .line 2
    .line 3
    return v0
.end method

.method public final c1()B
    .locals 1

    .line 1
    iget-byte v0, p0, Lsb/b;->Va:B

    .line 2
    .line 3
    return v0
.end method

.method public d1()Lsb/b;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lsb/b;->Xa:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lsb/b;->Xa:Z

    .line 7
    .line 8
    :cond_0
    return-object p0
.end method

.method public abstract e1([BII)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation
.end method

.method public abstract f1([BII)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation
.end method

.method public abstract g1([BII)I
.end method

.method public h1()[B
    .locals 2

    .line 1
    iget-object v0, p0, Lsb/b;->Ya:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lsb/b;->Ya:[B

    .line 5
    .line 6
    return-object v0
.end method

.method public hasMoreElements()Z
    .locals 1

    .line 1
    iget v0, p0, Lpb/c;->f:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lsb/b;->Wa:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public i0([BI)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lpb/c;->i0([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lpb/c;->l:I

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    add-int/2addr p2, v0

    .line 10
    invoke-virtual {p0, p1, p2}, Lsb/b;->D0([BI)I

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Lsb/b;->d1()Lsb/b;

    .line 14
    .line 15
    .line 16
    return v0
.end method

.method public i1([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lsb/b;->Ya:[B

    .line 2
    .line 3
    return-void
.end method

.method public final j1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lsb/b;->Ua:I

    .line 2
    .line 3
    return-void
.end method

.method public final k1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lsb/b;->ab:I

    .line 2
    .line 3
    return-void
.end method

.method public final l1([LLb/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lsb/b;->bb:[LLb/k;

    .line 2
    .line 3
    return-void
.end method

.method public final m1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lsb/b;->Za:I

    .line 2
    .line 3
    return-void
.end method

.method public final n1(B)V
    .locals 0

    .line 1
    iput-byte p1, p0, Lsb/b;->Va:B

    .line 2
    .line 3
    return-void
.end method

.method public bridge synthetic nextElement()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lsb/b;->d1()Lsb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public abstract o1([BI)I
.end method

.method public abstract p1([BI)I
.end method

.method public abstract q1([BI)I
.end method

.method public reset()V
    .locals 2

    .line 1
    invoke-super {p0}, Lpb/c;->reset()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lsb/b;->Ta:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, p0, Lsb/b;->Wa:Z

    .line 9
    .line 10
    iput-boolean v1, p0, Lsb/b;->Xa:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Lsb/b;->V3:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lsb/b;->q3:Z

    .line 15
    .line 16
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Lpb/c;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v2, ",totalParameterCount="

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget v2, p0, Lsb/b;->b4:I

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v2, ",totalDataCount="

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget v2, p0, Lsb/b;->h4:I

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, ",parameterCount="

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget v2, p0, Lsb/b;->I4:I

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v2, ",parameterOffset="

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget v2, p0, Lsb/b;->R4:I

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v2, ",parameterDisplacement="

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    iget v2, p0, Lsb/b;->h5:I

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v2, ",dataCount="

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    iget v2, p0, Lsb/b;->Ua:I

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v2, ",dataOffset="

    .line 76
    .line 77
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    iget v2, p0, Lsb/b;->h6:I

    .line 81
    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v2, ",dataDisplacement="

    .line 86
    .line 87
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    iget v2, p0, Lsb/b;->R8:I

    .line 91
    .line 92
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v2, ",setupCount="

    .line 96
    .line 97
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    iget v2, p0, Lsb/b;->ba:I

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    const-string v2, ",pad="

    .line 106
    .line 107
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    iget v2, p0, Lsb/b;->V2:I

    .line 111
    .line 112
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v2, ",pad1="

    .line 116
    .line 117
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    iget v2, p0, Lsb/b;->h3:I

    .line 121
    .line 122
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    return-object v0
.end method
