.class public final synthetic LDg/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:LDg/g;


# direct methods
.method public synthetic constructor <init>(LDg/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LDg/f;->a:LDg/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 9

    .line 1
    const-string v0, "FirebaseCrashlytics"

    .line 2
    .line 3
    iget-object p0, p0, LDg/f;->a:LDg/g;

    .line 4
    .line 5
    iget-object p0, p0, LDg/g;->b:LDg/h;

    .line 6
    .line 7
    iget-object v1, p0, LDg/h;->b:LDg/k;

    .line 8
    .line 9
    iget-object p0, p0, LDg/h;->f:LDg/c;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    sget-object v4, Lwg/i;->d:Lwg/i$a;

    .line 15
    .line 16
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    new-instance v2, Lwg/e;

    .line 20
    .line 21
    const-class v5, Lwg/i$a;

    .line 22
    .line 23
    const-string v6, "isBlockingThread"

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    const-string v7, "isBlockingThread()Z"

    .line 27
    .line 28
    const/4 v8, 0x0

    .line 29
    invoke-direct/range {v2 .. v8}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 30
    .line 31
    .line 32
    sget-object v3, Lwg/f;->a:Lwg/f;

    .line 33
    .line 34
    invoke-static {v2, v3}, Lwg/i$a;->a(Loi/a;Loi/a;)V

    .line 35
    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    :try_start_0
    invoke-static {v1}, LDg/c;->b(LDg/k;)Ljava/util/HashMap;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    new-instance v4, LAg/a;

    .line 43
    .line 44
    iget-object p0, p0, LDg/c;->a:Ljava/io/Serializable;

    .line 45
    .line 46
    check-cast p0, Ljava/lang/String;

    .line 47
    .line 48
    invoke-direct {v4, p0, v3}, LAg/a;-><init>(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 49
    .line 50
    .line 51
    const-string p0, "User-Agent"

    .line 52
    .line 53
    const-string v5, "Crashlytics Android SDK/19.4.1"

    .line 54
    .line 55
    invoke-virtual {v4, p0, v5}, LAg/a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string p0, "X-CRASHLYTICS-DEVELOPER-TOKEN"

    .line 59
    .line 60
    const-string v5, "470fa2b4ae81cd56ecbcda9735803434cec591fa"

    .line 61
    .line 62
    invoke-virtual {v4, p0, v5}, LAg/a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v4, v1}, LDg/c;->a(LAg/a;LDg/k;)V

    .line 66
    .line 67
    .line 68
    const/4 p0, 0x3

    .line 69
    invoke-static {v0, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    const/4 p0, 0x2

    .line 76
    invoke-static {v0, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 77
    .line 78
    .line 79
    invoke-virtual {v4}, LAg/a;->b()LAg/b;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-static {v0, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 84
    .line 85
    .line 86
    iget p0, v1, LAg/b;->a:I

    .line 87
    .line 88
    const/16 v0, 0xc8

    .line 89
    .line 90
    if-eq p0, v0, :cond_0

    .line 91
    .line 92
    const/16 v0, 0xc9

    .line 93
    .line 94
    if-eq p0, v0, :cond_0

    .line 95
    .line 96
    const/16 v0, 0xca

    .line 97
    .line 98
    if-eq p0, v0, :cond_0

    .line 99
    .line 100
    const/16 v0, 0xcb

    .line 101
    .line 102
    if-ne p0, v0, :cond_1

    .line 103
    .line 104
    :cond_0
    iget-object p0, v1, LAg/b;->b:Ljava/io/Serializable;

    .line 105
    .line 106
    check-cast p0, Ljava/lang/String;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 107
    .line 108
    :try_start_1
    new-instance v0, Lorg/json/JSONObject;

    .line 109
    .line 110
    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 111
    .line 112
    .line 113
    move-object v2, v0

    .line 114
    :catch_0
    :cond_1
    return-object v2
.end method
