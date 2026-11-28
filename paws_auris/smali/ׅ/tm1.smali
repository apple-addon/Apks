.class public final Lׅ/tm1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/f82;


# instance fields
.field public final A:Lׅ/kk0;

.field public final B:Lׅ/e82;

.field public final А:Landroid/os/Bundle;

.field public final В:Landroid/app/Application;

.field public final х:Lׅ/pm1;


# direct methods
.method public constructor <init>(Landroid/app/Application;Lׅ/sm1;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p2}, Lׅ/sm1;->getSavedStateRegistry()Lׅ/pm1;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lׅ/tm1;->х:Lׅ/pm1;

    .line 9
    .line 10
    invoke-interface {p2}, Lׅ/qk0;->getLifecycle()Lׅ/kk0;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iput-object p2, p0, Lׅ/tm1;->A:Lׅ/kk0;

    .line 15
    .line 16
    iput-object p3, p0, Lׅ/tm1;->А:Landroid/os/Bundle;

    .line 17
    .line 18
    iput-object p1, p0, Lׅ/tm1;->В:Landroid/app/Application;

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    sget-object p2, Lׅ/e82;->A:Lׅ/e82;

    .line 23
    .line 24
    if-nez p2, :cond_0

    .line 25
    .line 26
    new-instance p2, Lׅ/e82;

    .line 27
    .line 28
    invoke-direct {p2, p1}, Lׅ/e82;-><init>(Landroid/app/Application;)V

    .line 29
    .line 30
    .line 31
    sput-object p2, Lׅ/e82;->A:Lׅ/e82;

    .line 32
    .line 33
    :cond_0
    sget-object p1, Lׅ/e82;->A:Lׅ/e82;

    .line 34
    .line 35
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    new-instance p1, Lׅ/e82;

    .line 40
    .line 41
    const/4 p2, 0x0

    .line 42
    invoke-direct {p1, p2}, Lׅ/e82;-><init>(Landroid/app/Application;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    iput-object p1, p0, Lׅ/tm1;->B:Lׅ/e82;

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Class;)Lׅ/c82;
    .locals 1

    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 24
    invoke-virtual {p0, p1, v0}, Lׅ/tm1;->В(Ljava/lang/Class;Ljava/lang/String;)Lׅ/c82;

    move-result-object p1

    return-object p1

    .line 25
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 26
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 27
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final create(Ljava/lang/Class;Lׅ/vq;)Lׅ/c82;
    .locals 5

    const-string v0, "extras"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lׅ/cy0;->x:Lׅ/cc0;

    invoke-virtual {p2, v0}, Lׅ/vq;->В(Lׅ/uq;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_5

    .line 3
    sget-object v1, Lׅ/uh;->Х:Lׅ/qc0;

    invoke-virtual {p2, v1}, Lׅ/vq;->В(Lׅ/uq;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_3

    .line 4
    sget-object v1, Lׅ/uh;->X:Lׅ/rc0;

    invoke-virtual {p2, v1}, Lׅ/vq;->В(Lׅ/uq;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_3

    .line 5
    sget-object v0, Lׅ/e82;->х:Lׅ/xy;

    invoke-virtual {p2, v0}, Lׅ/vq;->В(Lׅ/uq;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Application;

    .line 6
    const-class v1, Lׅ/g5;

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    .line 7
    sget-object v2, Lׅ/um1;->В:Ljava/util/List;

    .line 8
    invoke-static {p1, v2}, Lׅ/um1;->В(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;

    move-result-object v2

    goto :goto_0

    .line 9
    :cond_0
    sget-object v2, Lׅ/um1;->B:Ljava/util/List;

    .line 10
    invoke-static {p1, v2}, Lׅ/um1;->В(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;

    move-result-object v2

    :goto_0
    if-nez v2, :cond_1

    .line 11
    iget-object v0, p0, Lׅ/tm1;->B:Lׅ/e82;

    invoke-virtual {v0, p1, p2}, Lׅ/e82;->create(Ljava/lang/Class;Lׅ/vq;)Lׅ/c82;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    if-eqz v0, :cond_2

    .line 12
    invoke-static {p2}, Lׅ/uh;->C(Lׅ/vq;)Lׅ/jm1;

    move-result-object p2

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v0, v1, v4

    aput-object p2, v1, v3

    .line 13
    invoke-static {p1, v2, v1}, Lׅ/um1;->B(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lׅ/c82;

    move-result-object p1

    return-object p1

    .line 14
    :cond_2
    invoke-static {p2}, Lׅ/uh;->C(Lׅ/vq;)Lׅ/jm1;

    move-result-object p2

    new-array v0, v3, [Ljava/lang/Object;

    aput-object p2, v0, v4

    invoke-static {p1, v2, v0}, Lׅ/um1;->B(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lׅ/c82;

    move-result-object p1

    return-object p1

    .line 15
    :cond_3
    iget-object p2, p0, Lׅ/tm1;->A:Lׅ/kk0;

    if-eqz p2, :cond_4

    .line 16
    invoke-virtual {p0, p1, v0}, Lׅ/tm1;->В(Ljava/lang/Class;Ljava/lang/String;)Lׅ/c82;

    move-result-object p1

    return-object p1

    .line 17
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 18
    const-string p2, "SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel."

    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 20
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 21
    const-string p2, "VIEW_MODEL_KEY must always be provided by ViewModelProvider"

    .line 22
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final create(Lkotlin/reflect/KClass;Lׅ/vq;)Lׅ/c82;
    .locals 0

    .line 1
    invoke-static {p1}, Lkotlin/text/CharsKt;->getJavaClass(Lkotlin/reflect/KClass;)Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lׅ/tm1;->create(Ljava/lang/Class;Lׅ/vq;)Lׅ/c82;

    move-result-object p1

    return-object p1
.end method

.method public final В(Ljava/lang/Class;Ljava/lang/String;)Lׅ/c82;
    .locals 9

    .line 1
    const-string v0, "modelClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/tm1;->A:Lׅ/kk0;

    .line 7
    .line 8
    if-eqz v0, :cond_7

    .line 9
    .line 10
    const-class v1, Lׅ/g5;

    .line 11
    .line 12
    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, p0, Lׅ/tm1;->В:Landroid/app/Application;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    sget-object v3, Lׅ/um1;->В:Ljava/util/List;

    .line 23
    .line 24
    invoke-static {p1, v3}, Lׅ/um1;->В(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget-object v3, Lׅ/um1;->B:Ljava/util/List;

    .line 30
    .line 31
    invoke-static {p1, v3}, Lׅ/um1;->В(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    :goto_0
    if-nez v3, :cond_3

    .line 36
    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    iget-object p2, p0, Lׅ/tm1;->B:Lׅ/e82;

    .line 40
    .line 41
    invoke-virtual {p2, p1}, Lׅ/e82;->create(Ljava/lang/Class;)Lׅ/c82;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1

    .line 46
    :cond_1
    sget-object p2, Lׅ/e80;->B:Lׅ/e80;

    .line 47
    .line 48
    if-nez p2, :cond_2

    .line 49
    .line 50
    new-instance p2, Lׅ/e80;

    .line 51
    .line 52
    const/4 v0, 0x3

    .line 53
    invoke-direct {p2, v0}, Lׅ/e80;-><init>(I)V

    .line 54
    .line 55
    .line 56
    sput-object p2, Lׅ/e80;->B:Lׅ/e80;

    .line 57
    .line 58
    :cond_2
    sget-object p2, Lׅ/e80;->B:Lׅ/e80;

    .line 59
    .line 60
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p1}, Lׅ/vs;->Н(Ljava/lang/Class;)Lׅ/c82;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    return-object p1

    .line 68
    :cond_3
    iget-object v4, p0, Lׅ/tm1;->х:Lׅ/pm1;

    .line 69
    .line 70
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object v5, p0, Lׅ/tm1;->А:Landroid/os/Bundle;

    .line 74
    .line 75
    invoke-virtual {v4, p2}, Lׅ/pm1;->В(Ljava/lang/String;)Landroid/os/Bundle;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    invoke-static {v6, v5}, Lׅ/lp1;->х(Landroid/os/Bundle;Landroid/os/Bundle;)Lׅ/jm1;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    new-instance v6, Lׅ/km1;

    .line 84
    .line 85
    invoke-direct {v6, p2, v5}, Lׅ/km1;-><init>(Ljava/lang/String;Lׅ/jm1;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v6, v4, v0}, Lׅ/km1;->B(Lׅ/pm1;Lׅ/kk0;)V

    .line 89
    .line 90
    .line 91
    move-object p2, v0

    .line 92
    check-cast p2, Lׅ/sk0;

    .line 93
    .line 94
    iget-object p2, p2, Lׅ/sk0;->А:Lׅ/jk0;

    .line 95
    .line 96
    sget-object v7, Lׅ/jk0;->A:Lׅ/jk0;

    .line 97
    .line 98
    const/4 v8, 0x1

    .line 99
    if-eq p2, v7, :cond_5

    .line 100
    .line 101
    sget-object v7, Lׅ/jk0;->x:Lׅ/jk0;

    .line 102
    .line 103
    invoke-virtual {p2, v7}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 104
    .line 105
    .line 106
    move-result p2

    .line 107
    if-ltz p2, :cond_4

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_4
    new-instance p2, Lׅ/lt;

    .line 111
    .line 112
    invoke-direct {p2, v0, v8, v4}, Lׅ/lt;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, p2}, Lׅ/kk0;->В(Lׅ/pk0;)V

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_5
    :goto_1
    invoke-virtual {v4}, Lׅ/pm1;->A()V

    .line 120
    .line 121
    .line 122
    :goto_2
    const/4 p2, 0x0

    .line 123
    if-eqz v1, :cond_6

    .line 124
    .line 125
    if-eqz v2, :cond_6

    .line 126
    .line 127
    const/4 v0, 0x2

    .line 128
    new-array v0, v0, [Ljava/lang/Object;

    .line 129
    .line 130
    aput-object v2, v0, p2

    .line 131
    .line 132
    aput-object v5, v0, v8

    .line 133
    .line 134
    invoke-static {p1, v3, v0}, Lׅ/um1;->B(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lׅ/c82;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    goto :goto_3

    .line 139
    :cond_6
    new-array v0, v8, [Ljava/lang/Object;

    .line 140
    .line 141
    aput-object v5, v0, p2

    .line 142
    .line 143
    invoke-static {p1, v3, v0}, Lׅ/um1;->B(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lׅ/c82;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    :goto_3
    const-string p2, "androidx.lifecycle.savedstate.vm.tag"

    .line 148
    .line 149
    invoke-virtual {p1, p2, v6}, Lׅ/c82;->addCloseable(Ljava/lang/String;Ljava/lang/AutoCloseable;)V

    .line 150
    .line 151
    .line 152
    return-object p1

    .line 153
    :cond_7
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 154
    .line 155
    const-string p2, "SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras)."

    .line 156
    .line 157
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    throw p1
.end method
