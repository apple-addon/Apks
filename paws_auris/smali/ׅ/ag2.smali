.class public final Lׅ/ag2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/rg2;


# instance fields
.field public final synthetic A:Lׅ/rg2;

.field public final synthetic B:I

.field public final synthetic X:Lׅ/lg2;


# direct methods
.method public synthetic constructor <init>(Lׅ/lg2;Lׅ/rg2;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/ag2;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/ag2;->A:Lׅ/rg2;

    .line 4
    .line 5
    iput-object p1, p0, Lׅ/ag2;->X:Lׅ/lg2;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final e(Ljava/lang/String;JJJ)V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/ag2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/ag2;->A:Lׅ/rg2;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    move-object v2, p1

    .line 11
    move-wide v3, p2

    .line 12
    move-wide v5, p4

    .line 13
    move-wide/from16 v7, p6

    .line 14
    .line 15
    invoke-interface/range {v1 .. v8}, Lׅ/rg2;->e(Ljava/lang/String;JJJ)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void

    .line 19
    :pswitch_0
    iget-object v2, p0, Lׅ/ag2;->A:Lׅ/rg2;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    move-object v3, p1

    .line 24
    move-wide v4, p2

    .line 25
    move-wide v6, p4

    .line 26
    move-wide/from16 v8, p6

    .line 27
    .line 28
    invoke-interface/range {v2 .. v9}, Lׅ/rg2;->e(Ljava/lang/String;JJJ)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final о(Ljava/lang/String;JILjava/lang/Object;JJ)V
    .locals 13

    .line 1
    iget v0, p0, Lׅ/ag2;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/ag2;->X:Lׅ/lg2;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lׅ/ag2;->A:Lׅ/rg2;

    .line 9
    .line 10
    if-eqz v2, :cond_2

    .line 11
    .line 12
    const/16 v0, 0x7d1

    .line 13
    .line 14
    move/from16 v7, p4

    .line 15
    .line 16
    if-ne v7, v0, :cond_1

    .line 17
    .line 18
    iget v3, v1, Lׅ/lg2;->y:I

    .line 19
    .line 20
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const/4 v4, 0x1

    .line 25
    new-array v4, v4, [Ljava/lang/Object;

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    aput-object v3, v4, v5

    .line 29
    .line 30
    iget-object v3, v1, Lׅ/nk2;->В:Lׅ/sn0;

    .line 31
    .line 32
    iget-object v5, v3, Lׅ/sn0;->В:Ljava/lang/String;

    .line 33
    .line 34
    const-string v6, "Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d"

    .line 35
    .line 36
    invoke-virtual {v3, v6, v4}, Lׅ/sn0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-static {v5, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    iget-object v1, v1, Lׅ/lg2;->x:Lׅ/ip1;

    .line 44
    .line 45
    iget-object v1, v1, Lׅ/ip1;->A:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v1, Lׅ/hd1;

    .line 48
    .line 49
    iget-object v1, v1, Lׅ/hd1;->x:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_0

    .line 60
    .line 61
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, Lׅ/fk;

    .line 66
    .line 67
    iget v4, v3, Lׅ/fk;->В:I

    .line 68
    .line 69
    packed-switch v4, :pswitch_data_1

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :pswitch_0
    iget-object v3, v3, Lׅ/fk;->B:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v3, Lׅ/jr0;

    .line 76
    .line 77
    invoke-virtual {v3}, Lׅ/jr0;->A()V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_0
    const/16 v6, 0x7d1

    .line 82
    .line 83
    move-object v3, p1

    .line 84
    move-wide v4, p2

    .line 85
    move-object/from16 v7, p5

    .line 86
    .line 87
    move-wide/from16 v8, p6

    .line 88
    .line 89
    move-wide/from16 v10, p8

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_1
    move v6, v7

    .line 93
    move-object v3, p1

    .line 94
    move-wide v4, p2

    .line 95
    move-wide/from16 v8, p6

    .line 96
    .line 97
    move-wide/from16 v10, p8

    .line 98
    .line 99
    move-object/from16 v7, p5

    .line 100
    .line 101
    :goto_1
    invoke-interface/range {v2 .. v11}, Lׅ/rg2;->о(Ljava/lang/String;JILjava/lang/Object;JJ)V

    .line 102
    .line 103
    .line 104
    :cond_2
    return-void

    .line 105
    :pswitch_1
    move/from16 v7, p4

    .line 106
    .line 107
    const/4 v0, 0x0

    .line 108
    iput-object v0, v1, Lׅ/lg2;->X:Ljava/lang/Long;

    .line 109
    .line 110
    iget-object v3, p0, Lׅ/ag2;->A:Lׅ/rg2;

    .line 111
    .line 112
    if-eqz v3, :cond_3

    .line 113
    .line 114
    move-object v4, p1

    .line 115
    move-wide v5, p2

    .line 116
    move-object/from16 v8, p5

    .line 117
    .line 118
    move-wide/from16 v9, p6

    .line 119
    .line 120
    move-wide/from16 v11, p8

    .line 121
    .line 122
    invoke-interface/range {v3 .. v12}, Lׅ/rg2;->о(Ljava/lang/String;JILjava/lang/Object;JJ)V

    .line 123
    .line 124
    .line 125
    :cond_3
    return-void

    .line 126
    nop

    .line 127
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
    .end packed-switch

    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
