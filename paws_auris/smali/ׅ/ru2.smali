.class public abstract Lׅ/ru2;
.super Lׅ/b02;
.source "_"

# interfaces
.implements Lׅ/pm0;


# static fields
.field public static final H:Lׅ/ln2;

.field public static final K:Ljava/lang/Object;

.field public static final P:Lׅ/c22;

.field public static final Р:Z


# instance fields
.field public volatile X:Ljava/lang/Object;

.field public volatile x:Lׅ/lu2;

.field public volatile y:Lׅ/qu2;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/ru2;->K:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v0, Lׅ/ln2;

    .line 9
    .line 10
    invoke-direct {v0}, Lׅ/ln2;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/ru2;->H:Lׅ/ln2;

    .line 14
    .line 15
    :try_start_0
    const-string v0, "guava.concurrent.generate_cancellation_cause"

    .line 16
    .line 17
    const-string v1, "false"

    .line 18
    .line 19
    invoke-static {v0, v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v0
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    goto :goto_0

    .line 28
    :catch_0
    const/4 v0, 0x0

    .line 29
    :goto_0
    sput-boolean v0, Lׅ/ru2;->Р:Z

    .line 30
    .line 31
    const-string v0, "java.runtime.name"

    .line 32
    .line 33
    const-string v1, ""

    .line 34
    .line 35
    invoke-static {v0, v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/4 v1, 0x0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    const-string v2, "Android"

    .line 43
    .line 44
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_0
    :try_start_1
    new-instance v0, Lׅ/nu2;

    .line 52
    .line 53
    const/4 v2, 0x7

    .line 54
    invoke-direct {v0, v2}, Lׅ/c22;-><init>(I)V
    :try_end_1
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_1 .. :try_end_1} :catch_1

    .line 55
    .line 56
    .line 57
    :goto_1
    move-object v6, v1

    .line 58
    move-object v12, v6

    .line 59
    goto :goto_8

    .line 60
    :catch_1
    new-instance v0, Lׅ/ou2;

    .line 61
    .line 62
    const/4 v2, 0x7

    .line 63
    invoke-direct {v0, v2}, Lׅ/c22;-><init>(I)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    :goto_2
    :try_start_2
    new-instance v0, Lׅ/pu2;

    .line 68
    .line 69
    const/4 v2, 0x7

    .line 70
    invoke-direct {v0, v2}, Lׅ/c22;-><init>(I)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/Error; {:try_start_2 .. :try_end_2} :catch_2

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :catch_2
    move-exception v0

    .line 75
    :goto_3
    move-object v2, v0

    .line 76
    goto :goto_4

    .line 77
    :catch_3
    move-exception v0

    .line 78
    goto :goto_3

    .line 79
    :goto_4
    :try_start_3
    new-instance v0, Lׅ/nu2;

    .line 80
    .line 81
    const/4 v3, 0x7

    .line 82
    invoke-direct {v0, v3}, Lׅ/c22;-><init>(I)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_5
    .catch Ljava/lang/Error; {:try_start_3 .. :try_end_3} :catch_4

    .line 83
    .line 84
    .line 85
    :goto_5
    move-object v6, v1

    .line 86
    move-object v12, v2

    .line 87
    goto :goto_8

    .line 88
    :catch_4
    move-exception v0

    .line 89
    :goto_6
    move-object v1, v0

    .line 90
    goto :goto_7

    .line 91
    :catch_5
    move-exception v0

    .line 92
    goto :goto_6

    .line 93
    :goto_7
    new-instance v0, Lׅ/ou2;

    .line 94
    .line 95
    const/4 v3, 0x7

    .line 96
    invoke-direct {v0, v3}, Lׅ/c22;-><init>(I)V

    .line 97
    .line 98
    .line 99
    goto :goto_5

    .line 100
    :goto_8
    sput-object v0, Lׅ/ru2;->P:Lׅ/c22;

    .line 101
    .line 102
    if-eqz v6, :cond_2

    .line 103
    .line 104
    sget-object v0, Lׅ/ru2;->H:Lׅ/ln2;

    .line 105
    .line 106
    invoke-virtual {v0}, Lׅ/ln2;->В()Ljava/util/logging/Logger;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    sget-object v2, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 111
    .line 112
    const-string v10, "<clinit>"

    .line 113
    .line 114
    const-string v11, "UnsafeAtomicHelper is broken!"

    .line 115
    .line 116
    const-string v9, "com.google.common.util.concurrent.AbstractFutureState"

    .line 117
    .line 118
    move-object v8, v2

    .line 119
    invoke-virtual/range {v7 .. v12}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0}, Lׅ/ln2;->В()Ljava/util/logging/Logger;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    const-string v4, "<clinit>"

    .line 127
    .line 128
    const-string v5, "AtomicReferenceFieldUpdaterAtomicHelper is broken!"

    .line 129
    .line 130
    const-string v3, "com.google.common.util.concurrent.AbstractFutureState"

    .line 131
    .line 132
    invoke-virtual/range {v1 .. v6}, Ljava/util/logging/Logger;->logp(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 133
    .line 134
    .line 135
    :cond_2
    return-void
.end method


# virtual methods
.method public final f(Lׅ/qu2;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p1, Lׅ/qu2;->В:Ljava/lang/Thread;

    .line 3
    .line 4
    :goto_0
    iget-object p1, p0, Lׅ/ru2;->y:Lׅ/qu2;

    .line 5
    .line 6
    sget-object v1, Lׅ/qu2;->А:Lׅ/qu2;

    .line 7
    .line 8
    if-eq p1, v1, :cond_3

    .line 9
    .line 10
    move-object v1, v0

    .line 11
    :goto_1
    if-eqz p1, :cond_3

    .line 12
    .line 13
    iget-object v2, p1, Lׅ/qu2;->B:Lׅ/qu2;

    .line 14
    .line 15
    iget-object v3, p1, Lׅ/qu2;->В:Ljava/lang/Thread;

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    move-object v1, p1

    .line 20
    goto :goto_2

    .line 21
    :cond_0
    if-eqz v1, :cond_1

    .line 22
    .line 23
    iput-object v2, v1, Lׅ/qu2;->B:Lׅ/qu2;

    .line 24
    .line 25
    iget-object p1, v1, Lׅ/qu2;->В:Ljava/lang/Thread;

    .line 26
    .line 27
    if-nez p1, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    sget-object v3, Lׅ/ru2;->P:Lׅ/c22;

    .line 31
    .line 32
    invoke-virtual {v3, p0, p1, v2}, Lׅ/c22;->H(Lׅ/ru2;Lׅ/qu2;Lׅ/qu2;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_2

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    :goto_2
    move-object p1, v2

    .line 40
    goto :goto_1

    .line 41
    :cond_3
    return-void
.end method
