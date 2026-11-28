.class public final Lcom/maxmpz/widget/StateBusHelper;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final INSTANCE:Lcom/maxmpz/widget/StateBusHelper;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/widget/StateBusHelper;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/maxmpz/widget/StateBusHelper;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/widget/StateBusHelper;->INSTANCE:Lcom/maxmpz/widget/StateBusHelper;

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

.method public static final fromContext(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;
    .locals 1

    .line 1
    const-class v0, Lׅ/bx1;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->P(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lׅ/bx1;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lׅ/bx1;->Н:Lׅ/sw0;

    .line 12
    .line 13
    if-eq p0, v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0, p1}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public static final fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;
    .locals 1

    .line 1
    const-class v0, Lׅ/bx1;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->P(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lׅ/bx1;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lׅ/bx1;->Н:Lׅ/sw0;

    .line 12
    .line 13
    if-eq p0, v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0, p1}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return-object p0
.end method

.method public static final fromContextMainThOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;
    .locals 1

    .line 1
    const-class v0, Lׅ/bx1;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->P(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lׅ/bx1;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lׅ/bx1;->Н:Lׅ/sw0;

    .line 12
    .line 13
    if-eq p0, v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0, p1}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    sget-object p0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 25
    .line 26
    return-object p0
.end method

.method public static final fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;
    .locals 4

    .line 1
    invoke-static {p0, p1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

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

.method public static final fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;
    .locals 1

    .line 1
    const-class v0, Lׅ/bx1;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->P(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lׅ/bx1;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lׅ/bx1;->Н:Lׅ/sw0;

    .line 12
    .line 13
    if-eq p0, v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0, p1}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 21
    .line 22
    return-object p0
.end method

.method public static final fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;
    .locals 1

    .line 1
    invoke-static {p0, p1}, Lcom/maxmpz/widget/StateBusHelper;->fromContext(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 8
    .line 9
    if-eq p1, v0, :cond_0

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 13
    .line 14
    invoke-direct {p1, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    throw p1
.end method
