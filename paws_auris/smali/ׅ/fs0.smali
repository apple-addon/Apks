.class public abstract Lׅ/fs0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Lׅ/w90;

.field public final B:Lׅ/yf0;

.field public X:Lׅ/gs0;

.field public x:Z

.field public final А:Lׅ/x8;

.field public final В:Landroid/content/Context;

.field public Х:Z

.field public х:Lׅ/zr0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/yf0;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/x8;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lׅ/x8;-><init>(Lׅ/fs0;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/fs0;->А:Lׅ/x8;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iput-object p1, p0, Lׅ/fs0;->В:Landroid/content/Context;

    .line 14
    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    new-instance p2, Lׅ/yf0;

    .line 18
    .line 19
    new-instance v0, Landroid/content/ComponentName;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-direct {v0, p1, v1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 26
    .line 27
    .line 28
    const/16 p1, 0xe

    .line 29
    .line 30
    invoke-direct {p2, p1, v0}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iput-object p2, p0, Lׅ/fs0;->B:Lׅ/yf0;

    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    iput-object p2, p0, Lׅ/fs0;->B:Lׅ/yf0;

    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 40
    .line 41
    const-string p2, "context must not be null"

    .line 42
    .line 43
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1
.end method


# virtual methods
.method public A(Ljava/lang/String;Lׅ/es0;)Lׅ/ds0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/fs0;->B(Ljava/lang/String;)Lׅ/ds0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public B(Ljava/lang/String;)Lׅ/ds0;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 6
    .line 7
    const-string v0, "routeId cannot be null"

    .line 8
    .line 9
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    throw p1
.end method

.method public final X(Lׅ/zr0;)V
    .locals 1

    .line 1
    invoke-static {}, Lׅ/os0;->B()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/fs0;->х:Lׅ/zr0;

    .line 5
    .line 6
    invoke-static {v0, p1}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iput-object p1, p0, Lׅ/fs0;->х:Lׅ/zr0;

    .line 14
    .line 15
    iget-boolean p1, p0, Lׅ/fs0;->Х:Z

    .line 16
    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    iput-boolean p1, p0, Lׅ/fs0;->Х:Z

    .line 21
    .line 22
    iget-object p1, p0, Lׅ/fs0;->А:Lׅ/x8;

    .line 23
    .line 24
    const/4 v0, 0x2

    .line 25
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method public А(Ljava/lang/String;Ljava/lang/String;)Lׅ/ds0;
    .locals 0

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p2, Lׅ/es0;->B:Lׅ/es0;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lׅ/fs0;->A(Ljava/lang/String;Lׅ/es0;)Lׅ/ds0;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    const-string p2, "routeGroupId cannot be null"

    .line 15
    .line 16
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    const-string p2, "routeId cannot be null"

    .line 23
    .line 24
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1
.end method

.method public В(Ljava/lang/String;Lׅ/es0;)Lׅ/cs0;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 6
    .line 7
    const-string p2, "initialMemberRouteId cannot be null."

    .line 8
    .line 9
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    throw p1
.end method

.method public final Х(Lׅ/gs0;)V
    .locals 1

    .line 1
    invoke-static {}, Lׅ/os0;->B()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/fs0;->X:Lׅ/gs0;

    .line 5
    .line 6
    if-eq v0, p1, :cond_0

    .line 7
    .line 8
    iput-object p1, p0, Lׅ/fs0;->X:Lׅ/gs0;

    .line 9
    .line 10
    iget-boolean p1, p0, Lׅ/fs0;->x:Z

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, Lׅ/fs0;->x:Z

    .line 16
    .line 17
    iget-object v0, p0, Lׅ/fs0;->А:Lׅ/x8;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public abstract х(Lׅ/zr0;)V
.end method
