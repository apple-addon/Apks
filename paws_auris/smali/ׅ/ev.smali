.class public final Lׅ/ev;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Z

.field public final B:I

.field public X:Ljava/lang/Object;

.field public x:Ljava/lang/Object;

.field public А:I

.field public final synthetic В:I

.field public Х:Ljava/lang/Object;

.field public х:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/ev;->В:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lׅ/ev;->B:I

    return-void
.end method

.method public constructor <init>(Lׅ/c5;Ljava/util/ArrayList;[I[I)V
    .locals 10

    const/4 v0, 0x0

    iput v0, p0, Lׅ/ev;->В:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Lׅ/ev;->х:Ljava/lang/Object;

    .line 4
    iput-object p3, p0, Lׅ/ev;->Х:Ljava/lang/Object;

    .line 5
    iput-object p4, p0, Lׅ/ev;->X:Ljava/lang/Object;

    .line 6
    invoke-static {p3, v0}, Ljava/util/Arrays;->fill([II)V

    .line 7
    invoke-static {p4, v0}, Ljava/util/Arrays;->fill([II)V

    .line 8
    iput-object p1, p0, Lׅ/ev;->x:Ljava/lang/Object;

    .line 9
    iget-object v1, p1, Lׅ/c5;->A:Ljava/lang/Object;

    check-cast v1, Lׅ/p9;

    iget-object v2, v1, Lׅ/p9;->X:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    .line 10
    iput v2, p0, Lׅ/ev;->B:I

    .line 11
    iget-object v1, v1, Lׅ/p9;->x:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    .line 12
    iput v1, p0, Lׅ/ev;->А:I

    const/4 v3, 0x1

    .line 13
    iput-boolean v3, p0, Lׅ/ev;->A:Z

    .line 14
    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lׅ/dv;

    :goto_0
    if-eqz v4, :cond_1

    .line 15
    iget v5, v4, Lׅ/dv;->В:I

    if-nez v5, :cond_1

    iget v4, v4, Lׅ/dv;->B:I

    if-eqz v4, :cond_2

    .line 16
    :cond_1
    new-instance v4, Lׅ/dv;

    invoke-direct {v4, v0, v0, v0}, Lׅ/dv;-><init>(III)V

    invoke-virtual {p2, v0, v4}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 17
    :cond_2
    new-instance v4, Lׅ/dv;

    invoke-direct {v4, v2, v1, v0}, Lׅ/dv;-><init>(III)V

    invoke-virtual {p2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :cond_3
    if-ge v2, v1, :cond_5

    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v2, v2, 0x1

    check-cast v4, Lׅ/dv;

    const/4 v5, 0x0

    .line 19
    :goto_1
    iget v6, v4, Lׅ/dv;->А:I

    if-ge v5, v6, :cond_3

    .line 20
    iget v6, v4, Lׅ/dv;->В:I

    add-int/2addr v6, v5

    .line 21
    iget v7, v4, Lׅ/dv;->B:I

    add-int/2addr v7, v5

    .line 22
    invoke-virtual {p1, v6, v7}, Lׅ/c5;->р(II)Z

    move-result v8

    if-eqz v8, :cond_4

    const/4 v8, 0x1

    goto :goto_2

    :cond_4
    const/4 v8, 0x2

    :goto_2
    shl-int/lit8 v9, v7, 0x4

    or-int/2addr v9, v8

    .line 23
    aput v9, p3, v6

    shl-int/lit8 v6, v6, 0x4

    or-int/2addr v6, v8

    .line 24
    aput v6, p4, v7

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    .line 25
    :cond_5
    iget-boolean v1, p0, Lׅ/ev;->A:Z

    if-eqz v1, :cond_b

    .line 26
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_3
    if-ge v3, v1, :cond_b

    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v3, v3, 0x1

    check-cast v4, Lׅ/dv;

    .line 27
    :goto_4
    iget v5, v4, Lׅ/dv;->В:I

    if-ge v2, v5, :cond_a

    .line 28
    aget v5, p3, v2

    if-nez v5, :cond_9

    .line 29
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v6, 0x0

    const/4 v7, 0x0

    :goto_5
    if-ge v6, v5, :cond_9

    .line 30
    invoke-virtual {p2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lׅ/dv;

    .line 31
    :goto_6
    iget v9, v8, Lׅ/dv;->B:I

    if-ge v7, v9, :cond_8

    .line 32
    aget v9, p4, v7

    if-nez v9, :cond_7

    .line 33
    invoke-virtual {p1, v2, v7}, Lׅ/c5;->О(II)Z

    move-result v9

    if-eqz v9, :cond_7

    .line 34
    invoke-virtual {p1, v2, v7}, Lׅ/c5;->р(II)Z

    move-result v5

    if-eqz v5, :cond_6

    const/16 v5, 0x8

    goto :goto_7

    :cond_6
    const/4 v5, 0x4

    :goto_7
    shl-int/lit8 v6, v7, 0x4

    or-int/2addr v6, v5

    .line 35
    aput v6, p3, v2

    shl-int/lit8 v6, v2, 0x4

    or-int/2addr v5, v6

    .line 36
    aput v5, p4, v7

    goto :goto_8

    :cond_7
    add-int/lit8 v7, v7, 0x1

    goto :goto_6

    .line 37
    :cond_8
    iget v7, v8, Lׅ/dv;->А:I

    add-int/2addr v7, v9

    add-int/lit8 v6, v6, 0x1

    goto :goto_5

    :cond_9
    :goto_8
    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    .line 38
    :cond_a
    iget v2, v4, Lׅ/dv;->А:I

    add-int/2addr v2, v5

    goto :goto_3

    :cond_b
    return-void
.end method

.method public static В(Ljava/util/ArrayDeque;IZ)Lׅ/gv;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lׅ/gv;

    .line 16
    .line 17
    iget v1, v0, Lׅ/gv;->В:I

    .line 18
    .line 19
    if-ne v1, p1, :cond_0

    .line 20
    .line 21
    iget-boolean v1, v0, Lׅ/gv;->А:Z

    .line 22
    .line 23
    if-ne v1, p2, :cond_0

    .line 24
    .line 25
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_3

    .line 35
    .line 36
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Lׅ/gv;

    .line 41
    .line 42
    if-eqz p2, :cond_2

    .line 43
    .line 44
    iget v1, p1, Lׅ/gv;->B:I

    .line 45
    .line 46
    add-int/lit8 v1, v1, -0x1

    .line 47
    .line 48
    iput v1, p1, Lׅ/gv;->B:I

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    iget v1, p1, Lׅ/gv;->B:I

    .line 52
    .line 53
    add-int/lit8 v1, v1, 0x1

    .line 54
    .line 55
    iput v1, p1, Lׅ/gv;->B:I

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    return-object v0
.end method


# virtual methods
.method public B(Lׅ/f71;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ev;->Х:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/f71;

    .line 4
    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lׅ/ev;->Х:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/ev;->x:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/sh0;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget p1, p1, Lׅ/f71;->x:I

    .line 18
    .line 19
    iput p1, p0, Lׅ/ev;->А:I

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    iput-object p1, p0, Lׅ/ev;->Х:Ljava/lang/Object;

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    iput p1, p0, Lׅ/ev;->А:I

    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 9

    .line 1
    iget v0, p0, Lׅ/ev;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v0, v1}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget v1, p0, Lׅ/ev;->А:I

    .line 24
    .line 25
    iget-object v2, p0, Lׅ/ev;->X:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v2, Lׅ/rj0;

    .line 28
    .line 29
    iget-object v3, p0, Lׅ/ev;->x:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v3, Lׅ/sh0;

    .line 32
    .line 33
    iget-object v4, p0, Lׅ/ev;->х:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v4, Lׅ/n82;

    .line 36
    .line 37
    iget-object v5, p0, Lׅ/ev;->Х:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v5, Lׅ/f71;

    .line 40
    .line 41
    iget-boolean v6, p0, Lׅ/ev;->A:Z

    .line 42
    .line 43
    new-instance v7, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    const-string v8, "LayoutState"

    .line 46
    .line 47
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v0, "{index="

    .line 54
    .line 55
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget v0, p0, Lׅ/ev;->B:I

    .line 59
    .line 60
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v0, ", count="

    .line 64
    .line 65
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v0, ", layoutEngine="

    .line 72
    .line 73
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v0, ", reorderSupport="

    .line 80
    .line 81
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v0, ", viewPool="

    .line 88
    .line 89
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v0, ", provider="

    .line 96
    .line 97
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v0, ", leSetupOnceOnMainDone="

    .line 104
    .line 105
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string v0, "}"

    .line 112
    .line 113
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    return-object v0

    .line 121
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public А(Lׅ/sh0;I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/ev;->x:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lׅ/sh0;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p2, "Check failed."

    .line 19
    .line 20
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    :goto_0
    iput-object p1, p0, Lׅ/ev;->x:Ljava/lang/Object;

    .line 25
    .line 26
    iget-object v0, p0, Lׅ/ev;->Х:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Lׅ/f71;

    .line 29
    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    if-ltz p2, :cond_2

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    iget p2, v0, Lׅ/f71;->x:I

    .line 38
    .line 39
    :goto_1
    iput p2, p0, Lׅ/ev;->А:I

    .line 40
    .line 41
    :cond_3
    return-void
.end method
