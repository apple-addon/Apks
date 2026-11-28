.class public final Lru/rustore/sdk/pay/internal/m7$a;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/m7;->a(Lru/rustore/sdk/pay/model/PurchaseId;)Lru/rustore/sdk/reactive/single/Single;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/m7;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/m7;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/m7$a;->a:Lru/rustore/sdk/pay/internal/m7;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/sa;

    .line 2
    .line 3
    const-string v0, "paymentExtras"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/sa;->c:Lru/rustore/sdk/pay/internal/q5;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/m7$a;->a:Lru/rustore/sdk/pay/internal/m7;

    .line 13
    .line 14
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/m7;->b:Lru/rustore/sdk/pay/internal/h6;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/h6;->a:Lru/rustore/sdk/pay/internal/x3;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/x3;->a:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/m7$a;->a:Lru/rustore/sdk/pay/internal/m7;

    .line 30
    .line 31
    iget-object v1, p1, Lru/rustore/sdk/pay/internal/sa;->a:Ljava/util/List;

    .line 32
    .line 33
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/m7;->e:Lru/rustore/sdk/pay/internal/k0;

    .line 34
    .line 35
    new-instance v2, Lru/rustore/sdk/pay/model/PackageName;

    .line 36
    .line 37
    const-string v3, "ru.sberbankmobile"

    .line 38
    .line 39
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/model/PackageName;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/k0;->a:Lru/rustore/sdk/pay/internal/j0;

    .line 46
    .line 47
    invoke-virtual {v0, v2}, Lru/rustore/sdk/pay/internal/j0;->a(Lru/rustore/sdk/pay/model/PackageName;)Lru/rustore/sdk/pay/internal/i0;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget-boolean v0, v0, Lru/rustore/sdk/pay/internal/i0;->a:Z

    .line 52
    .line 53
    sget-object v2, Lru/rustore/sdk/pay/internal/qb$f;->a:Lru/rustore/sdk/pay/internal/qb$f;

    .line 54
    .line 55
    invoke-interface {v1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_4

    .line 60
    .line 61
    if-nez v0, :cond_4

    .line 62
    .line 63
    new-instance v0, Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    const/4 v3, 0x0

    .line 77
    const/4 v4, 0x0

    .line 78
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    if-eqz v5, :cond_3

    .line 83
    .line 84
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    const/4 v6, 0x1

    .line 89
    if-nez v4, :cond_2

    .line 90
    .line 91
    invoke-static {v5, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-eqz v7, :cond_2

    .line 96
    .line 97
    const/4 v4, 0x1

    .line 98
    const/4 v6, 0x0

    .line 99
    :cond_2
    if-eqz v6, :cond_1

    .line 100
    .line 101
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_3
    move-object v1, v0

    .line 106
    :cond_4
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/m7$a;->a:Lru/rustore/sdk/pay/internal/m7;

    .line 107
    .line 108
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/m7;->c:Lru/rustore/sdk/pay/internal/ec;

    .line 109
    .line 110
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/ec;->a:Ljava/util/List;

    .line 114
    .line 115
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/m7$a;->a:Lru/rustore/sdk/pay/internal/m7;

    .line 116
    .line 117
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/sa;->b:Lru/rustore/sdk/pay/internal/qb;

    .line 118
    .line 119
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    .line 121
    .line 122
    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->y(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_5

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_5
    const/4 v2, 0x0

    .line 130
    :goto_1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/m7$a;->a:Lru/rustore/sdk/pay/internal/m7;

    .line 131
    .line 132
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/m7;->d:Lru/rustore/sdk/pay/internal/t8;

    .line 133
    .line 134
    iput-object v2, v0, Lru/rustore/sdk/pay/internal/t8;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 135
    .line 136
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/t8;->b:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 137
    .line 138
    invoke-virtual {v0, v2}, Lru/rustore/sdk/reactive/subject/MutableSubject;->emit(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/sa;->c:Lru/rustore/sdk/pay/internal/q5;

    .line 142
    .line 143
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/sa;->d:Lru/rustore/sdk/pay/internal/ue;

    .line 144
    .line 145
    const-string v3, "pspConsentStatus"

    .line 146
    .line 147
    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    new-instance v3, Lru/rustore/sdk/pay/internal/sa;

    .line 151
    .line 152
    invoke-direct {v3, v1, v2, v0, p1}, Lru/rustore/sdk/pay/internal/sa;-><init>(Ljava/util/List;Lru/rustore/sdk/pay/internal/qb;Lru/rustore/sdk/pay/internal/q5;Lru/rustore/sdk/pay/internal/ue;)V

    .line 153
    .line 154
    .line 155
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/m7$a;->a:Lru/rustore/sdk/pay/internal/m7;

    .line 156
    .line 157
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/m7;->a:Lru/rustore/sdk/pay/internal/cb;

    .line 158
    .line 159
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/cb;->b:Lru/rustore/sdk/pay/internal/y3;

    .line 163
    .line 164
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    .line 166
    .line 167
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/y3;->a:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 168
    .line 169
    invoke-virtual {p1, v3}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    return-object v3
.end method
