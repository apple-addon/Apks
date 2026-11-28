.class public final Leg/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    new-instance v2, Leg/a;

    .line 4
    .line 5
    const-class v3, Lbg/c;

    .line 6
    .line 7
    invoke-direct {v2, v3}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    new-array v4, v1, [Lbg/f$b;

    .line 11
    .line 12
    aput-object v2, v4, v0

    .line 13
    .line 14
    new-instance v2, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    aget-object v5, v4, v0

    .line 20
    .line 21
    iget-object v6, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 22
    .line 23
    invoke-virtual {v2, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    iget-object v7, v5, Lbg/f$b;->a:Ljava/lang/Class;

    .line 28
    .line 29
    if-nez v6, :cond_0

    .line 30
    .line 31
    invoke-virtual {v2, v7, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    aget-object v4, v4, v0

    .line 35
    .line 36
    iget-object v4, v4, Lbg/f$b;->a:Ljava/lang/Class;

    .line 37
    .line 38
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 39
    .line 40
    .line 41
    sget v2, Lig/J;->CONFIG_NAME_FIELD_NUMBER:I

    .line 42
    .line 43
    :try_start_0
    new-instance v2, Leg/b;

    .line 44
    .line 45
    new-instance v4, Leg/a;

    .line 46
    .line 47
    invoke-direct {v4, v3}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 48
    .line 49
    .line 50
    new-array v3, v1, [Lbg/f$b;

    .line 51
    .line 52
    aput-object v4, v3, v0

    .line 53
    .line 54
    const-class v0, Lig/p;

    .line 55
    .line 56
    invoke-direct {v2, v0, v3}, Lbg/f;-><init>(Ljava/lang/Class;[Lbg/f$b;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v2, v1}, Lbg/p;->f(Lbg/f;Z)V

    .line 60
    .line 61
    .line 62
    new-instance v0, Leg/d;

    .line 63
    .line 64
    invoke-direct {v0}, Leg/d;-><init>()V

    .line 65
    .line 66
    .line 67
    invoke-static {v0}, Lbg/p;->g(Lbg/m;)V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :catch_0
    move-exception v0

    .line 72
    new-instance v1, Ljava/lang/ExceptionInInitializerError;

    .line 73
    .line 74
    invoke-direct {v1, v0}, Ljava/lang/ExceptionInInitializerError;-><init>(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    throw v1

    .line 78
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 79
    .line 80
    new-instance v1, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    const-string v2, "KeyTypeManager constructed with duplicate factories for primitive "

    .line 83
    .line 84
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-static {v7, v1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw v0
.end method
