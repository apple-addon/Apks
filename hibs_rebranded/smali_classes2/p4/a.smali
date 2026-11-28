.class public Lp4/a;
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
    const-string v0, "http://192.168.1.65:8096"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lq4/e;->T(Ljava/lang/String;)Lq4/e;

    .line 8
    .line 9
    .line 10
    const-string v0, "apikeyauth"

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lq4/e;->p(Ljava/lang/String;)Ls4/b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Ls4/a;

    .line 17
    .line 18
    const-string v0, "07b66ed54bc444228affc78fcc66f630"

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Ls4/a;->f(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance p0, Lr4/a;

    .line 24
    .line 25
    invoke-direct {p0}, Lr4/a;-><init>()V

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x2

    .line 34
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v2, ""

    .line 39
    .line 40
    :try_start_0
    invoke-virtual {p0, v0, v1, v2}, Lr4/a;->b(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lt4/b2;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 45
    .line 46
    invoke-virtual {v0, p0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V
    :try_end_0
    .catch Lq4/f; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catch_0
    move-exception p0

    .line 51
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 52
    .line 53
    const-string v1, "Exception when calling ActivityLogServiceApi#getSystemActivitylogEntries"

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 59
    .line 60
    .line 61
    :goto_0
    return-void
.end method
