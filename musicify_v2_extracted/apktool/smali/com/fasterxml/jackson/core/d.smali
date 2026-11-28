.class public Lcom/fasterxml/jackson/core/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/fasterxml/jackson/core/d$a;
    }
.end annotation


# static fields
.field public static final e:I

.field public static final f:I

.field public static final g:Ljd/e;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public a:Lod/p;

.field public b:I

.field public c:I

.field public d:Ljd/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/fasterxml/jackson/core/d$a;->a()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sput v0, Lcom/fasterxml/jackson/core/d;->e:I

    .line 6
    .line 7
    invoke-static {}, Lcom/fasterxml/jackson/core/h$a;->a()I

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/fasterxml/jackson/core/f$b;->a()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    sput v0, Lcom/fasterxml/jackson/core/d;->f:I

    .line 15
    .line 16
    sget-object v0, Lnd/e;->h:Ljd/e;

    .line 17
    .line 18
    sput-object v0, Lcom/fasterxml/jackson/core/d;->g:Ljd/e;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a()Lnd/a;
    .locals 5

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/d$a;->USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING:Lcom/fasterxml/jackson/core/d$a;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    shl-int v0, v1, v0

    .line 9
    .line 10
    iget p0, p0, Lcom/fasterxml/jackson/core/d;->b:I

    .line 11
    .line 12
    and-int/2addr p0, v0

    .line 13
    if-eqz p0, :cond_4

    .line 14
    .line 15
    sget-object p0, Lnd/b;->b:Ljava/lang/ThreadLocal;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/ref/SoftReference;

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v0}, Ljava/lang/ref/SoftReference;->get()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lnd/a;

    .line 32
    .line 33
    :goto_0
    if-nez v0, :cond_3

    .line 34
    .line 35
    new-instance v0, Lnd/a;

    .line 36
    .line 37
    invoke-direct {v0}, Lnd/a;-><init>()V

    .line 38
    .line 39
    .line 40
    sget-object v1, Lnd/b;->a:Lnd/i;

    .line 41
    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    new-instance v2, Ljava/lang/ref/SoftReference;

    .line 45
    .line 46
    iget-object v3, v1, Lnd/i;->b:Ljava/lang/ref/ReferenceQueue;

    .line 47
    .line 48
    invoke-direct {v2, v0, v3}, Ljava/lang/ref/SoftReference;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    .line 49
    .line 50
    .line 51
    iget-object v1, v1, Lnd/i;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 52
    .line 53
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 54
    .line 55
    invoke-virtual {v1, v2, v4}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    :goto_1
    invoke-virtual {v3}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    check-cast v4, Ljava/lang/ref/SoftReference;

    .line 63
    .line 64
    if-eqz v4, :cond_2

    .line 65
    .line 66
    invoke-virtual {v1, v4}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    new-instance v2, Ljava/lang/ref/SoftReference;

    .line 71
    .line 72
    invoke-direct {v2, v0}, Ljava/lang/ref/SoftReference;-><init>(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    invoke-virtual {p0, v2}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :cond_3
    return-object v0

    .line 79
    :cond_4
    new-instance p0, Lnd/a;

    .line 80
    .line 81
    invoke-direct {p0}, Lnd/a;-><init>()V

    .line 82
    .line 83
    .line 84
    return-object p0
.end method

.method public final b(Lnd/c;Lcom/fasterxml/jackson/core/c;)Lkd/b;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Li2/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/fasterxml/jackson/core/d;->a()Lnd/a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1}, Li2/a;-><init>(Lnd/a;Ljava/io/OutputStream;)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Lcom/fasterxml/jackson/core/c;->UTF8:Lcom/fasterxml/jackson/core/c;

    .line 11
    .line 12
    iget-object v2, p0, Lcom/fasterxml/jackson/core/d;->d:Ljd/e;

    .line 13
    .line 14
    iget v3, p0, Lcom/fasterxml/jackson/core/d;->c:I

    .line 15
    .line 16
    sget-object v4, Lcom/fasterxml/jackson/core/d;->g:Ljd/e;

    .line 17
    .line 18
    if-ne p2, v1, :cond_1

    .line 19
    .line 20
    new-instance p2, Lkd/d;

    .line 21
    .line 22
    iget-object p0, p0, Lcom/fasterxml/jackson/core/d;->a:Lod/p;

    .line 23
    .line 24
    invoke-direct {p2, v0, v3, p0, p1}, Lkd/d;-><init>(Li2/a;ILod/p;Lnd/c;)V

    .line 25
    .line 26
    .line 27
    if-eq v2, v4, :cond_0

    .line 28
    .line 29
    iput-object v2, p2, Lkd/b;->j:Ljd/e;

    .line 30
    .line 31
    :cond_0
    return-object p2

    .line 32
    :cond_1
    if-ne p2, v1, :cond_2

    .line 33
    .line 34
    new-instance p2, Ljd/f;

    .line 35
    .line 36
    invoke-direct {p2, v0, p1}, Ljd/f;-><init>(Li2/a;Lnd/c;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    new-instance v1, Ljava/io/OutputStreamWriter;

    .line 41
    .line 42
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/c;->a()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-direct {v1, p1, p2}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    move-object p2, v1

    .line 50
    :goto_0
    new-instance p1, Lkd/e;

    .line 51
    .line 52
    iget-object p0, p0, Lcom/fasterxml/jackson/core/d;->a:Lod/p;

    .line 53
    .line 54
    invoke-direct {p1, v0, v3, p0, p2}, Lkd/e;-><init>(Li2/a;ILod/p;Ljava/io/Writer;)V

    .line 55
    .line 56
    .line 57
    if-eq v2, v4, :cond_3

    .line 58
    .line 59
    iput-object v2, p1, Lkd/b;->j:Ljd/e;

    .line 60
    .line 61
    :cond_3
    return-object p1
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 5

    .line 1
    new-instance v0, Lcom/fasterxml/jackson/core/d;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/fasterxml/jackson/core/d;->a:Lod/p;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    new-instance v2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    new-instance v3, Lg1/c;

    .line 14
    .line 15
    const/4 v4, 0x7

    .line 16
    invoke-direct {v3, v4}, Lg1/c;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {v2, v3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 23
    .line 24
    .line 25
    new-instance v2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 26
    .line 27
    new-instance v3, LNj/u0;

    .line 28
    .line 29
    const/4 v4, 0x7

    .line 30
    invoke-direct {v3, v4}, LNj/u0;-><init>(I)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v2, v3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    sget v2, Lcom/fasterxml/jackson/core/d;->e:I

    .line 37
    .line 38
    iput v2, v0, Lcom/fasterxml/jackson/core/d;->b:I

    .line 39
    .line 40
    sget v2, Lcom/fasterxml/jackson/core/d;->f:I

    .line 41
    .line 42
    iput v2, v0, Lcom/fasterxml/jackson/core/d;->c:I

    .line 43
    .line 44
    sget-object v2, Lcom/fasterxml/jackson/core/d;->g:Ljd/e;

    .line 45
    .line 46
    iput-object v2, v0, Lcom/fasterxml/jackson/core/d;->d:Ljd/e;

    .line 47
    .line 48
    iput-object v1, v0, Lcom/fasterxml/jackson/core/d;->a:Lod/p;

    .line 49
    .line 50
    iget v1, p0, Lcom/fasterxml/jackson/core/d;->b:I

    .line 51
    .line 52
    iput v1, v0, Lcom/fasterxml/jackson/core/d;->b:I

    .line 53
    .line 54
    iget v1, p0, Lcom/fasterxml/jackson/core/d;->c:I

    .line 55
    .line 56
    iput v1, v0, Lcom/fasterxml/jackson/core/d;->c:I

    .line 57
    .line 58
    iget-object p0, p0, Lcom/fasterxml/jackson/core/d;->d:Ljd/e;

    .line 59
    .line 60
    iput-object p0, v0, Lcom/fasterxml/jackson/core/d;->d:Ljd/e;

    .line 61
    .line 62
    return-object v0
.end method
