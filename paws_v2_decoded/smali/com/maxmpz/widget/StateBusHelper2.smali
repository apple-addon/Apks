.class public final Lcom/maxmpz/widget/StateBusHelper2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final INSTANCE:Lcom/maxmpz/widget/StateBusHelper2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/widget/StateBusHelper2;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/maxmpz/widget/StateBusHelper2;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/widget/StateBusHelper2;->INSTANCE:Lcom/maxmpz/widget/StateBusHelper2;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;
    .locals 0

    .line 1
    sget-object p0, Lׅ/ax1;->В:Lׅ/ex1;

    .line 2
    .line 3
    iget-object p0, p0, Lׅ/ex1;->y:Lׅ/bx1;

    .line 4
    .line 5
    check-cast p0, Lׅ/dx1;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lׅ/dx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final fromContextMainThOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;
    .locals 0

    .line 1
    sget-object p0, Lׅ/ax1;->В:Lׅ/ex1;

    .line 2
    .line 3
    iget-object p0, p0, Lׅ/ex1;->y:Lׅ/bx1;

    .line 4
    .line 5
    check-cast p0, Lׅ/dx1;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lׅ/dx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;
    .locals 4

    .line 1
    invoke-static {p0, p1}, Lcom/maxmpz/widget/StateBusHelper2;->fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v1, Ljava/lang/AssertionError;

    .line 13
    .line 14
    invoke-static {p0, p1}, Lׅ/h0;->O(Landroid/content/Context;I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    new-instance v2, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v3, "bus="

    .line 21
    .line 22
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v0, " busId="

    .line 29
    .line 30
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p1, " context="

    .line 37
    .line 38
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-direct {v1, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    throw v1
.end method

.method public static final fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;
    .locals 0

    .line 1
    sget-object p0, Lׅ/ax1;->В:Lׅ/ex1;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lׅ/ex1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final fromContext(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;
    .locals 0

    .line 1
    sget-object p1, Lׅ/ax1;->В:Lׅ/ex1;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lׅ/ex1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;
    .locals 0

    .line 1
    sget-object p1, Lׅ/ax1;->В:Lׅ/ex1;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lׅ/ex1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
