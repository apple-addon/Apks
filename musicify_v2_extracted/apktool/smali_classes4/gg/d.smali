.class public final Lgg/d;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Lgg/c$a;

    .line 3
    .line 4
    const-class v2, Lbg/k;

    .line 5
    .line 6
    invoke-direct {v1, v2}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 7
    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    new-array v2, v2, [Lbg/f$b;

    .line 11
    .line 12
    aput-object v1, v2, v0

    .line 13
    .line 14
    new-instance v1, Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 17
    .line 18
    .line 19
    aget-object v3, v2, v0

    .line 20
    .line 21
    iget-object v4, v3, Lbg/f$b;->a:Ljava/lang/Class;

    .line 22
    .line 23
    invoke-virtual {v1, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    iget-object v5, v3, Lbg/f$b;->a:Ljava/lang/Class;

    .line 28
    .line 29
    if-nez v4, :cond_0

    .line 30
    .line 31
    invoke-virtual {v1, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    aget-object v0, v2, v0

    .line 35
    .line 36
    iget-object v0, v0, Lbg/f$b;->a:Ljava/lang/Class;

    .line 37
    .line 38
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 39
    .line 40
    .line 41
    sget v0, Lig/J;->CONFIG_NAME_FIELD_NUMBER:I

    .line 42
    .line 43
    :try_start_0
    invoke-static {}, Lgg/d;->a()V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :catch_0
    move-exception v0

    .line 48
    new-instance v1, Ljava/lang/ExceptionInInitializerError;

    .line 49
    .line 50
    invoke-direct {v1, v0}, Ljava/lang/ExceptionInInitializerError;-><init>(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    throw v1

    .line 54
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 55
    .line 56
    new-instance v1, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    const-string v2, "KeyTypeManager constructed with duplicate factories for primitive "

    .line 59
    .line 60
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-static {v5, v1}, LH/a;->d(Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw v0
.end method

.method public static a()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const-class v1, Lbg/k;

    .line 3
    .line 4
    const/4 v2, 0x1

    .line 5
    new-instance v3, Lgg/c;

    .line 6
    .line 7
    new-instance v4, Lgg/c$a;

    .line 8
    .line 9
    invoke-direct {v4, v1}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    new-array v5, v2, [Lbg/f$b;

    .line 13
    .line 14
    aput-object v4, v5, v0

    .line 15
    .line 16
    const-class v4, Lig/v;

    .line 17
    .line 18
    invoke-direct {v3, v4, v5}, Lbg/f;-><init>(Ljava/lang/Class;[Lbg/f$b;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v3, v2}, Lbg/p;->f(Lbg/f;Z)V

    .line 22
    .line 23
    .line 24
    new-instance v3, Lgg/b;

    .line 25
    .line 26
    new-instance v4, Lgg/a;

    .line 27
    .line 28
    invoke-direct {v4, v1}, Lbg/f$b;-><init>(Ljava/lang/Class;)V

    .line 29
    .line 30
    .line 31
    new-array v1, v2, [Lbg/f$b;

    .line 32
    .line 33
    aput-object v4, v1, v0

    .line 34
    .line 35
    const-class v0, Lig/a;

    .line 36
    .line 37
    invoke-direct {v3, v0, v1}, Lbg/f;-><init>(Ljava/lang/Class;[Lbg/f$b;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v3, v2}, Lbg/p;->f(Lbg/f;Z)V

    .line 41
    .line 42
    .line 43
    new-instance v0, Lgg/e;

    .line 44
    .line 45
    invoke-direct {v0}, Lgg/e;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-static {v0}, Lbg/p;->g(Lbg/m;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
