.class public LLb/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLb/p0;


# static fields
.field public static final p:Lorg/slf4j/Logger;

.field public static q:Ljava/util/concurrent/atomic/AtomicLong;


# instance fields
.field public final a:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:LLb/f0;

.field public volatile e:I

.field public volatile f:Ljava/lang/String;

.field public volatile g:Z

.field public volatile h:Z

.field public volatile i:J

.field public final j:Ljava/util/concurrent/atomic/AtomicLong;

.field public final k:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final l:Z

.field public final m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "[",
            "Ljava/lang/StackTraceElement;",
            ">;"
        }
    .end annotation
.end field

.field public final n:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "[",
            "Ljava/lang/StackTraceElement;",
            ">;"
        }
    .end annotation
.end field

.field public o:Ldb/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/o0;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 8
    .line 9
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, LLb/o0;->q:Ljava/util/concurrent/atomic/AtomicLong;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(LLb/f0;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LLb/o0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, LLb/o0;->e:I

    .line 13
    .line 14
    const-string v0, "?????"

    .line 15
    .line 16
    iput-object v0, p0, LLb/o0;->f:Ljava/lang/String;

    .line 17
    .line 18
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 19
    .line 20
    const-wide/16 v1, 0x0

    .line 21
    .line 22
    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, LLb/o0;->j:Ljava/util/concurrent/atomic/AtomicLong;

    .line 26
    .line 27
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, LLb/o0;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 34
    .line 35
    invoke-virtual {p1}, LLb/f0;->c()LLb/f0;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, LLb/o0;->d:LLb/f0;

    .line 40
    .line 41
    invoke-virtual {p2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    iput-object p2, p0, LLb/o0;->b:Ljava/lang/String;

    .line 46
    .line 47
    if-eqz p3, :cond_0

    .line 48
    .line 49
    const-string p2, "??"

    .line 50
    .line 51
    invoke-virtual {p3, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    if-nez p2, :cond_0

    .line 56
    .line 57
    iput-object p3, p0, LLb/o0;->f:Ljava/lang/String;

    .line 58
    .line 59
    :cond_0
    iget-object p2, p0, LLb/o0;->f:Ljava/lang/String;

    .line 60
    .line 61
    iput-object p2, p0, LLb/o0;->c:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {p1}, LLb/f0;->b()Ldb/i;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-interface {p1}, Ldb/i;->n()Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    iput-boolean p1, p0, LLb/o0;->l:Z

    .line 72
    .line 73
    if-eqz p1, :cond_1

    .line 74
    .line 75
    new-instance p1, Ljava/util/LinkedList;

    .line 76
    .line 77
    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    .line 78
    .line 79
    .line 80
    iput-object p1, p0, LLb/o0;->m:Ljava/util/List;

    .line 81
    .line 82
    new-instance p1, Ljava/util/LinkedList;

    .line 83
    .line 84
    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    .line 85
    .line 86
    .line 87
    iput-object p1, p0, LLb/o0;->n:Ljava/util/List;

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    const/4 p1, 0x0

    .line 91
    iput-object p1, p0, LLb/o0;->m:Ljava/util/List;

    .line 92
    .line 93
    iput-object p1, p0, LLb/o0;->n:Ljava/util/List;

    .line 94
    .line 95
    :goto_0
    return-void
.end method

.method public static B0([Ljava/lang/StackTraceElement;)[Ljava/lang/StackTraceElement;
    .locals 6

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x2

    .line 4
    :goto_0
    if-ge v1, v0, :cond_2

    .line 5
    .line 6
    aget-object v3, p0, v1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    const-class v4, LLb/o0;

    .line 11
    .line 12
    invoke-virtual {v4}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    const-string v4, "close"

    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_0

    .line 37
    .line 38
    add-int/lit8 v2, v2, 0x1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_0
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    const-string v4, "org.junit.runners."

    .line 46
    .line 47
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_1

    .line 52
    .line 53
    add-int/lit8 v0, v1, -0x4

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    :goto_2
    sub-int/2addr v0, v2

    .line 60
    new-array v1, v0, [Ljava/lang/StackTraceElement;

    .line 61
    .line 62
    const/4 v3, 0x0

    .line 63
    invoke-static {p0, v2, v1, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 64
    .line 65
    .line 66
    return-object v1
.end method

.method public static f(LLb/h0;Lpb/c;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const-string p0, "A:"

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p1}, Lpb/c;->X()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/16 v0, -0x5e

    .line 14
    .line 15
    if-eq p0, v0, :cond_2

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    if-eq p0, v0, :cond_2

    .line 19
    .line 20
    const/16 v0, 0x25

    .line 21
    .line 22
    const-string v1, "Invalid operation for "

    .line 23
    .line 24
    if-eq p0, v0, :cond_0

    .line 25
    .line 26
    const/16 v0, 0x32

    .line 27
    .line 28
    if-eq p0, v0, :cond_0

    .line 29
    .line 30
    const/16 v0, 0x71

    .line 31
    .line 32
    if-eq p0, v0, :cond_2

    .line 33
    .line 34
    packed-switch p0, :pswitch_data_0

    .line 35
    .line 36
    .line 37
    new-instance p0, LLb/O;

    .line 38
    .line 39
    new-instance v0, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string p2, " service"

    .line 51
    .line 52
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-direct {p0, p1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_0
    move-object p0, p1

    .line 67
    check-cast p0, Lsb/a;

    .line 68
    .line 69
    invoke-virtual {p0}, Lsb/a;->Z0()B

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    and-int/lit16 p0, p0, 0xff

    .line 74
    .line 75
    const/16 v0, -0x29

    .line 76
    .line 77
    if-eq p0, v0, :cond_2

    .line 78
    .line 79
    if-eqz p0, :cond_2

    .line 80
    .line 81
    const/16 v0, 0x10

    .line 82
    .line 83
    if-eq p0, v0, :cond_2

    .line 84
    .line 85
    const/16 v0, 0x23

    .line 86
    .line 87
    if-eq p0, v0, :cond_2

    .line 88
    .line 89
    const/16 v0, 0x26

    .line 90
    .line 91
    if-eq p0, v0, :cond_2

    .line 92
    .line 93
    const/16 v0, 0x68

    .line 94
    .line 95
    if-eq p0, v0, :cond_2

    .line 96
    .line 97
    const/16 v0, 0x53

    .line 98
    .line 99
    if-eq p0, v0, :cond_2

    .line 100
    .line 101
    const/16 v0, 0x54

    .line 102
    .line 103
    if-ne p0, v0, :cond_1

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_1
    new-instance p0, LLb/O;

    .line 107
    .line 108
    new-instance v0, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string p2, " service: "

    .line 120
    .line 121
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-direct {p0, p1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    throw p0

    .line 135
    :cond_2
    :goto_0
    :pswitch_0
    return-void

    .line 136
    nop

    .line 137
    :pswitch_data_0
    .packed-switch 0x2d
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public C()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LLb/o0;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public D()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/o0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x2

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, LLb/o0;->u()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0

    .line 15
    :cond_0
    iget-object v0, p0, LLb/o0;->d:LLb/f0;

    .line 16
    .line 17
    invoke-virtual {v0}, LLb/f0;->s()LLb/h0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :try_start_0
    invoke-virtual {v0}, LLb/h0;->H1()Llb/m;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v1}, Llb/m;->m0()Z

    .line 26
    .line 27
    .line 28
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    invoke-virtual {v0}, LOb/f;->close()V

    .line 30
    .line 31
    .line 32
    return v1

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    :try_start_1
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 35
    :catchall_1
    move-exception v2

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    :try_start_2
    invoke-virtual {v0}, LOb/f;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_2
    move-exception v0

    .line 43
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    :goto_0
    throw v2
.end method

.method public H()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LLb/o0;->h:Z

    .line 3
    .line 4
    return-void
.end method

.method public final I0(LLb/h0;LLb/f0;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-string v2, "Signature error during negotiate validation"

    .line 4
    .line 5
    invoke-virtual {p1}, LLb/h0;->o()Z

    .line 6
    .line 7
    .line 8
    move-result v3

    .line 9
    if-eqz v3, :cond_6

    .line 10
    .line 11
    invoke-virtual {p1}, LLb/h0;->G1()Llb/i;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    if-eqz v3, :cond_6

    .line 16
    .line 17
    invoke-virtual {p2}, LLb/f0;->b()Ldb/i;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-interface {v3}, Ldb/i;->M()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    goto/16 :goto_2

    .line 28
    .line 29
    :cond_0
    invoke-virtual {p1}, LLb/h0;->H1()Llb/m;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, LBb/f;

    .line 34
    .line 35
    invoke-virtual {v3}, LBb/f;->q()Ldb/n;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    sget-object v5, Ldb/n;->h:Ldb/n;

    .line 40
    .line 41
    invoke-virtual {v4, v5}, Ldb/n;->a(Ldb/n;)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_1

    .line 46
    .line 47
    sget-object p1, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 48
    .line 49
    const-string p2, "Secure negotiation does not apply, is SMB3.1"

    .line 50
    .line 51
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_1
    new-instance v4, LBb/e;

    .line 56
    .line 57
    invoke-virtual {p2}, LLb/f0;->b()Ldb/i;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-virtual {p1, v3}, LLb/h0;->P1(LBb/f;)I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    invoke-direct {v4, v5, p1}, LBb/e;-><init>(Ldb/i;I)V

    .line 66
    .line 67
    .line 68
    sget-object p1, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 69
    .line 70
    const-string v5, "Sending VALIDATE_NEGOTIATE_INFO"

    .line 71
    .line 72
    invoke-interface {p1, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    new-instance v5, Lzb/a;

    .line 76
    .line 77
    invoke-virtual {p2}, LLb/f0;->b()Ldb/i;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    const v6, 0x140204

    .line 82
    .line 83
    .line 84
    invoke-direct {v5, p2, v6}, Lzb/a;-><init>(Ldb/i;I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v5, v1}, Lzb/a;->f1(I)V

    .line 88
    .line 89
    .line 90
    new-instance p2, Lzb/h;

    .line 91
    .line 92
    invoke-virtual {v4}, LBb/e;->f1()I

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    invoke-virtual {v4}, LBb/e;->g1()[B

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    invoke-virtual {v4}, LBb/e;->k1()I

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    int-to-short v8, v8

    .line 105
    invoke-virtual {v4}, LBb/e;->h1()[I

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-direct {p2, v6, v7, v8, v4}, Lzb/h;-><init>(I[BI[I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v5, p2}, Lzb/a;->g1(Ldb/p;)V

    .line 113
    .line 114
    .line 115
    :try_start_0
    new-array p2, v1, [LLb/B;

    .line 116
    .line 117
    sget-object v4, LLb/B;->c:LLb/B;

    .line 118
    .line 119
    aput-object v4, p2, v0

    .line 120
    .line 121
    invoke-virtual {p0, v5, p2}, LLb/o0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    check-cast p2, Lzb/b;
    :try_end_0
    .catch LLb/F; {:try_start_0 .. :try_end_0} :catch_1
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 126
    .line 127
    const-class v0, Lzb/i;

    .line 128
    .line 129
    invoke-virtual {p2, v0}, Lzb/b;->i1(Ljava/lang/Class;)Ldb/k;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    check-cast p2, Lzb/i;

    .line 134
    .line 135
    invoke-virtual {v3}, LBb/f;->l1()I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    invoke-virtual {p2}, Lzb/i;->h()I

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-ne v0, v1, :cond_2

    .line 144
    .line 145
    invoke-virtual {v3}, LBb/f;->f1()I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    invoke-virtual {p2}, Lzb/i;->d()I

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-ne v0, v1, :cond_2

    .line 154
    .line 155
    invoke-virtual {v3}, LBb/f;->h1()I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    invoke-virtual {p2}, Lzb/i;->f()I

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    if-ne v0, v1, :cond_2

    .line 164
    .line 165
    invoke-virtual {v3}, LBb/f;->o1()[B

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-virtual {p2}, Lzb/i;->i()[B

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    invoke-static {v0, p2}, Ljava/util/Arrays;->equals([B[B)Z

    .line 174
    .line 175
    .line 176
    move-result p2

    .line 177
    if-eqz p2, :cond_2

    .line 178
    .line 179
    const-string p2, "Secure negotiation OK"

    .line 180
    .line 181
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    return-void

    .line 185
    :cond_2
    const-string p2, "Secure negotiation failure"

    .line 186
    .line 187
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    new-instance p1, Ldb/e;

    .line 191
    .line 192
    const-string p2, "Mismatched attributes validating negotiate info"

    .line 193
    .line 194
    invoke-direct {p1, p2}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    throw p1

    .line 198
    :catch_0
    move-exception p1

    .line 199
    goto :goto_0

    .line 200
    :catch_1
    move-exception p1

    .line 201
    goto :goto_1

    .line 202
    :goto_0
    sget-object p2, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 203
    .line 204
    invoke-interface {p2}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 205
    .line 206
    .line 207
    move-result v3

    .line 208
    if-eqz v3, :cond_3

    .line 209
    .line 210
    invoke-virtual {p1}, LLb/O;->c()I

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    new-array v1, v1, [Ljava/lang/Object;

    .line 219
    .line 220
    aput-object v3, v1, v0

    .line 221
    .line 222
    const-string v0, "VALIDATE_NEGOTIATE_INFO response code 0x%x"

    .line 223
    .line 224
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-interface {p2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    :cond_3
    const-string v0, "VALIDATE_NEGOTIATE_INFO returned error"

    .line 232
    .line 233
    invoke-interface {p2, v0, p1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v5}, Lvb/c;->E0()Lvb/d;

    .line 237
    .line 238
    .line 239
    move-result-object p2

    .line 240
    check-cast p2, Lzb/b;

    .line 241
    .line 242
    invoke-virtual {p2}, Lvb/d;->n0()Z

    .line 243
    .line 244
    .line 245
    move-result p2

    .line 246
    if-eqz p2, :cond_4

    .line 247
    .line 248
    invoke-virtual {v5}, Lvb/c;->E0()Lvb/d;

    .line 249
    .line 250
    .line 251
    move-result-object p2

    .line 252
    check-cast p2, Lzb/b;

    .line 253
    .line 254
    invoke-virtual {p2}, Lvb/d;->x()Z

    .line 255
    .line 256
    .line 257
    move-result p2

    .line 258
    if-nez p2, :cond_5

    .line 259
    .line 260
    :cond_4
    invoke-virtual {p1}, LLb/O;->c()I

    .line 261
    .line 262
    .line 263
    move-result p2

    .line 264
    const v0, -0x3fffffde    # -2.000008f

    .line 265
    .line 266
    .line 267
    if-eq p2, v0, :cond_5

    .line 268
    .line 269
    return-void

    .line 270
    :cond_5
    new-instance p2, LLb/E;

    .line 271
    .line 272
    invoke-direct {p2, v2, p1}, LLb/E;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 273
    .line 274
    .line 275
    throw p2

    .line 276
    :goto_1
    new-instance p2, LLb/E;

    .line 277
    .line 278
    invoke-direct {p2, v2, p1}, LLb/E;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 279
    .line 280
    .line 281
    throw p2

    .line 282
    :cond_6
    :goto_2
    sget-object p1, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 283
    .line 284
    const-string p2, "Secure negotiation does not apply"

    .line 285
    .line 286
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    return-void
.end method

.method public J(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/o0;->b:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    const-string p1, "??"

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, LLb/o0;->f:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    :cond_0
    const/4 p1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    :goto_0
    return p1
.end method

.method public final N0(LLb/h0;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    :goto_0
    iget-object v0, p0, LLb/o0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v1, 0x3

    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    :try_start_0
    sget-object v0, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 17
    .line 18
    const-string v1, "Waiting for transport"

    .line 19
    .line 20
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->wait()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catch_0
    move-exception p1

    .line 28
    new-instance v0, LLb/O;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-direct {v0, v1, p1}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :cond_1
    new-instance p1, LLb/O;

    .line 39
    .line 40
    const-string v0, "Disconnecting during tree connect"

    .line 41
    .line 42
    invoke-direct {p1, v0}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1

    .line 46
    :cond_2
    return v0
.end method

.method public V0()I
    .locals 2

    .line 1
    invoke-virtual {p0}, LLb/o0;->i()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "LPT1:"

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const/16 v0, 0x20

    .line 14
    .line 15
    return v0

    .line 16
    :cond_0
    const-string v1, "COMM"

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x40

    .line 25
    .line 26
    return v0

    .line 27
    :cond_1
    const/16 v0, 0x8

    .line 28
    .line 29
    return v0
.end method

.method public X(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, LLb/o0;->j:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sget-object v2, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 8
    .line 9
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    new-instance v3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v4, "Release tree "

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v4, " "

    .line 29
    .line 30
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    if-eqz p1, :cond_1

    .line 44
    .line 45
    iget-boolean p1, p0, LLb/o0;->l:Z

    .line 46
    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    iget-object p1, p0, LLb/o0;->n:Ljava/util/List;

    .line 50
    .line 51
    monitor-enter p1

    .line 52
    :try_start_0
    iget-object v3, p0, LLb/o0;->n:Ljava/util/List;

    .line 53
    .line 54
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v4}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-static {v4}, LLb/o0;->B0([Ljava/lang/StackTraceElement;)[Ljava/lang/StackTraceElement;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    monitor-exit p1

    .line 70
    goto :goto_0

    .line 71
    :catchall_0
    move-exception v0

    .line 72
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    throw v0

    .line 74
    :cond_1
    :goto_0
    const-wide/16 v3, 0x0

    .line 75
    .line 76
    cmp-long p1, v0, v3

    .line 77
    .line 78
    if-nez p1, :cond_3

    .line 79
    .line 80
    monitor-enter p0

    .line 81
    :try_start_1
    const-string p1, "Usage dropped to zero, release session"

    .line 82
    .line 83
    invoke-interface {v2, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p0, LLb/o0;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 87
    .line 88
    const/4 v0, 0x1

    .line 89
    const/4 v1, 0x0

    .line 90
    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_2

    .line 95
    .line 96
    iget-object p1, p0, LLb/o0;->d:LLb/f0;

    .line 97
    .line 98
    invoke-virtual {p1}, LLb/f0;->release()V

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :catchall_1
    move-exception p1

    .line 103
    goto :goto_2

    .line 104
    :cond_2
    :goto_1
    monitor-exit p0

    .line 105
    goto :goto_3

    .line 106
    :goto_2
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 107
    throw p1

    .line 108
    :cond_3
    if-ltz p1, :cond_4

    .line 109
    .line 110
    :goto_3
    return-void

    .line 111
    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    const-string v0, "Usage count dropped below zero "

    .line 117
    .line 118
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-interface {v2, p1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0}, LLb/o0;->g()V

    .line 132
    .line 133
    .line 134
    new-instance p1, Ldb/x;

    .line 135
    .line 136
    const-string v0, "Usage count dropped below zero"

    .line 137
    .line 138
    invoke-direct {p1, v0}, Ldb/x;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    throw p1
.end method

.method public a(Ljava/lang/Class;)Ldb/K;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ldb/K;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/ClassCastException;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public a0(Llb/c;Llb/d;)Llb/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/d;",
            ">(",
            "Llb/c;",
            "TT;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, LLb/o0;->d0(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public b0(Ldb/d;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/i;->w0()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    :try_start_0
    invoke-virtual {p0, p1, p1}, LLb/o0;->p0(Llb/c;Llb/d;)Llb/d;
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception p1

    .line 17
    invoke-static {p1}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    throw p1

    .line 22
    :catch_1
    move-exception p1

    .line 23
    throw p1

    .line 24
    :cond_0
    new-instance v7, Lub/a;

    .line 25
    .line 26
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0}, Ldb/i;->V()I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v0}, Ldb/i;->u0()I

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    const-string v2, "\\"

    .line 47
    .line 48
    const-string v3, "*"

    .line 49
    .line 50
    const/16 v4, 0x10

    .line 51
    .line 52
    move-object v0, v7

    .line 53
    invoke-direct/range {v0 .. v6}, Lub/a;-><init>(Ldb/i;Ljava/lang/String;Ljava/lang/String;III)V

    .line 54
    .line 55
    .line 56
    new-instance v0, Lub/b;

    .line 57
    .line 58
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-direct {v0, p1}, Lub/b;-><init>(Ldb/i;)V

    .line 63
    .line 64
    .line 65
    :try_start_1
    invoke-virtual {p0, v7, v0}, LLb/o0;->a0(Llb/c;Llb/d;)Llb/d;
    :try_end_1
    .catch LLb/O; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ldb/e; {:try_start_1 .. :try_end_1} :catch_2

    .line 66
    .line 67
    .line 68
    :goto_0
    return-void

    .line 69
    :catch_2
    move-exception p1

    .line 70
    new-instance v0, LLb/O;

    .line 71
    .line 72
    const-string v1, "Logon share connection failed"

    .line 73
    .line 74
    invoke-direct {v0, v1, p1}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    throw v0

    .line 78
    :catch_3
    move-exception p1

    .line 79
    throw p1
.end method

.method public c()LLb/o0;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LLb/o0;->e(Z)LLb/o0;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public close()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LLb/o0;->X(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public d0(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/d;",
            ">(",
            "Llb/c;",
            "TT;",
            "Ljava/util/Set<",
            "LLb/B;",
            ">;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/o0;->j()LLb/f0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-virtual {v0}, LLb/f0;->s()LLb/h0;

    .line 6
    .line 7
    .line 8
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    :try_start_1
    invoke-interface {p2}, LOb/e;->e0()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto/16 :goto_4

    .line 17
    .line 18
    :cond_0
    :goto_0
    instance-of v2, p1, Lqb/D;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    instance-of v2, p1, LEb/c;

    .line 24
    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0, p1, p2}, LLb/o0;->p0(Llb/c;Llb/d;)Llb/d;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move-object v2, v3

    .line 33
    :goto_1
    if-eqz p1, :cond_8

    .line 34
    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    invoke-interface {v2}, LOb/e;->n0()Z

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_2

    .line 42
    .line 43
    goto/16 :goto_3

    .line 44
    .line 45
    :cond_2
    iget v2, p0, LLb/o0;->e:I

    .line 46
    .line 47
    invoke-interface {p1, v2}, Llb/c;->c0(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, LLb/h0;->o()Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-nez v2, :cond_4

    .line 55
    .line 56
    move-object v2, p1

    .line 57
    check-cast v2, Lpb/c;

    .line 58
    .line 59
    iget-object v3, p0, LLb/o0;->f:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz v3, :cond_3

    .line 62
    .line 63
    invoke-static {v1, v2, v3}, LLb/o0;->f(LLb/h0;Lpb/c;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_3
    new-instance p1, LLb/O;

    .line 68
    .line 69
    new-instance p2, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string p3, "Service is null in state "

    .line 75
    .line 76
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    iget-object p3, p0, LLb/o0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 80
    .line 81
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 82
    .line 83
    .line 84
    move-result p3

    .line 85
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw p1

    .line 96
    :cond_4
    :goto_2
    invoke-virtual {p0}, LLb/o0;->u()Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    const/4 v4, 0x1

    .line 101
    if-eqz v2, :cond_6

    .line 102
    .line 103
    const-string v2, "IPC"

    .line 104
    .line 105
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-nez v2, :cond_6

    .line 110
    .line 111
    const-string v2, "IPC$"

    .line 112
    .line 113
    iget-object v3, p0, LLb/o0;->b:Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-nez v2, :cond_6

    .line 120
    .line 121
    instance-of v2, p1, Llb/g;

    .line 122
    .line 123
    if-eqz v2, :cond_6

    .line 124
    .line 125
    move-object v2, p1

    .line 126
    check-cast v2, Llb/g;

    .line 127
    .line 128
    invoke-interface {v2}, Llb/g;->getPath()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    if-eqz v3, :cond_6

    .line 133
    .line 134
    invoke-interface {v2}, Llb/g;->getPath()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    if-lez v3, :cond_6

    .line 143
    .line 144
    sget-object v3, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 145
    .line 146
    invoke-interface {v3}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-eqz v5, :cond_5

    .line 151
    .line 152
    const-string v5, "Setting DFS request path from %s to %s"

    .line 153
    .line 154
    const/4 v6, 0x2

    .line 155
    new-array v6, v6, [Ljava/lang/Object;

    .line 156
    .line 157
    invoke-interface {v2}, Llb/g;->getPath()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    const/4 v8, 0x0

    .line 162
    aput-object v7, v6, v8

    .line 163
    .line 164
    invoke-interface {v2}, Llb/g;->F()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    aput-object v7, v6, v4

    .line 169
    .line 170
    invoke-static {v5, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    invoke-interface {v3, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    :cond_5
    invoke-interface {v2, v4}, Llb/g;->A(Z)V

    .line 178
    .line 179
    .line 180
    invoke-interface {v2}, Llb/g;->F()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-interface {v2, v3}, Llb/g;->setPath(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 185
    .line 186
    .line 187
    :cond_6
    :try_start_2
    invoke-virtual {v0, p1, p2, p3}, LLb/f0;->i0(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;

    .line 188
    .line 189
    .line 190
    move-result-object p1
    :try_end_2
    .catch LLb/O; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 191
    :try_start_3
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0}, LLb/f0;->close()V

    .line 195
    .line 196
    .line 197
    return-object p1

    .line 198
    :catchall_1
    move-exception p1

    .line 199
    goto :goto_6

    .line 200
    :catch_0
    move-exception p1

    .line 201
    :try_start_4
    invoke-virtual {p1}, LLb/O;->c()I

    .line 202
    .line 203
    .line 204
    move-result p2

    .line 205
    const p3, -0x3fffff37    # -2.000048f

    .line 206
    .line 207
    .line 208
    if-ne p2, p3, :cond_7

    .line 209
    .line 210
    sget-object p2, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 211
    .line 212
    const-string p3, "Disconnect tree on NT_STATUS_NETWORK_NAME_DELETED"

    .line 213
    .line 214
    invoke-interface {p2, p3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0, v4, v4}, LLb/o0;->y0(ZZ)Z

    .line 218
    .line 219
    .line 220
    :cond_7
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 221
    :cond_8
    :goto_3
    if-eqz v1, :cond_9

    .line 222
    .line 223
    :try_start_5
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 224
    .line 225
    .line 226
    :cond_9
    invoke-virtual {v0}, LLb/f0;->close()V

    .line 227
    .line 228
    .line 229
    return-object v2

    .line 230
    :goto_4
    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 231
    :catchall_2
    move-exception p2

    .line 232
    if-eqz v1, :cond_a

    .line 233
    .line 234
    :try_start_7
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 235
    .line 236
    .line 237
    goto :goto_5

    .line 238
    :catchall_3
    move-exception p3

    .line 239
    :try_start_8
    invoke-virtual {p1, p3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 240
    .line 241
    .line 242
    :cond_a
    :goto_5
    throw p2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 243
    :goto_6
    :try_start_9
    throw p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 244
    :catchall_4
    move-exception p2

    .line 245
    if-eqz v0, :cond_b

    .line 246
    .line 247
    :try_start_a
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 248
    .line 249
    .line 250
    goto :goto_7

    .line 251
    :catchall_5
    move-exception p3

    .line 252
    invoke-virtual {p1, p3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 253
    .line 254
    .line 255
    :cond_b
    :goto_7
    throw p2
.end method

.method public varargs d1(Llb/f;[LLb/B;)Llb/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/d;",
            ">(",
            "Llb/f<",
            "TT;>;[",
            "LLb/B;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    array-length v0, p2

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p2}, Ljava/util/EnumSet;->copyOf(Ljava/util/Collection;)Ljava/util/EnumSet;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-class p2, LLb/B;

    .line 16
    .line 17
    invoke-static {p2}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    :goto_0
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p0, p1, v0, p2}, LLb/o0;->d0(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public e(Z)LLb/o0;
    .locals 5

    .line 1
    iget-object v0, p0, LLb/o0;->j:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sget-object v2, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 8
    .line 9
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    new-instance v3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v4, "Acquire tree "

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v4, " "

    .line 29
    .line 30
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    if-eqz p1, :cond_1

    .line 44
    .line 45
    iget-boolean p1, p0, LLb/o0;->l:Z

    .line 46
    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    iget-object p1, p0, LLb/o0;->m:Ljava/util/List;

    .line 50
    .line 51
    monitor-enter p1

    .line 52
    :try_start_0
    iget-object v3, p0, LLb/o0;->m:Ljava/util/List;

    .line 53
    .line 54
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v4}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-static {v4}, LLb/o0;->B0([Ljava/lang/StackTraceElement;)[Ljava/lang/StackTraceElement;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    monitor-exit p1

    .line 70
    goto :goto_0

    .line 71
    :catchall_0
    move-exception v0

    .line 72
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    throw v0

    .line 74
    :cond_1
    :goto_0
    const-wide/16 v3, 0x1

    .line 75
    .line 76
    cmp-long p1, v0, v3

    .line 77
    .line 78
    if-nez p1, :cond_3

    .line 79
    .line 80
    monitor-enter p0

    .line 81
    :try_start_1
    iget-object p1, p0, LLb/o0;->k:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 82
    .line 83
    const/4 v0, 0x0

    .line 84
    const/4 v1, 0x1

    .line 85
    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_2

    .line 90
    .line 91
    const-string p1, "Reacquire session"

    .line 92
    .line 93
    invoke-interface {v2, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, LLb/o0;->d:LLb/f0;

    .line 97
    .line 98
    invoke-virtual {p1}, LLb/f0;->c()LLb/f0;

    .line 99
    .line 100
    .line 101
    goto :goto_1

    .line 102
    :catchall_1
    move-exception p1

    .line 103
    goto :goto_2

    .line 104
    :cond_2
    :goto_1
    monitor-exit p0

    .line 105
    goto :goto_3

    .line 106
    :goto_2
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 107
    throw p1

    .line 108
    :cond_3
    :goto_3
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LLb/o0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LLb/o0;

    .line 6
    .line 7
    iget-object v0, p1, LLb/o0;->b:Ljava/lang/String;

    .line 8
    .line 9
    iget-object p1, p1, LLb/o0;->f:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, LLb/o0;->J(Ljava/lang/String;Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public finalize()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/o0;->isConnected()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LLb/o0;->j:Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    cmp-long v4, v0, v2

    .line 16
    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    sget-object v0, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 20
    .line 21
    const-string v1, "Tree was not properly released"

    .line 22
    .line 23
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final g()V
    .locals 6

    .line 1
    iget-boolean v0, p0, LLb/o0;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, LLb/o0;->m:Ljava/util/List;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, LLb/o0;->m:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, [Ljava/lang/StackTraceElement;

    .line 26
    .line 27
    sget-object v3, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 28
    .line 29
    new-instance v4, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v5, "Acquire "

    .line 35
    .line 36
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-static {v2}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-interface {v3, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception v1

    .line 55
    goto :goto_3

    .line 56
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    iget-object v1, p0, LLb/o0;->n:Ljava/util/List;

    .line 58
    .line 59
    monitor-enter v1

    .line 60
    :try_start_1
    iget-object v0, p0, LLb/o0;->n:Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_2

    .line 71
    .line 72
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, [Ljava/lang/StackTraceElement;

    .line 77
    .line 78
    sget-object v3, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 79
    .line 80
    new-instance v4, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v5, "Release "

    .line 86
    .line 87
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-static {v2}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-interface {v3, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :catchall_1
    move-exception v0

    .line 106
    goto :goto_2

    .line 107
    :cond_2
    monitor-exit v1

    .line 108
    return-void

    .line 109
    :goto_2
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 110
    throw v0

    .line 111
    :goto_3
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 112
    throw v1
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, LLb/o0;->b:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, LLb/o0;->f:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    mul-int/lit8 v1, v1, 0x7

    .line 14
    .line 15
    add-int/2addr v0, v1

    .line 16
    return v0
.end method

.method public i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/o0;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public i0(Ldb/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LLb/o0;->o:Ldb/l;

    .line 2
    .line 3
    return-void
.end method

.method public isConnected()Z
    .locals 2

    .line 1
    iget v0, p0, LLb/o0;->e:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, LLb/o0;->d:LLb/f0;

    .line 7
    .line 8
    invoke-virtual {v0}, LLb/f0;->isConnected()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LLb/o0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x2

    .line 21
    if-ne v0, v1, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    return v0
.end method

.method public j()LLb/f0;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/o0;->d:LLb/f0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/f0;->c()LLb/f0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/o0;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()I
    .locals 1

    .line 1
    iget v0, p0, LLb/o0;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public p()J
    .locals 2

    .line 1
    iget-wide v0, p0, LLb/o0;->i:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public p0(Llb/c;Llb/d;)Llb/d;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/d;",
            ">(",
            "Llb/c;",
            "TT;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    move-object v1, p0

    .line 2
    invoke-virtual {p0}, LLb/o0;->j()LLb/f0;

    .line 3
    .line 4
    .line 5
    move-result-object v2

    .line 6
    :try_start_0
    invoke-virtual {v2}, LLb/f0;->s()LLb/h0;

    .line 7
    .line 8
    .line 9
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    :try_start_1
    monitor-enter v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 11
    :try_start_2
    invoke-virtual {v3}, LLb/h0;->S2()Z

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v3}, LLb/o0;->N0(LLb/h0;)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v4, 0x2

    .line 19
    const/4 v5, 0x0

    .line 20
    if-ne v0, v4, :cond_0

    .line 21
    .line 22
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 23
    :try_start_3
    invoke-virtual {v3}, LOb/f;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2}, LLb/f0;->close()V

    .line 27
    .line 28
    .line 29
    return-object v5

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    move-object v3, v0

    .line 32
    goto/16 :goto_6

    .line 33
    .line 34
    :catchall_1
    move-exception v0

    .line 35
    goto/16 :goto_4

    .line 36
    .line 37
    :cond_0
    :try_start_4
    iget-object v0, v1, LLb/o0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 38
    .line 39
    const/4 v6, 0x1

    .line 40
    invoke-virtual {v0, v6}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndSet(I)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-ne v0, v6, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0, v3}, LLb/o0;->N0(LLb/h0;)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-ne v0, v4, :cond_1

    .line 51
    .line 52
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 53
    :try_start_5
    invoke-virtual {v3}, LOb/f;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 54
    .line 55
    .line 56
    invoke-virtual {v2}, LLb/f0;->close()V

    .line 57
    .line 58
    .line 59
    return-object v5

    .line 60
    :cond_1
    :try_start_6
    new-instance v0, LLb/O;

    .line 61
    .line 62
    const-string v4, "Tree disconnected while waiting for connection"

    .line 63
    .line 64
    invoke-direct {v0, v4}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw v0

    .line 68
    :cond_2
    if-ne v0, v4, :cond_3

    .line 69
    .line 70
    monitor-exit v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 71
    :try_start_7
    invoke-virtual {v3}, LOb/f;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2}, LLb/f0;->close()V

    .line 75
    .line 76
    .line 77
    return-object v5

    .line 78
    :cond_3
    :try_start_8
    sget-object v4, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 79
    .line 80
    invoke-interface {v4}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 81
    .line 82
    .line 83
    move-result v7

    .line 84
    if-eqz v7, :cond_4

    .line 85
    .line 86
    new-instance v7, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v8, "Connection state was "

    .line 92
    .line 93
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-interface {v4, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 104
    .line 105
    .line 106
    :cond_4
    :try_start_9
    invoke-virtual {v2}, LLb/f0;->p()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    if-eqz v0, :cond_a

    .line 111
    .line 112
    invoke-virtual {v3}, LLb/h0;->H1()Llb/m;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    new-instance v8, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 119
    .line 120
    .line 121
    const-string v9, "\\\\"

    .line 122
    .line 123
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const/16 v0, 0x5c

    .line 130
    .line 131
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    iget-object v0, v1, LLb/o0;->b:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v12

    .line 143
    iget-object v13, v1, LLb/o0;->c:Ljava/lang/String;

    .line 144
    .line 145
    invoke-interface {v4}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    if-eqz v0, :cond_5

    .line 150
    .line 151
    new-instance v0, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 154
    .line 155
    .line 156
    const-string v8, "treeConnect: unc="

    .line 157
    .line 158
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    const-string v8, ",service="

    .line 165
    .line 166
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-interface {v4, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    goto :goto_0

    .line 180
    :catchall_2
    move-exception v0

    .line 181
    goto/16 :goto_3

    .line 182
    .line 183
    :catch_0
    move-exception v0

    .line 184
    goto/16 :goto_2

    .line 185
    .line 186
    :cond_5
    :goto_0
    invoke-virtual {v3}, LLb/h0;->o()Z

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    if-eqz v0, :cond_7

    .line 191
    .line 192
    new-instance v0, LEb/a;

    .line 193
    .line 194
    invoke-virtual {v2}, LLb/f0;->b()Ldb/i;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    invoke-direct {v0, v4, v12}, LEb/a;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    if-eqz p1, :cond_6

    .line 202
    .line 203
    move-object/from16 v4, p1

    .line 204
    .line 205
    check-cast v4, Lvb/b;

    .line 206
    .line 207
    invoke-virtual {v0, v4}, LEb/a;->p0(Lvb/b;)Z

    .line 208
    .line 209
    .line 210
    :cond_6
    move-object v4, v0

    .line 211
    move-object v0, v5

    .line 212
    goto :goto_1

    .line 213
    :cond_7
    new-instance v0, Lqb/C;

    .line 214
    .line 215
    invoke-virtual {v2}, LLb/f0;->b()Ldb/i;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    move-object/from16 v8, p2

    .line 220
    .line 221
    check-cast v8, Lpb/c;

    .line 222
    .line 223
    invoke-direct {v0, v4, v8}, Lqb/C;-><init>(Ldb/i;Lpb/c;)V

    .line 224
    .line 225
    .line 226
    new-instance v4, Lqb/B;

    .line 227
    .line 228
    invoke-virtual {v2}, LLb/f0;->getContext()Ldb/d;

    .line 229
    .line 230
    .line 231
    move-result-object v10

    .line 232
    check-cast v7, Lqb/n;

    .line 233
    .line 234
    invoke-virtual {v7}, Lqb/n;->e1()Lqb/b;

    .line 235
    .line 236
    .line 237
    move-result-object v11

    .line 238
    move-object/from16 v14, p1

    .line 239
    .line 240
    check-cast v14, Lpb/c;

    .line 241
    .line 242
    move-object v9, v4

    .line 243
    invoke-direct/range {v9 .. v14}, Lqb/B;-><init>(Ldb/d;Lqb/b;Ljava/lang/String;Ljava/lang/String;Lpb/c;)V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 244
    .line 245
    .line 246
    :goto_1
    :try_start_a
    invoke-virtual {v2, v4, v0}, LLb/f0;->d0(Llb/c;Llb/d;)Llb/d;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    check-cast v0, Llb/n;

    .line 251
    .line 252
    invoke-virtual {p0, v3, v2, v0}, LLb/o0;->t0(LLb/h0;LLb/f0;Llb/n;)V

    .line 253
    .line 254
    .line 255
    if-eqz p2, :cond_8

    .line 256
    .line 257
    invoke-interface/range {p2 .. p2}, LOb/e;->n0()Z

    .line 258
    .line 259
    .line 260
    move-result v7
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 261
    if-eqz v7, :cond_8

    .line 262
    .line 263
    :try_start_b
    invoke-virtual {v3}, Ljava/lang/Object;->notifyAll()V

    .line 264
    .line 265
    .line 266
    monitor-exit v3
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 267
    :try_start_c
    invoke-virtual {v3}, LOb/f;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 268
    .line 269
    .line 270
    invoke-virtual {v2}, LLb/f0;->close()V

    .line 271
    .line 272
    .line 273
    return-object p2

    .line 274
    :catch_1
    move-exception v0

    .line 275
    move-object v5, v4

    .line 276
    goto :goto_2

    .line 277
    :cond_8
    :try_start_d
    invoke-virtual {v3}, LLb/h0;->o()Z

    .line 278
    .line 279
    .line 280
    move-result v7

    .line 281
    if-eqz v7, :cond_9

    .line 282
    .line 283
    invoke-interface {v0}, Llb/d;->e()Llb/d;

    .line 284
    .line 285
    .line 286
    move-result-object v0
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_1
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 287
    :try_start_e
    invoke-virtual {v3}, Ljava/lang/Object;->notifyAll()V

    .line 288
    .line 289
    .line 290
    monitor-exit v3
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 291
    :try_start_f
    invoke-virtual {v3}, LOb/f;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    .line 292
    .line 293
    .line 294
    invoke-virtual {v2}, LLb/f0;->close()V

    .line 295
    .line 296
    .line 297
    return-object v0

    .line 298
    :cond_9
    :try_start_10
    invoke-virtual {v3}, Ljava/lang/Object;->notifyAll()V

    .line 299
    .line 300
    .line 301
    monitor-exit v3
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    .line 302
    :try_start_11
    invoke-virtual {v3}, LOb/f;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_0

    .line 303
    .line 304
    .line 305
    invoke-virtual {v2}, LLb/f0;->close()V

    .line 306
    .line 307
    .line 308
    return-object v5

    .line 309
    :cond_a
    :try_start_12
    new-instance v0, LLb/O;

    .line 310
    .line 311
    const-string v4, "Transport disconnected while waiting for connection"

    .line 312
    .line 313
    invoke-direct {v0, v4}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    throw v0
    :try_end_12
    .catch Ljava/io/IOException; {:try_start_12 .. :try_end_12} :catch_0
    .catchall {:try_start_12 .. :try_end_12} :catchall_2

    .line 317
    :goto_2
    if-eqz v5, :cond_c

    .line 318
    .line 319
    :try_start_13
    invoke-interface {v5}, Llb/b;->getResponse()Llb/d;

    .line 320
    .line 321
    .line 322
    move-result-object v4

    .line 323
    if-eqz v4, :cond_c

    .line 324
    .line 325
    invoke-interface {v5}, Llb/b;->getResponse()Llb/d;

    .line 326
    .line 327
    .line 328
    move-result-object v4

    .line 329
    check-cast v4, Llb/n;

    .line 330
    .line 331
    invoke-interface {v4}, LOb/e;->n0()Z

    .line 332
    .line 333
    .line 334
    move-result v5

    .line 335
    if-eqz v5, :cond_c

    .line 336
    .line 337
    invoke-interface {v4}, LOb/e;->D()Z

    .line 338
    .line 339
    .line 340
    move-result v5

    .line 341
    if-nez v5, :cond_c

    .line 342
    .line 343
    invoke-interface {v4}, LOb/e;->U()I

    .line 344
    .line 345
    .line 346
    move-result v5

    .line 347
    if-nez v5, :cond_c

    .line 348
    .line 349
    invoke-virtual {v3}, LLb/h0;->W0()Z

    .line 350
    .line 351
    .line 352
    move-result v5

    .line 353
    if-nez v5, :cond_b

    .line 354
    .line 355
    invoke-virtual {p0, v3, v2, v4}, LLb/o0;->t0(LLb/h0;LLb/f0;Llb/n;)V

    .line 356
    .line 357
    .line 358
    :cond_b
    throw v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_2

    .line 359
    :cond_c
    const/4 v4, 0x0

    .line 360
    :try_start_14
    sget-object v5, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 361
    .line 362
    const-string v7, "Disconnect tree on treeConnectFailure"

    .line 363
    .line 364
    invoke-interface {v5, v7, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {p0, v6, v6}, LLb/o0;->y0(ZZ)Z
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_3

    .line 368
    .line 369
    .line 370
    :try_start_15
    iget-object v5, v1, LLb/o0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 371
    .line 372
    invoke-virtual {v5, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 373
    .line 374
    .line 375
    throw v0

    .line 376
    :catchall_3
    move-exception v0

    .line 377
    iget-object v5, v1, LLb/o0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 378
    .line 379
    invoke-virtual {v5, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 380
    .line 381
    .line 382
    throw v0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_2

    .line 383
    :goto_3
    :try_start_16
    invoke-virtual {v3}, Ljava/lang/Object;->notifyAll()V

    .line 384
    .line 385
    .line 386
    throw v0

    .line 387
    :goto_4
    monitor-exit v3
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_1

    .line 388
    :try_start_17
    throw v0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_4

    .line 389
    :catchall_4
    move-exception v0

    .line 390
    move-object v4, v0

    .line 391
    :try_start_18
    throw v4
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_5

    .line 392
    :catchall_5
    move-exception v0

    .line 393
    move-object v5, v0

    .line 394
    if-eqz v3, :cond_d

    .line 395
    .line 396
    :try_start_19
    invoke-virtual {v3}, LOb/f;->close()V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_6

    .line 397
    .line 398
    .line 399
    goto :goto_5

    .line 400
    :catchall_6
    move-exception v0

    .line 401
    move-object v3, v0

    .line 402
    :try_start_1a
    invoke-virtual {v4, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 403
    .line 404
    .line 405
    :cond_d
    :goto_5
    throw v5
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_0

    .line 406
    :goto_6
    :try_start_1b
    throw v3
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_7

    .line 407
    :catchall_7
    move-exception v0

    .line 408
    move-object v4, v0

    .line 409
    if-eqz v2, :cond_e

    .line 410
    .line 411
    :try_start_1c
    invoke-virtual {v2}, LLb/f0;->close()V
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_8

    .line 412
    .line 413
    .line 414
    goto :goto_7

    .line 415
    :catchall_8
    move-exception v0

    .line 416
    move-object v2, v0

    .line 417
    invoke-virtual {v3, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 418
    .line 419
    .line 420
    :cond_e
    :goto_7
    throw v4
.end method

.method public release()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LLb/o0;->X(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public s()Ldb/l;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/o0;->o:Ldb/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final t0(LLb/h0;LLb/f0;Llb/n;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-interface {p3}, Llb/n;->Z()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    invoke-interface {p3}, Llb/n;->k0()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, LLb/o0;->e:I

    .line 12
    .line 13
    invoke-interface {p3}, Llb/n;->getService()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, LLb/h0;->o()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance p1, LLb/O;

    .line 27
    .line 28
    const-string p2, "Service is NULL"

    .line 29
    .line 30
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :cond_1
    :goto_0
    invoke-virtual {p1}, LLb/h0;->getContext()Ldb/d;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v1}, Ldb/i;->r0()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_4

    .line 47
    .line 48
    const-string v1, "IPC$"

    .line 49
    .line 50
    invoke-virtual {p0}, LLb/o0;->k()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    const-string v1, "IPC"

    .line 61
    .line 62
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_4

    .line 67
    .line 68
    :cond_2
    invoke-virtual {p2}, LLb/f0;->g()LLb/b;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-interface {v1}, Ldb/j;->c()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_4

    .line 77
    .line 78
    invoke-virtual {p2}, LLb/f0;->i()Llb/i;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    if-eqz v1, :cond_3

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    new-instance p1, LLb/O;

    .line 86
    .line 87
    const-string p2, "IPC signing is enforced, but no signing is available"

    .line 88
    .line 89
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p1

    .line 93
    :cond_4
    :goto_1
    iput-object v0, p0, LLb/o0;->f:Ljava/lang/String;

    .line 94
    .line 95
    invoke-interface {p3}, Llb/n;->E()Z

    .line 96
    .line 97
    .line 98
    move-result p3

    .line 99
    iput-boolean p3, p0, LLb/o0;->g:Z

    .line 100
    .line 101
    sget-object p3, LLb/o0;->q:Ljava/util/concurrent/atomic/AtomicLong;

    .line 102
    .line 103
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    .line 104
    .line 105
    .line 106
    move-result-wide v0

    .line 107
    iput-wide v0, p0, LLb/o0;->i:J

    .line 108
    .line 109
    iget-object p3, p0, LLb/o0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 110
    .line 111
    const/4 v0, 0x2

    .line 112
    invoke-virtual {p3, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 113
    .line 114
    .line 115
    :try_start_0
    invoke-virtual {p0, p1, p2}, LLb/o0;->I0(LLb/h0;LLb/f0;)V
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :catch_0
    move-exception p2

    .line 120
    const/4 p3, 0x1

    .line 121
    :try_start_1
    invoke-virtual {p1, p3}, LOb/f;->g(Z)Z
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 122
    .line 123
    .line 124
    goto :goto_2

    .line 125
    :catch_1
    move-exception p1

    .line 126
    sget-object p3, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 127
    .line 128
    const-string v0, "Failed to disconnect transport"

    .line 129
    .line 130
    invoke-interface {p3, v0, p1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 134
    .line 135
    .line 136
    :goto_2
    throw p2

    .line 137
    :cond_5
    new-instance p1, LLb/O;

    .line 138
    .line 139
    const-string p2, "TreeID is invalid"

    .line 140
    .line 141
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SmbTree[share="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LLb/o0;->b:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ",service="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, LLb/o0;->f:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ",tid="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget v1, p0, LLb/o0;->e:I

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ",inDfs="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-boolean v1, p0, LLb/o0;->g:Z

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, ",inDomainDfs="

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget-boolean v1, p0, LLb/o0;->h:Z

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v1, ",connectionState="

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, LLb/o0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v1, ",usage="

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, LLb/o0;->j:Ljava/util/concurrent/atomic/AtomicLong;

    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 74
    .line 75
    .line 76
    move-result-wide v1

    .line 77
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v1, "]"

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    return-object v0
.end method

.method public u()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LLb/o0;->g:Z

    .line 2
    .line 3
    return v0
.end method

.method public y0(ZZ)Z
    .locals 8

    .line 1
    invoke-virtual {p0}, LLb/o0;->j()LLb/f0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-virtual {v0}, LLb/f0;->s()LLb/h0;

    .line 6
    .line 7
    .line 8
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 9
    :try_start_1
    monitor-enter v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 10
    :try_start_2
    iget-object v2, p0, LLb/o0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 11
    .line 12
    const/4 v3, 0x3

    .line 13
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndSet(I)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x2

    .line 18
    const/4 v4, 0x0

    .line 19
    if-ne v2, v3, :cond_5

    .line 20
    .line 21
    iget-object v2, p0, LLb/o0;->j:Ljava/util/concurrent/atomic/AtomicLong;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 24
    .line 25
    .line 26
    move-result-wide v2

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    const-wide/16 v5, 0x1

    .line 30
    .line 31
    cmp-long v7, v2, v5

    .line 32
    .line 33
    if-nez v7, :cond_1

    .line 34
    .line 35
    :cond_0
    if-nez p2, :cond_3

    .line 36
    .line 37
    const-wide/16 v5, 0x0

    .line 38
    .line 39
    cmp-long p2, v2, v5

    .line 40
    .line 41
    if-lez p2, :cond_3

    .line 42
    .line 43
    :cond_1
    sget-object p2, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 44
    .line 45
    new-instance v2, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v3, "Disconnected tree while still in use "

    .line 51
    .line 52
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-interface {p2, v2}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, LLb/o0;->g()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, LLb/f0;->b()Ldb/i;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-interface {p2}, Ldb/i;->n()Z

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-nez p2, :cond_2

    .line 77
    .line 78
    const/4 p2, 0x1

    .line 79
    goto :goto_0

    .line 80
    :cond_2
    new-instance p1, Ldb/x;

    .line 81
    .line 82
    const-string p2, "Disconnected tree while still in use"

    .line 83
    .line 84
    invoke-direct {p1, p2}, Ldb/x;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p1

    .line 88
    :catchall_0
    move-exception p1

    .line 89
    goto :goto_3

    .line 90
    :cond_3
    const/4 p2, 0x0

    .line 91
    :goto_0
    if-nez p1, :cond_6

    .line 92
    .line 93
    iget p1, p0, LLb/o0;->e:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 94
    .line 95
    const/4 v2, -0x1

    .line 96
    if-eq p1, v2, :cond_6

    .line 97
    .line 98
    :try_start_3
    invoke-virtual {v1}, LLb/h0;->o()Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-eqz p1, :cond_4

    .line 103
    .line 104
    new-instance p1, LEb/c;

    .line 105
    .line 106
    invoke-virtual {v0}, LLb/f0;->b()Ldb/i;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-direct {p1, v2}, LEb/c;-><init>(Ldb/i;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1}, Lvb/c;->a1()Lvb/c;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    new-array v2, v4, [LLb/B;

    .line 118
    .line 119
    invoke-virtual {p0, p1, v2}, LLb/o0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :catch_0
    move-exception p1

    .line 124
    goto :goto_1

    .line 125
    :cond_4
    new-instance p1, Lqb/D;

    .line 126
    .line 127
    invoke-virtual {v0}, LLb/f0;->b()Ldb/i;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-direct {p1, v2}, Lqb/D;-><init>(Ldb/i;)V

    .line 132
    .line 133
    .line 134
    new-instance v2, Lqb/c;

    .line 135
    .line 136
    invoke-virtual {v0}, LLb/f0;->b()Ldb/i;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    invoke-direct {v2, v3}, Lqb/c;-><init>(Ldb/i;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0, p1, v2}, LLb/o0;->a0(Llb/c;Llb/d;)Llb/d;
    :try_end_3
    .catch Ldb/e; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 144
    .line 145
    .line 146
    goto :goto_2

    .line 147
    :goto_1
    :try_start_4
    sget-object v2, LLb/o0;->p:Lorg/slf4j/Logger;

    .line 148
    .line 149
    const-string v3, "Tree disconnect failed"

    .line 150
    .line 151
    invoke-interface {v2, v3, p1}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_5
    const/4 p2, 0x0

    .line 156
    :cond_6
    :goto_2
    iput-boolean v4, p0, LLb/o0;->g:Z

    .line 157
    .line 158
    iput-boolean v4, p0, LLb/o0;->h:Z

    .line 159
    .line 160
    iget-object p1, p0, LLb/o0;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 161
    .line 162
    invoke-virtual {p1, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 166
    .line 167
    .line 168
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 169
    :try_start_5
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0}, LLb/f0;->close()V

    .line 173
    .line 174
    .line 175
    return p2

    .line 176
    :catchall_1
    move-exception p1

    .line 177
    goto :goto_5

    .line 178
    :goto_3
    :try_start_6
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 179
    :try_start_7
    throw p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 180
    :catchall_2
    move-exception p1

    .line 181
    :try_start_8
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 182
    :catchall_3
    move-exception p2

    .line 183
    if-eqz v1, :cond_7

    .line 184
    .line 185
    :try_start_9
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 186
    .line 187
    .line 188
    goto :goto_4

    .line 189
    :catchall_4
    move-exception v1

    .line 190
    :try_start_a
    invoke-virtual {p1, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 191
    .line 192
    .line 193
    :cond_7
    :goto_4
    throw p2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 194
    :goto_5
    :try_start_b
    throw p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 195
    :catchall_5
    move-exception p2

    .line 196
    if-eqz v0, :cond_8

    .line 197
    .line 198
    :try_start_c
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 199
    .line 200
    .line 201
    goto :goto_6

    .line 202
    :catchall_6
    move-exception v0

    .line 203
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 204
    .line 205
    .line 206
    :cond_8
    :goto_6
    throw p2
.end method
