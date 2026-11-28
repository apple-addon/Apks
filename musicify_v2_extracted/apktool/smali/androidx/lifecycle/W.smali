.class public final Landroidx/lifecycle/W;
.super Landroidx/lifecycle/e0$e;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/e0$c;


# instance fields
.field public final a:Landroid/app/Application;

.field public final b:Landroidx/lifecycle/e0$a;

.field public final c:Landroid/os/Bundle;

.field public final d:Landroidx/lifecycle/u;

.field public final e:Lk5/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/e0$e;-><init>()V

    .line 2
    new-instance v0, Landroidx/lifecycle/e0$a;

    invoke-direct {v0}, Landroidx/lifecycle/e0$a;-><init>()V

    iput-object v0, p0, Landroidx/lifecycle/W;->b:Landroidx/lifecycle/e0$a;

    return-void
.end method

.method public constructor <init>(Landroid/app/Application;Lk5/e;Landroid/os/Bundle;)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LambdaLast"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Landroidx/lifecycle/e0$e;-><init>()V

    .line 4
    invoke-interface {p2}, Lk5/e;->getSavedStateRegistry()Lk5/c;

    move-result-object v0

    iput-object v0, p0, Landroidx/lifecycle/W;->e:Lk5/c;

    .line 5
    invoke-interface {p2}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    move-result-object p2

    iput-object p2, p0, Landroidx/lifecycle/W;->d:Landroidx/lifecycle/u;

    .line 6
    iput-object p3, p0, Landroidx/lifecycle/W;->c:Landroid/os/Bundle;

    .line 7
    iput-object p1, p0, Landroidx/lifecycle/W;->a:Landroid/app/Application;

    if-eqz p1, :cond_1

    .line 8
    sget-object p2, Landroidx/lifecycle/e0$a;->c:Landroidx/lifecycle/e0$a;

    if-nez p2, :cond_0

    .line 9
    new-instance p2, Landroidx/lifecycle/e0$a;

    invoke-direct {p2, p1}, Landroidx/lifecycle/e0$a;-><init>(Landroid/app/Application;)V

    .line 10
    sput-object p2, Landroidx/lifecycle/e0$a;->c:Landroidx/lifecycle/e0$a;

    .line 11
    :cond_0
    sget-object p1, Landroidx/lifecycle/e0$a;->c:Landroidx/lifecycle/e0$a;

    .line 12
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    goto :goto_0

    .line 13
    :cond_1
    new-instance p1, Landroidx/lifecycle/e0$a;

    invoke-direct {p1}, Landroidx/lifecycle/e0$a;-><init>()V

    .line 14
    :goto_0
    iput-object p1, p0, Landroidx/lifecycle/W;->b:Landroidx/lifecycle/e0$a;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Landroidx/lifecycle/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/lifecycle/b0;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, Landroidx/lifecycle/W;->e(Ljava/lang/Class;Ljava/lang/String;)Landroidx/lifecycle/b0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method

.method public final b(Ljava/lang/Class;Ls3/d;)Landroidx/lifecycle/b0;
    .locals 3

    .line 1
    sget-object v0, Landroidx/lifecycle/e0;->b:Landroidx/lifecycle/e0$f;

    .line 2
    .line 3
    iget-object v1, p2, Ls3/a;->a:Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/String;

    .line 10
    .line 11
    if-eqz v0, :cond_5

    .line 12
    .line 13
    sget-object v2, Landroidx/lifecycle/U;->a:Landroidx/lifecycle/U$b;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    if-eqz v2, :cond_3

    .line 20
    .line 21
    sget-object v2, Landroidx/lifecycle/U;->b:Landroidx/lifecycle/U$c;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_3

    .line 28
    .line 29
    sget-object v0, Landroidx/lifecycle/e0$a;->d:Landroidx/lifecycle/e0$a$a;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroid/app/Application;

    .line 36
    .line 37
    const-class v1, Landroidx/lifecycle/AndroidViewModel;

    .line 38
    .line 39
    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    sget-object v2, Landroidx/lifecycle/X;->a:Ljava/util/List;

    .line 48
    .line 49
    invoke-static {v2, p1}, Landroidx/lifecycle/X;->a(Ljava/util/List;Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    sget-object v2, Landroidx/lifecycle/X;->b:Ljava/util/List;

    .line 55
    .line 56
    invoke-static {v2, p1}, Landroidx/lifecycle/X;->a(Ljava/util/List;Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    :goto_0
    if-nez v2, :cond_1

    .line 61
    .line 62
    iget-object p0, p0, Landroidx/lifecycle/W;->b:Landroidx/lifecycle/e0$a;

    .line 63
    .line 64
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/e0$a;->b(Ljava/lang/Class;Ls3/d;)Landroidx/lifecycle/b0;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0

    .line 69
    :cond_1
    if-eqz v1, :cond_2

    .line 70
    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    invoke-static {p2}, Landroidx/lifecycle/U;->a(Ls3/a;)Landroidx/lifecycle/SavedStateHandle;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    filled-new-array {v0, p0}, [Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-static {p1, v2, p0}, Landroidx/lifecycle/X;->b(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Landroidx/lifecycle/b0;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0

    .line 86
    :cond_2
    invoke-static {p2}, Landroidx/lifecycle/U;->a(Ls3/a;)Landroidx/lifecycle/SavedStateHandle;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-static {p1, v2, p0}, Landroidx/lifecycle/X;->b(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Landroidx/lifecycle/b0;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0

    .line 99
    :cond_3
    iget-object p2, p0, Landroidx/lifecycle/W;->d:Landroidx/lifecycle/u;

    .line 100
    .line 101
    if-eqz p2, :cond_4

    .line 102
    .line 103
    invoke-virtual {p0, p1, v0}, Landroidx/lifecycle/W;->e(Ljava/lang/Class;Ljava/lang/String;)Landroidx/lifecycle/b0;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    return-object p0

    .line 108
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 109
    .line 110
    const-string p1, "SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel."

    .line 111
    .line 112
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw p0

    .line 116
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 117
    .line 118
    const-string p1, "VIEW_MODEL_KEY must always be provided by ViewModelProvider"

    .line 119
    .line 120
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    throw p0
.end method

.method public final c(Lvi/d;Ls3/d;)Landroidx/lifecycle/b0;
    .locals 1

    .line 1
    const-string v0, "modelClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lni/a;->h(Lvi/d;)Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/W;->b(Ljava/lang/Class;Ls3/d;)Landroidx/lifecycle/b0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public final d(Landroidx/lifecycle/b0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/W;->d:Landroidx/lifecycle/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/lifecycle/W;->e:Lk5/c;

    .line 6
    .line 7
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1, p0, v0}, Landroidx/lifecycle/r;->a(Landroidx/lifecycle/b0;Lk5/c;Landroidx/lifecycle/u;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final e(Ljava/lang/Class;Ljava/lang/String;)Landroidx/lifecycle/b0;
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/W;->d:Landroidx/lifecycle/u;

    .line 2
    .line 3
    if-eqz v0, :cond_9

    .line 4
    .line 5
    const-class v1, Landroidx/lifecycle/AndroidViewModel;

    .line 6
    .line 7
    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget-object v2, p0, Landroidx/lifecycle/W;->a:Landroid/app/Application;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    sget-object v3, Landroidx/lifecycle/X;->a:Ljava/util/List;

    .line 18
    .line 19
    invoke-static {v3, p1}, Landroidx/lifecycle/X;->a(Ljava/util/List;Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sget-object v3, Landroidx/lifecycle/X;->b:Ljava/util/List;

    .line 25
    .line 26
    invoke-static {v3, p1}, Landroidx/lifecycle/X;->a(Ljava/util/List;Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    :goto_0
    if-nez v3, :cond_3

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    iget-object p0, p0, Landroidx/lifecycle/W;->b:Landroidx/lifecycle/e0$a;

    .line 35
    .line 36
    invoke-interface {p0, p1}, Landroidx/lifecycle/e0$c;->a(Ljava/lang/Class;)Landroidx/lifecycle/b0;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_1
    sget-object p0, Landroidx/lifecycle/e0$d;->a:Landroidx/lifecycle/e0$d;

    .line 42
    .line 43
    if-nez p0, :cond_2

    .line 44
    .line 45
    new-instance p0, Landroidx/lifecycle/e0$d;

    .line 46
    .line 47
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 48
    .line 49
    .line 50
    sput-object p0, Landroidx/lifecycle/e0$d;->a:Landroidx/lifecycle/e0$d;

    .line 51
    .line 52
    :cond_2
    sget-object p0, Landroidx/lifecycle/e0$d;->a:Landroidx/lifecycle/e0$d;

    .line 53
    .line 54
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, LMf/e;->e(Ljava/lang/Class;)Landroidx/lifecycle/b0;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_3
    iget-object v4, p0, Landroidx/lifecycle/W;->e:Lk5/c;

    .line 63
    .line 64
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4, p2}, Lk5/c;->a(Ljava/lang/String;)Landroid/os/Bundle;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    if-nez v5, :cond_4

    .line 72
    .line 73
    iget-object v5, p0, Landroidx/lifecycle/W;->c:Landroid/os/Bundle;

    .line 74
    .line 75
    :cond_4
    if-nez v5, :cond_5

    .line 76
    .line 77
    new-instance p0, Landroidx/lifecycle/SavedStateHandle;

    .line 78
    .line 79
    invoke-direct {p0}, Landroidx/lifecycle/SavedStateHandle;-><init>()V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_5
    const-class p0, Landroidx/lifecycle/SavedStateHandle;

    .line 84
    .line 85
    invoke-virtual {p0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v5, p0}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 93
    .line 94
    .line 95
    invoke-static {v5}, Lk5/b;->e(Landroid/os/Bundle;)Lci/c;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    new-instance v5, Landroidx/lifecycle/SavedStateHandle;

    .line 100
    .line 101
    invoke-direct {v5, p0}, Landroidx/lifecycle/SavedStateHandle;-><init>(Lci/c;)V

    .line 102
    .line 103
    .line 104
    move-object p0, v5

    .line 105
    :goto_1
    new-instance v5, Landroidx/lifecycle/T;

    .line 106
    .line 107
    invoke-direct {v5, p0, p2}, Landroidx/lifecycle/T;-><init>(Landroidx/lifecycle/SavedStateHandle;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v5, v0, v4}, Landroidx/lifecycle/T;->a(Landroidx/lifecycle/u;Lk5/c;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    sget-object v6, Landroidx/lifecycle/u$b;->INITIALIZED:Landroidx/lifecycle/u$b;

    .line 118
    .line 119
    if-eq p2, v6, :cond_7

    .line 120
    .line 121
    sget-object v6, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 122
    .line 123
    invoke-virtual {p2, v6}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    if-eqz p2, :cond_6

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_6
    new-instance p2, Landroidx/lifecycle/s;

    .line 131
    .line 132
    invoke-direct {p2, v0, v4}, Landroidx/lifecycle/s;-><init>(Landroidx/lifecycle/u;Lk5/c;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, p2}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 136
    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_7
    :goto_2
    invoke-virtual {v4}, Lk5/c;->d()V

    .line 140
    .line 141
    .line 142
    :goto_3
    if-eqz v1, :cond_8

    .line 143
    .line 144
    if-eqz v2, :cond_8

    .line 145
    .line 146
    filled-new-array {v2, p0}, [Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    invoke-static {p1, v3, p0}, Landroidx/lifecycle/X;->b(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Landroidx/lifecycle/b0;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    goto :goto_4

    .line 155
    :cond_8
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    invoke-static {p1, v3, p0}, Landroidx/lifecycle/X;->b(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Landroidx/lifecycle/b0;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    :goto_4
    const-string p1, "androidx.lifecycle.savedstate.vm.tag"

    .line 164
    .line 165
    invoke-virtual {p0, p1, v5}, Landroidx/lifecycle/b0;->addCloseable(Ljava/lang/String;Ljava/lang/AutoCloseable;)V

    .line 166
    .line 167
    .line 168
    return-object p0

    .line 169
    :cond_9
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 170
    .line 171
    const-string p1, "SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras)."

    .line 172
    .line 173
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    throw p0
.end method
