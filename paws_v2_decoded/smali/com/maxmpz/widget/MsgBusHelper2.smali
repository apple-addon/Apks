.class public final Lcom/maxmpz/widget/MsgBusHelper2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final INSTANCE:Lcom/maxmpz/widget/MsgBusHelper2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/widget/MsgBusHelper2;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/maxmpz/widget/MsgBusHelper2;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/widget/MsgBusHelper2;->INSTANCE:Lcom/maxmpz/widget/MsgBusHelper2;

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

.method public static final fromContext(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;
    .locals 0

    .line 1
    sget-object p0, Lׅ/vu0;->В:Lׅ/xu0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lׅ/xu0;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;
    .locals 1

    .line 1
    sget-object p0, Lׅ/vu0;->В:Lׅ/xu0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lׅ/xu0;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 8
    .line 9
    if-ne p0, v0, :cond_0

    .line 10
    .line 11
    const-string p0, "busId="

    .line 12
    .line 13
    invoke-static {p1, p0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string p1, "MsgBusHelper2"

    .line 18
    .line 19
    invoke-static {p1, p0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    return-object p0
.end method

.method public static final fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;
    .locals 3

    .line 1
    sget-object v0, Lׅ/vu0;->В:Lׅ/xu0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/xu0;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 8
    .line 9
    if-eq p1, v0, :cond_0

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v2, "bus="

    .line 17
    .line 18
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p1, " context="

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-direct {v0, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    throw v0
.end method


# virtual methods
.method public final subscribe(Landroid/content/Context;ILcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper2;->fromContext(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p3}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    :cond_0
    return-object p1
.end method
