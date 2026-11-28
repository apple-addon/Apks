.class public final Lׅ/p30;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:I

.field public X:I

.field public x:I

.field public y:I

.field public А:I

.field public В:I

.field public Х:I

.field public у:I

.field public х:I


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget v2, v0, Lׅ/p30;->В:I

    .line 8
    .line 9
    iget v3, v0, Lׅ/p30;->B:I

    .line 10
    .line 11
    iget v4, v0, Lׅ/p30;->А:I

    .line 12
    .line 13
    iget v5, v0, Lׅ/p30;->A:I

    .line 14
    .line 15
    sub-int v6, v4, v2

    .line 16
    .line 17
    sub-int v7, v5, v3

    .line 18
    .line 19
    iget v8, v0, Lׅ/p30;->х:I

    .line 20
    .line 21
    iget v9, v0, Lׅ/p30;->Х:I

    .line 22
    .line 23
    iget v10, v0, Lׅ/p30;->X:I

    .line 24
    .line 25
    iget v11, v0, Lׅ/p30;->x:I

    .line 26
    .line 27
    iget v12, v0, Lׅ/p30;->y:I

    .line 28
    .line 29
    iget v13, v0, Lׅ/p30;->у:I

    .line 30
    .line 31
    const-string v14, " l="

    .line 32
    .line 33
    const-string v15, " t="

    .line 34
    .line 35
    const-string v0, "LayoutLine@"

    .line 36
    .line 37
    invoke-static {v1, v2, v0, v14, v15}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v1, " r="

    .line 42
    .line 43
    const-string v2, " b="

    .line 44
    .line 45
    invoke-static {v0, v3, v1, v4, v2}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v1, " w="

    .line 49
    .line 50
    const-string v2, " h="

    .line 51
    .line 52
    invoke-static {v0, v5, v1, v6, v2}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v1, " baseline="

    .line 56
    .line 57
    const-string v2, " start="

    .line 58
    .line 59
    invoke-static {v0, v7, v1, v8, v2}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const-string v1, " len="

    .line 63
    .line 64
    const-string v2, " lineWidth="

    .line 65
    .line 66
    invoke-static {v0, v9, v1, v10, v2}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string v1, " ellipsisLeft="

    .line 70
    .line 71
    const-string v2, " calcedEllipsisLeft="

    .line 72
    .line 73
    invoke-static {v0, v11, v1, v12, v2}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    return-object v0
.end method
