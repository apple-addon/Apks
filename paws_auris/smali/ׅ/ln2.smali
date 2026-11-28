.class public final Lׅ/ln2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/in2;


# static fields
.field public static final y:Lׅ/kc0;


# instance fields
.field public final A:Ljava/io/Serializable;

.field public final synthetic B:I

.field public X:Ljava/lang/Object;

.field public volatile x:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/kc0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/ln2;->y:Lׅ/kc0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lׅ/ln2;->B:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lׅ/li2;

    .line 2
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object v0, p0, Lׅ/ln2;->A:Ljava/io/Serializable;

    const-class v0, Lׅ/mu2;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lׅ/ln2;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/ln2;->B:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lׅ/li2;

    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object v0, p0, Lׅ/ln2;->A:Ljava/io/Serializable;

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lׅ/ln2;->X:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/rc0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/ln2;->B:I

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lׅ/li2;

    .line 8
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object v0, p0, Lׅ/ln2;->A:Ljava/io/Serializable;

    iput-object p1, p0, Lׅ/ln2;->x:Ljava/lang/Object;

    return-void
.end method

.method private final B()Ljava/util/logging/Logger;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ln2;->x:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/logging/Logger;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/ln2;->A:Ljava/io/Serializable;

    .line 9
    .line 10
    check-cast v0, Lׅ/li2;

    .line 11
    .line 12
    monitor-enter v0

    .line 13
    :try_start_0
    iget-object v1, p0, Lׅ/ln2;->x:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Ljava/util/logging/Logger;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    monitor-exit v0

    .line 20
    return-object v1

    .line 21
    :catchall_0
    move-exception v1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-object v1, p0, Lׅ/ln2;->X:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v1, Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v1}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, p0, Lׅ/ln2;->x:Ljava/lang/Object;

    .line 32
    .line 33
    monitor-exit v0

    .line 34
    return-object v1

    .line 35
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    throw v1
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget v0, p0, Lׅ/ln2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    iget-object v0, p0, Lׅ/ln2;->x:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/in2;

    .line 14
    .line 15
    sget-object v1, Lׅ/ln2;->y:Lׅ/kc0;

    .line 16
    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lׅ/ln2;->X:Ljava/lang/Object;

    .line 20
    .line 21
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "<supplier that returned "

    .line 26
    .line 27
    const-string v2, ">"

    .line 28
    .line 29
    invoke-static {v1, v0, v2}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :cond_0
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-string v1, "Suppliers.memoize("

    .line 38
    .line 39
    const-string v2, ")"

    .line 40
    .line 41
    invoke-static {v1, v0, v2}, Lׅ/fw1;->С(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    return-object v0

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public zza()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ln2;->x:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/in2;

    .line 4
    .line 5
    sget-object v1, Lׅ/ln2;->y:Lׅ/kc0;

    .line 6
    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/ln2;->A:Ljava/io/Serializable;

    .line 10
    .line 11
    check-cast v0, Lׅ/li2;

    .line 12
    .line 13
    monitor-enter v0

    .line 14
    :try_start_0
    iget-object v2, p0, Lׅ/ln2;->x:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Lׅ/in2;

    .line 17
    .line 18
    if-eq v2, v1, :cond_0

    .line 19
    .line 20
    iget-object v2, p0, Lׅ/ln2;->x:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v2, Lׅ/in2;

    .line 23
    .line 24
    invoke-interface {v2}, Lׅ/in2;->zza()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iput-object v2, p0, Lׅ/ln2;->X:Ljava/lang/Object;

    .line 29
    .line 30
    iput-object v1, p0, Lׅ/ln2;->x:Ljava/lang/Object;

    .line 31
    .line 32
    monitor-exit v0

    .line 33
    return-object v2

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    monitor-exit v0

    .line 37
    goto :goto_1

    .line 38
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    throw v1

    .line 40
    :cond_1
    :goto_1
    iget-object v0, p0, Lׅ/ln2;->X:Ljava/lang/Object;

    .line 41
    .line 42
    return-object v0
.end method

.method public В()Ljava/util/logging/Logger;
    .locals 2

    .line 1
    iget v0, p0, Lׅ/ln2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/ln2;->x:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/util/logging/Logger;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    iget-object v0, p0, Lׅ/ln2;->A:Ljava/io/Serializable;

    .line 14
    .line 15
    check-cast v0, Lׅ/li2;

    .line 16
    .line 17
    monitor-enter v0

    .line 18
    :try_start_0
    iget-object v1, p0, Lׅ/ln2;->x:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Ljava/util/logging/Logger;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    monitor-exit v0

    .line 25
    :goto_0
    move-object v0, v1

    .line 26
    goto :goto_1

    .line 27
    :catchall_0
    move-exception v1

    .line 28
    goto :goto_2

    .line 29
    :cond_1
    iget-object v1, p0, Lׅ/ln2;->X:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v1, Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v1}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object v1, p0, Lׅ/ln2;->x:Ljava/lang/Object;

    .line 38
    .line 39
    monitor-exit v0

    .line 40
    goto :goto_0

    .line 41
    :goto_1
    return-object v0

    .line 42
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    throw v1

    .line 44
    :pswitch_0
    invoke-direct {p0}, Lׅ/ln2;->B()Ljava/util/logging/Logger;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    return-object v0

    .line 49
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
