.class public final synthetic Lׅ/sm;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/sm;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/sm;->X:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/sm;->A:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lׅ/sm;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/sm;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/sm;->A:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lkotlin/jvm/functions/Function3;

    .line 13
    .line 14
    check-cast p1, Ljava/lang/String;

    .line 15
    .line 16
    check-cast p2, Ljava/lang/String;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    iput-boolean v2, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 20
    .line 21
    const-string v0, "Unknown USB"

    .line 22
    .line 23
    invoke-static {p1, v0, v2}, Lׅ/f11;->A(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-interface {v1, p1, p2, v0}, Lkotlin/jvm/functions/Function3;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p1

    .line 34
    :pswitch_0
    iget-object v0, p0, Lׅ/sm;->X:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Lׅ/se0;

    .line 37
    .line 38
    iget-object v1, p0, Lׅ/sm;->A:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v1, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 41
    .line 42
    check-cast p1, Lׅ/nb2;

    .line 43
    .line 44
    check-cast p2, Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    invoke-static {p2}, Lׅ/vp0;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-static {p2}, Lׅ/vp0;->t(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    if-eqz v2, :cond_1

    .line 58
    .line 59
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-nez v3, :cond_0

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-lez v3, :cond_1

    .line 71
    .line 72
    sget-object v3, Lׅ/vp0;->B:[Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {p2, v3}, Lcom/maxmpz/utils/Utils;->x(Ljava/lang/String;[Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    iget-object v0, v0, Lׅ/se0;->К:Ljava/util/LinkedHashMap;

    .line 79
    .line 80
    invoke-virtual {v0, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Ljava/io/File;

    .line 85
    .line 86
    const/4 v2, -0x1

    .line 87
    if-eq v3, v2, :cond_1

    .line 88
    .line 89
    if-eqz v0, :cond_1

    .line 90
    .line 91
    new-instance v2, Ljava/io/File;

    .line 92
    .line 93
    invoke-direct {v2, v0, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v2}, Lׅ/nb2;->В(Ljava/io/File;)V

    .line 97
    .line 98
    .line 99
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 100
    iput-boolean p1, v1, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 101
    .line 102
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 103
    .line 104
    return-object p1

    .line 105
    :pswitch_1
    iget-object v0, p0, Lׅ/sm;->X:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v0, Lׅ/se0;

    .line 108
    .line 109
    iget-object v1, p0, Lׅ/sm;->A:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v1, Lkotlin/jvm/internal/Ref$IntRef;

    .line 112
    .line 113
    check-cast p1, Lׅ/nb2;

    .line 114
    .line 115
    check-cast p2, Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    invoke-static {p2}, Lׅ/vp0;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    sget-object v2, Lׅ/vp0;->B:[Ljava/lang/String;

    .line 125
    .line 126
    invoke-static {p2, v2}, Lcom/maxmpz/utils/Utils;->x(Ljava/lang/String;[Ljava/lang/String;)I

    .line 127
    .line 128
    .line 129
    move-result p2

    .line 130
    const/4 v2, -0x1

    .line 131
    if-eq p2, v2, :cond_3

    .line 132
    .line 133
    if-eqz p1, :cond_3

    .line 134
    .line 135
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    if-nez p2, :cond_2

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_2
    iget-object p2, v0, Lׅ/se0;->К:Ljava/util/LinkedHashMap;

    .line 143
    .line 144
    invoke-interface {p2, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result p2

    .line 148
    if-eqz p2, :cond_3

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 152
    :goto_2
    if-eqz p1, :cond_4

    .line 153
    .line 154
    iget p1, v1, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 155
    .line 156
    add-int/lit8 p1, p1, 0x1

    .line 157
    .line 158
    iput p1, v1, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 159
    .line 160
    :cond_4
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 161
    .line 162
    return-object p1

    .line 163
    :pswitch_2
    iget-object v0, p0, Lׅ/sm;->X:Ljava/lang/Object;

    .line 164
    .line 165
    check-cast v0, [Lkotlin/coroutines/CoroutineContext;

    .line 166
    .line 167
    iget-object v1, p0, Lׅ/sm;->A:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v1, Lkotlin/jvm/internal/Ref$IntRef;

    .line 170
    .line 171
    check-cast p1, Lkotlin/Unit;

    .line 172
    .line 173
    check-cast p2, Lkotlin/coroutines/CoroutineContext$Element;

    .line 174
    .line 175
    const-string v2, "<unused var>"

    .line 176
    .line 177
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    const-string p1, "element"

    .line 181
    .line 182
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    iget p1, v1, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 186
    .line 187
    add-int/lit8 v2, p1, 0x1

    .line 188
    .line 189
    iput v2, v1, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 190
    .line 191
    aput-object p2, v0, p1

    .line 192
    .line 193
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 194
    .line 195
    return-object p1

    .line 196
    nop

    .line 197
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
