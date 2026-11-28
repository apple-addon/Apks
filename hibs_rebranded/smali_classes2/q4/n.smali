.class public Lq4/n;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static varargs a([Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {}, Lq4/h;->a()Lq4/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "apikeyauth"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lq4/e;->p(Ljava/lang/String;)Ls4/b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ls4/a;

    .line 12
    .line 13
    const-string v0, "07b66ed54bc444228affc78fcc66f630"

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Ls4/a;->f(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance p0, Lr4/a;

    .line 19
    .line 20
    invoke-direct {p0}, Lr4/a;-><init>()V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/16 v1, 0x38

    .line 29
    .line 30
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const-string v2, ""

    .line 35
    .line 36
    :try_start_0
    invoke-virtual {p0, v0, v1, v2}, Lr4/a;->b(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lt4/b2;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 41
    .line 42
    invoke-virtual {v0, p0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V
    :try_end_0
    .catch Lq4/f; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catch_0
    move-exception p0

    .line 47
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 48
    .line 49
    const-string v1, "Exception when calling ActivityLogServiceApi#getSystemActivitylogEntries"

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 55
    .line 56
    .line 57
    :goto_0
    new-instance p0, Lr4/b;

    .line 58
    .line 59
    invoke-direct {p0}, Lr4/b;-><init>()V

    .line 60
    .line 61
    .line 62
    :try_start_1
    const-string v0, "Lady Gaga"

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    invoke-virtual {p0, v0, v1}, Lr4/b;->i(Ljava/lang/String;Ljava/lang/String;)Lt4/f;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 70
    .line 71
    invoke-virtual {v0, p0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V
    :try_end_1
    .catch Lq4/f; {:try_start_1 .. :try_end_1} :catch_1

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :catch_1
    move-exception p0

    .line 76
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 77
    .line 78
    .line 79
    :goto_1
    return-void
.end method
