.class public final Lׅ/xu0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/wu0;


# instance fields
.field public final A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final X:Lׅ/xf0;


# direct methods
.method public constructor <init>(I)V
    .locals 2

    .line 1
    iput p1, p0, Lׅ/xu0;->B:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance p1, Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lׅ/xu0;->A:Ljava/lang/Object;

    .line 15
    .line 16
    new-instance p1, Lׅ/xf0;

    .line 17
    .line 18
    const/16 v0, 0x10

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-direct {p1, v0, v1}, Lׅ/xf0;-><init>(II)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lׅ/xu0;->X:Lׅ/xf0;

    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance p1, Ljava/lang/Object;

    .line 31
    .line 32
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lׅ/xu0;->A:Ljava/lang/Object;

    .line 36
    .line 37
    new-instance p1, Lׅ/xf0;

    .line 38
    .line 39
    const/16 v0, 0x10

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    invoke-direct {p1, v0, v1}, Lׅ/xf0;-><init>(II)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Lׅ/xu0;->X:Lׅ/xf0;

    .line 46
    .line 47
    return-void

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method private final В(I)Lcom/maxmpz/widget/MsgBus;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/xu0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lׅ/xu0;->X:Lׅ/xf0;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    new-instance v1, Lׅ/uu0;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, p1, v2}, Lׅ/uu0;-><init>(II)V

    .line 18
    .line 19
    .line 20
    iget-object v2, p0, Lׅ/xu0;->X:Lׅ/xf0;

    .line 21
    .line 22
    invoke-virtual {v2, p1, v1}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lcom/maxmpz/widget/MsgBus;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    :goto_0
    monitor-exit v0

    .line 32
    return-object v1

    .line 33
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    throw p1
.end method


# virtual methods
.method public final getMsgBus(I)Lcom/maxmpz/widget/MsgBus;
    .locals 3

    .line 1
    iget v0, p0, Lׅ/xu0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/xu0;->A:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lׅ/xu0;->X:Lׅ/xf0;

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Lׅ/xf0;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    new-instance v1, Lׅ/uu0;

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-direct {v1, p1, v2}, Lׅ/uu0;-><init>(II)V

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, Lׅ/xu0;->X:Lׅ/xf0;

    .line 26
    .line 27
    invoke-virtual {v2, p1, v1}, Lׅ/xf0;->A(ILjava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lcom/maxmpz/widget/MsgBus;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    :goto_0
    monitor-exit v0

    .line 37
    return-object v1

    .line 38
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    throw p1

    .line 40
    :pswitch_0
    invoke-direct {p0, p1}, Lׅ/xu0;->В(I)Lcom/maxmpz/widget/MsgBus;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
