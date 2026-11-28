.class public final LHi/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/e;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 2

    const/4 v0, 0x2

    iput v0, p0, LHi/K;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lhk/n;

    sget-object v1, LGj/b;->b:Ljava/nio/charset/Charset;

    invoke-direct {v0, p1, v1}, Lhk/n;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    iput-object v0, p0, LHi/K;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LHi/K;->a:I

    iput-object p1, p0, LHi/K;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 4

    .line 1
    iget-object p0, p0, LHi/K;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lhk/n;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object v0, Lhk/h;->c:Lhk/h;

    .line 9
    .line 10
    iget-object p0, p0, Lhk/n;->c:Ljava/nio/ByteBuffer;

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->array()[B

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v1, "array(...)"

    .line 17
    .line 18
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    monitor-enter v0

    .line 25
    :try_start_0
    iget v1, v0, Lhk/i;->b:I

    .line 26
    .line 27
    array-length v2, p0

    .line 28
    add-int/2addr v2, v1

    .line 29
    sget v3, Lhk/g;->a:I

    .line 30
    .line 31
    if-ge v2, v3, :cond_0

    .line 32
    .line 33
    array-length v2, p0

    .line 34
    div-int/lit8 v2, v2, 0x2

    .line 35
    .line 36
    add-int/2addr v1, v2

    .line 37
    iput v1, v0, Lhk/i;->b:I

    .line 38
    .line 39
    iget-object v1, v0, Lhk/i;->a:Lbi/l;

    .line 40
    .line 41
    invoke-virtual {v1, p0}, Lbi/l;->addLast(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception p0

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    monitor-exit v0

    .line 50
    return-void

    .line 51
    :goto_1
    monitor-exit v0

    .line 52
    throw p0
.end method

.method public b(LVe/k;)V
    .locals 1

    .line 1
    iget v0, p0, LHi/K;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LHi/K;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Ljava/util/concurrent/CountDownLatch;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p0, p0, LHi/K;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lce/V;

    .line 17
    .line 18
    iget-object p0, p0, Lce/V;->f:Lce/e;

    .line 19
    .line 20
    const-string v0, "launchApplication"

    .line 21
    .line 22
    invoke-virtual {p0, v0, p1}, Lce/e;->o(Ljava/lang/String;LVe/k;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
