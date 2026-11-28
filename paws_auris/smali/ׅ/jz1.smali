.class public final synthetic Lׅ/jz1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Lkotlin/jvm/internal/Ref$BooleanRef;

.field public final synthetic B:Ljava/lang/Object;

.field public final synthetic K:Ljava/util/HashMap;

.field public final synthetic X:Lׅ/yf0;

.field public final synthetic x:Lkotlin/jvm/internal/Ref$BooleanRef;

.field public final synthetic y:Lׅ/kc0;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Lkotlin/jvm/internal/Ref$BooleanRef;Lׅ/yf0;Lkotlin/jvm/internal/Ref$BooleanRef;Lׅ/kc0;Ljava/util/HashMap;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/jz1;->B:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/jz1;->A:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/jz1;->X:Lׅ/yf0;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/jz1;->x:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/jz1;->y:Lׅ/kc0;

    .line 13
    .line 14
    iput-object p6, p0, Lׅ/jz1;->K:Ljava/util/HashMap;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 15

    .line 1
    iget-object v0, p0, Lׅ/jz1;->B:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/jz1;->A:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/jz1;->X:Lׅ/yf0;

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/jz1;->x:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 8
    .line 9
    iget-object v4, p0, Lׅ/jz1;->y:Lׅ/kc0;

    .line 10
    .line 11
    iget-object v5, p0, Lׅ/jz1;->K:Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    const/4 v7, 0x1

    .line 22
    if-eqz v6, :cond_7

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    invoke-static {v2, v1}, Lׅ/u31;->К(Lׅ/yf0;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 29
    .line 30
    .line 31
    iget-boolean v8, v1, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 32
    .line 33
    if-nez v8, :cond_6

    .line 34
    .line 35
    sget-boolean v8, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 36
    .line 37
    sget-boolean v8, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 38
    .line 39
    if-eqz v8, :cond_1

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    move-object v8, v6

    .line 46
    check-cast v8, Lׅ/ln1;

    .line 47
    .line 48
    invoke-virtual {v8}, Ljava/lang/Thread;->isAlive()Z

    .line 49
    .line 50
    .line 51
    move-result v9

    .line 52
    const/4 v10, 0x0

    .line 53
    if-nez v9, :cond_3

    .line 54
    .line 55
    iget-object v9, v8, Lׅ/ln1;->P:Ljava/lang/Exception;

    .line 56
    .line 57
    if-eqz v9, :cond_2

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 61
    .line 62
    .line 63
    move-result-wide v11

    .line 64
    iget-object v9, v8, Lׅ/ln1;->K:Lׅ/k50;

    .line 65
    .line 66
    invoke-virtual {v9, v10}, Lׅ/k50;->В(Z)I

    .line 67
    .line 68
    .line 69
    move-result v9

    .line 70
    iget-object v8, v8, Lׅ/ln1;->X:Lׅ/ck0;

    .line 71
    .line 72
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 73
    .line 74
    .line 75
    move-result-wide v13

    .line 76
    sub-long/2addr v13, v11

    .line 77
    invoke-virtual {v8, v13, v14}, Lׅ/ck0;->В(J)V

    .line 78
    .line 79
    .line 80
    new-instance v8, Lׅ/kb2;

    .line 81
    .line 82
    invoke-direct {v8, v9, v7}, Lׅ/kb2;-><init>(IZ)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_3
    :goto_0
    new-instance v8, Lׅ/kb2;

    .line 87
    .line 88
    invoke-direct {v8, v10, v10}, Lׅ/kb2;-><init>(IZ)V

    .line 89
    .line 90
    .line 91
    :goto_1
    iget-boolean v9, v8, Lׅ/kb2;->В:Z

    .line 92
    .line 93
    if-eqz v9, :cond_4

    .line 94
    .line 95
    iget v8, v8, Lׅ/kb2;->B:I

    .line 96
    .line 97
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    invoke-virtual {v5, v6, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    :cond_4
    invoke-static {v2, v1}, Lׅ/u31;->К(Lׅ/yf0;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 105
    .line 106
    .line 107
    iget-boolean v6, v1, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 108
    .line 109
    if-nez v6, :cond_5

    .line 110
    .line 111
    sget-boolean v6, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 112
    .line 113
    if-eqz v6, :cond_0

    .line 114
    .line 115
    :cond_5
    iput-boolean v7, v3, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_6
    :goto_2
    iput-boolean v7, v3, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 119
    .line 120
    :cond_7
    :goto_3
    invoke-static {v2, v1}, Lׅ/u31;->К(Lׅ/yf0;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 121
    .line 122
    .line 123
    iget-boolean v0, v1, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 124
    .line 125
    if-nez v0, :cond_8

    .line 126
    .line 127
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 128
    .line 129
    sget-boolean v0, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->A:Z

    .line 130
    .line 131
    if-eqz v0, :cond_9

    .line 132
    .line 133
    :cond_8
    iput-boolean v7, v3, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 134
    .line 135
    :cond_9
    new-instance v0, Lׅ/l32;

    .line 136
    .line 137
    sget-object v1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 138
    .line 139
    iget-boolean v2, v3, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 140
    .line 141
    xor-int/2addr v2, v7

    .line 142
    invoke-direct {v0, v1, v2}, Lׅ/l32;-><init>(Ljava/lang/Object;Z)V

    .line 143
    .line 144
    .line 145
    return-object v0
.end method
