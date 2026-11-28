.class public final Lcom/android/hidden/pass/HiddenApiBypass;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lf/X;
    value = 0x1c
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field private static final TAG:Ljava/lang/String; = "HiddenApiBypass"

.field private static final artOffset:J

.field private static final bias:J

.field private static final infoOffset:J

.field private static final memberOffset:J

.field private static final methodsOffset:J

.field private static final signaturePrefixes:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final size:J

.field private static final unsafe:Lsun/misc/Unsafe;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    const-class v0, Lcom/android/hidden/pass/Helper$NeverCall;

    .line 2
    .line 3
    new-instance v1, Ljava/util/HashSet;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 6
    .line 7
    .line 8
    sput-object v1, Lcom/android/hidden/pass/HiddenApiBypass;->signaturePrefixes:Ljava/util/Set;

    .line 9
    .line 10
    :try_start_0
    const-class v1, Lsun/misc/Unsafe;

    .line 11
    .line 12
    const-string v2, "getUnsafe"

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    new-array v4, v3, [Ljava/lang/Class;

    .line 16
    .line 17
    invoke-virtual {v1, v2, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    new-array v2, v3, [Ljava/lang/Object;

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    invoke-virtual {v1, v4, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lsun/misc/Unsafe;

    .line 29
    .line 30
    sput-object v1, Lcom/android/hidden/pass/HiddenApiBypass;->unsafe:Lsun/misc/Unsafe;

    .line 31
    .line 32
    const-class v2, Lcom/android/hidden/pass/Helper$MethodHandle;

    .line 33
    .line 34
    const-string v4, "artFieldOrMethod"

    .line 35
    .line 36
    invoke-virtual {v2, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v1, v2}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 41
    .line 42
    .line 43
    move-result-wide v4

    .line 44
    sput-wide v4, Lcom/android/hidden/pass/HiddenApiBypass;->artOffset:J

    .line 45
    .line 46
    const-class v2, Lcom/android/hidden/pass/Helper$MethodHandleImpl;

    .line 47
    .line 48
    const-string v6, "info"

    .line 49
    .line 50
    invoke-virtual {v2, v6}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v1, v2}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 55
    .line 56
    .line 57
    move-result-wide v6

    .line 58
    sput-wide v6, Lcom/android/hidden/pass/HiddenApiBypass;->infoOffset:J

    .line 59
    .line 60
    const-class v2, Lcom/android/hidden/pass/Helper$Class;

    .line 61
    .line 62
    const-string v6, "methods"

    .line 63
    .line 64
    invoke-virtual {v2, v6}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v1, v2}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 69
    .line 70
    .line 71
    move-result-wide v6

    .line 72
    sput-wide v6, Lcom/android/hidden/pass/HiddenApiBypass;->methodsOffset:J

    .line 73
    .line 74
    const-class v2, Lcom/android/hidden/pass/Helper$HandleInfo;

    .line 75
    .line 76
    const-string v8, "member"

    .line 77
    .line 78
    invoke-virtual {v2, v8}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v1, v2}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 83
    .line 84
    .line 85
    move-result-wide v8

    .line 86
    sput-wide v8, Lcom/android/hidden/pass/HiddenApiBypass;->memberOffset:J

    .line 87
    .line 88
    invoke-static {}, Lcom/android/hidden/pass/a;->a()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    const-string v8, "a"

    .line 93
    .line 94
    new-array v9, v3, [Ljava/lang/Class;

    .line 95
    .line 96
    invoke-virtual {v0, v8, v9}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    invoke-static {v2, v8}, Lcom/android/hidden/pass/d;->a(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Method;)Ljava/lang/invoke/MethodHandle;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-static {}, Lcom/android/hidden/pass/a;->a()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    const-string v9, "b"

    .line 109
    .line 110
    new-array v3, v3, [Ljava/lang/Class;

    .line 111
    .line 112
    invoke-virtual {v0, v9, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    invoke-static {v8, v3}, Lcom/android/hidden/pass/d;->a(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Method;)Ljava/lang/invoke/MethodHandle;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-virtual {v1, v2, v4, v5}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 121
    .line 122
    .line 123
    move-result-wide v8

    .line 124
    invoke-virtual {v1, v3, v4, v5}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 125
    .line 126
    .line 127
    move-result-wide v2

    .line 128
    invoke-virtual {v1, v0, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 129
    .line 130
    .line 131
    move-result-wide v0

    .line 132
    sub-long/2addr v2, v8

    .line 133
    sput-wide v2, Lcom/android/hidden/pass/HiddenApiBypass;->size:J

    .line 134
    .line 135
    sub-long/2addr v8, v0

    .line 136
    sub-long/2addr v8, v2

    .line 137
    sput-wide v8, Lcom/android/hidden/pass/HiddenApiBypass;->bias:J
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 138
    .line 139
    return-void

    .line 140
    :catch_0
    move-exception v0

    .line 141
    new-instance v1, Ljava/lang/ExceptionInInitializerError;

    .line 142
    .line 143
    invoke-direct {v1, v0}, Ljava/lang/ExceptionInInitializerError;-><init>(Ljava/lang/Throwable;)V

    .line 144
    .line 145
    .line 146
    throw v1
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Ljava/lang/reflect/Executable;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/android/hidden/pass/HiddenApiBypass;->lambda$setHiddenApiExemptions$1(Ljava/lang/reflect/Executable;)Z

    move-result p0

    return p0
.end method

.method public static varargs addHiddenApiExemptions([Ljava/lang/String;)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signaturePrefixes"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/android/hidden/pass/HiddenApiBypass;->signaturePrefixes:Ljava/util/Set;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {v0, p0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    new-array p0, p0, [Ljava/lang/String;

    .line 15
    .line 16
    invoke-interface {v0, p0}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Lcom/android/hidden/pass/HiddenApiBypass;->setHiddenApiExemptions([Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0
.end method

.method public static synthetic b(Ljava/lang/reflect/Executable;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/android/hidden/pass/HiddenApiBypass;->lambda$setHiddenApiExemptions$0(Ljava/lang/reflect/Executable;)Z

    move-result p0

    return p0
.end method

.method public static clearHiddenApiExemptions()Z
    .locals 1

    .line 1
    sget-object v0, Lcom/android/hidden/pass/HiddenApiBypass;->signaturePrefixes:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 4
    .line 5
    .line 6
    const-string v0, ""

    .line 7
    .line 8
    filled-new-array {v0}, [Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Lcom/android/hidden/pass/HiddenApiBypass;->setHiddenApiExemptions([Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method public static getDeclaredMethods(Ljava/lang/Class;)Ljava/util/List;
    .locals 13
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "clazz"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/util/List<",
            "Ljava/lang/reflect/Executable;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Class;->isArray()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :try_start_0
    invoke-static {}, Lcom/android/hidden/pass/a;->a()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const-class v2, Lcom/android/hidden/pass/Helper$NeverCall;

    .line 24
    .line 25
    const-string v3, "a"

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    new-array v5, v4, [Ljava/lang/Class;

    .line 29
    .line 30
    invoke-virtual {v2, v3, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {v1, v2}, Lcom/android/hidden/pass/d;->a(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Method;)Ljava/lang/invoke/MethodHandle;

    .line 35
    .line 36
    .line 37
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    sget-object v2, Lcom/android/hidden/pass/HiddenApiBypass;->unsafe:Lsun/misc/Unsafe;

    .line 39
    .line 40
    sget-wide v5, Lcom/android/hidden/pass/HiddenApiBypass;->methodsOffset:J

    .line 41
    .line 42
    invoke-virtual {v2, p0, v5, v6}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 43
    .line 44
    .line 45
    move-result-wide v11

    .line 46
    invoke-virtual {v2, v11, v12}, Lsun/misc/Unsafe;->getInt(J)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    :goto_0
    if-ge v4, p0, :cond_1

    .line 51
    .line 52
    int-to-long v2, v4

    .line 53
    sget-wide v5, Lcom/android/hidden/pass/HiddenApiBypass;->size:J

    .line 54
    .line 55
    mul-long v2, v2, v5

    .line 56
    .line 57
    add-long/2addr v2, v11

    .line 58
    sget-wide v5, Lcom/android/hidden/pass/HiddenApiBypass;->bias:J

    .line 59
    .line 60
    add-long v9, v2, v5

    .line 61
    .line 62
    sget-object v2, Lcom/android/hidden/pass/HiddenApiBypass;->unsafe:Lsun/misc/Unsafe;

    .line 63
    .line 64
    sget-wide v7, Lcom/android/hidden/pass/HiddenApiBypass;->artOffset:J

    .line 65
    .line 66
    move-object v5, v2

    .line 67
    move-object v6, v1

    .line 68
    invoke-virtual/range {v5 .. v10}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 69
    .line 70
    .line 71
    sget-wide v5, Lcom/android/hidden/pass/HiddenApiBypass;->infoOffset:J

    .line 72
    .line 73
    const/4 v3, 0x0

    .line 74
    invoke-virtual {v2, v1, v5, v6, v3}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :try_start_1
    invoke-static {}, Lcom/android/hidden/pass/a;->a()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-static {v2, v1}, Lcom/android/hidden/pass/e;->a(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MethodHandle;)Ljava/lang/invoke/MethodHandleInfo;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 82
    .line 83
    .line 84
    :catchall_0
    sget-object v2, Lcom/android/hidden/pass/HiddenApiBypass;->unsafe:Lsun/misc/Unsafe;

    .line 85
    .line 86
    sget-wide v5, Lcom/android/hidden/pass/HiddenApiBypass;->infoOffset:J

    .line 87
    .line 88
    invoke-virtual {v2, v1, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-static {v3}, Lcom/android/hidden/pass/f;->a(Ljava/lang/Object;)Ljava/lang/invoke/MethodHandleInfo;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    sget-wide v5, Lcom/android/hidden/pass/HiddenApiBypass;->memberOffset:J

    .line 97
    .line 98
    invoke-virtual {v2, v3, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-static {v2}, Lcom/android/hidden/pass/g;->a(Ljava/lang/Object;)Ljava/lang/reflect/Executable;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    add-int/lit8 v4, v4, 0x1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :catch_0
    :cond_1
    :goto_1
    return-object v0
.end method

.method private static synthetic lambda$setHiddenApiExemptions$0(Ljava/lang/reflect/Executable;)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            "it"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/android/hidden/pass/h;->a(Ljava/lang/reflect/Executable;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "getRuntime"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static synthetic lambda$setHiddenApiExemptions$1(Ljava/lang/reflect/Executable;)Z
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            "it"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/android/hidden/pass/h;->a(Ljava/lang/reflect/Executable;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "setHiddenApiExemptions"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static varargs setHiddenApiExemptions([Ljava/lang/String;)Z
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signaturePrefixes"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const-class v1, Ldalvik/system/VMRuntime;

    .line 3
    .line 4
    invoke-static {v1}, Lcom/android/hidden/pass/HiddenApiBypass;->getDeclaredMethods(Ljava/lang/Class;)Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-static {v1}, Lcom/android/hidden/pass/i;->a(Ljava/util/List;)Ljava/util/stream/Stream;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    new-instance v3, Lcom/android/hidden/pass/m;

    .line 13
    .line 14
    invoke-direct {v3}, Lcom/android/hidden/pass/m;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {v2, v3}, Lcom/android/hidden/pass/l;->a(Ljava/util/stream/Stream;Ljava/util/function/Predicate;)Ljava/util/stream/Stream;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v2}, Lcom/android/hidden/pass/b;->a(Ljava/util/stream/Stream;)Ljava/util/Optional;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {v1}, Lcom/android/hidden/pass/i;->a(Ljava/util/List;)Ljava/util/stream/Stream;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v3, Lcom/android/hidden/pass/n;

    .line 30
    .line 31
    invoke-direct {v3}, Lcom/android/hidden/pass/n;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-static {v1, v3}, Lcom/android/hidden/pass/l;->a(Ljava/util/stream/Stream;Ljava/util/function/Predicate;)Ljava/util/stream/Stream;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v1}, Lcom/android/hidden/pass/b;->a(Ljava/util/stream/Stream;)Ljava/util/Optional;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v2}, Lcom/android/hidden/pass/c;->a(Ljava/util/Optional;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    const/4 v4, 0x0

    .line 47
    if-eqz v3, :cond_0

    .line 48
    .line 49
    invoke-static {v1}, Lcom/android/hidden/pass/c;->a(Ljava/util/Optional;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_0

    .line 54
    .line 55
    invoke-static {v2}, Lcom/android/hidden/pass/j;->a(Ljava/util/Optional;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-static {v3}, Lcom/android/hidden/pass/g;->a(Ljava/lang/Object;)Ljava/lang/reflect/Executable;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-static {v3, v0}, Lcom/android/hidden/pass/k;->a(Ljava/lang/reflect/Executable;Z)V

    .line 64
    .line 65
    .line 66
    :try_start_0
    invoke-static {v2}, Lcom/android/hidden/pass/j;->a(Ljava/util/Optional;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    check-cast v2, Ljava/lang/reflect/Method;

    .line 71
    .line 72
    new-array v3, v4, [Ljava/lang/Object;

    .line 73
    .line 74
    const/4 v5, 0x0

    .line 75
    invoke-virtual {v2, v5, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-static {v1}, Lcom/android/hidden/pass/j;->a(Ljava/util/Optional;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-static {v3}, Lcom/android/hidden/pass/g;->a(Ljava/lang/Object;)Ljava/lang/reflect/Executable;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-static {v3, v0}, Lcom/android/hidden/pass/k;->a(Ljava/lang/reflect/Executable;Z)V

    .line 88
    .line 89
    .line 90
    invoke-static {v1}, Lcom/android/hidden/pass/j;->a(Ljava/util/Optional;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, Ljava/lang/reflect/Method;

    .line 95
    .line 96
    new-array v3, v0, [Ljava/lang/Object;

    .line 97
    .line 98
    aput-object p0, v3, v4

    .line 99
    .line 100
    invoke-virtual {v1, v2, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    .line 102
    .line 103
    return v0

    .line 104
    :catch_0
    :cond_0
    return v4
.end method
