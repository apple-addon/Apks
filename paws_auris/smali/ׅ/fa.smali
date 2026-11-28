.class public final Lׅ/fa;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/dz0;


# static fields
.field public static final A:Lׅ/g50;

.field public static final B:Lׅ/g50;

.field public static final X:Lׅ/g50;

.field public static final x:Lׅ/g50;

.field public static final А:Lׅ/g50;

.field public static final В:Lׅ/fa;

.field public static final Х:Lׅ/g50;

.field public static final х:Lׅ/g50;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/fa;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/fa;->В:Lׅ/fa;

    .line 7
    .line 8
    const-string v0, "requestTimeMs"

    .line 9
    .line 10
    invoke-static {v0}, Lׅ/g50;->В(Ljava/lang/String;)Lׅ/g50;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lׅ/fa;->B:Lׅ/g50;

    .line 15
    .line 16
    const-string v0, "requestUptimeMs"

    .line 17
    .line 18
    invoke-static {v0}, Lׅ/g50;->В(Ljava/lang/String;)Lׅ/g50;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lׅ/fa;->А:Lׅ/g50;

    .line 23
    .line 24
    const-string v0, "clientInfo"

    .line 25
    .line 26
    invoke-static {v0}, Lׅ/g50;->В(Ljava/lang/String;)Lׅ/g50;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lׅ/fa;->A:Lׅ/g50;

    .line 31
    .line 32
    const-string v0, "logSource"

    .line 33
    .line 34
    invoke-static {v0}, Lׅ/g50;->В(Ljava/lang/String;)Lׅ/g50;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, Lׅ/fa;->х:Lׅ/g50;

    .line 39
    .line 40
    const-string v0, "logSourceName"

    .line 41
    .line 42
    invoke-static {v0}, Lׅ/g50;->В(Ljava/lang/String;)Lׅ/g50;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, Lׅ/fa;->Х:Lׅ/g50;

    .line 47
    .line 48
    const-string v0, "logEvent"

    .line 49
    .line 50
    invoke-static {v0}, Lׅ/g50;->В(Ljava/lang/String;)Lׅ/g50;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sput-object v0, Lׅ/fa;->X:Lׅ/g50;

    .line 55
    .line 56
    const-string v0, "qosTier"

    .line 57
    .line 58
    invoke-static {v0}, Lׅ/g50;->В(Ljava/lang/String;)Lׅ/g50;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sput-object v0, Lׅ/fa;->x:Lׅ/g50;

    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public final В(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Lׅ/pn0;

    .line 2
    .line 3
    check-cast p2, Lׅ/ez0;

    .line 4
    .line 5
    check-cast p1, Lׅ/ib;

    .line 6
    .line 7
    iget-wide v0, p1, Lׅ/ib;->В:J

    .line 8
    .line 9
    sget-object v2, Lׅ/fa;->B:Lׅ/g50;

    .line 10
    .line 11
    invoke-interface {p2, v2, v0, v1}, Lׅ/ez0;->A(Lׅ/g50;J)Lׅ/ez0;

    .line 12
    .line 13
    .line 14
    sget-object v0, Lׅ/fa;->А:Lׅ/g50;

    .line 15
    .line 16
    iget-wide v1, p1, Lׅ/ib;->B:J

    .line 17
    .line 18
    invoke-interface {p2, v0, v1, v2}, Lׅ/ez0;->A(Lׅ/g50;J)Lׅ/ez0;

    .line 19
    .line 20
    .line 21
    sget-object v0, Lׅ/fa;->A:Lׅ/g50;

    .line 22
    .line 23
    iget-object v1, p1, Lׅ/ib;->А:Lׅ/cb;

    .line 24
    .line 25
    invoke-interface {p2, v0, v1}, Lׅ/ez0;->В(Lׅ/g50;Ljava/lang/Object;)Lׅ/ez0;

    .line 26
    .line 27
    .line 28
    sget-object v0, Lׅ/fa;->х:Lׅ/g50;

    .line 29
    .line 30
    iget-object v1, p1, Lׅ/ib;->A:Ljava/lang/Integer;

    .line 31
    .line 32
    invoke-interface {p2, v0, v1}, Lׅ/ez0;->В(Lׅ/g50;Ljava/lang/Object;)Lׅ/ez0;

    .line 33
    .line 34
    .line 35
    sget-object v0, Lׅ/fa;->Х:Lׅ/g50;

    .line 36
    .line 37
    iget-object v1, p1, Lׅ/ib;->х:Ljava/lang/String;

    .line 38
    .line 39
    invoke-interface {p2, v0, v1}, Lׅ/ez0;->В(Lׅ/g50;Ljava/lang/Object;)Lׅ/ez0;

    .line 40
    .line 41
    .line 42
    sget-object v0, Lׅ/fa;->X:Lׅ/g50;

    .line 43
    .line 44
    iget-object p1, p1, Lׅ/ib;->Х:Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-interface {p2, v0, p1}, Lׅ/ez0;->В(Lׅ/g50;Ljava/lang/Object;)Lׅ/ez0;

    .line 47
    .line 48
    .line 49
    sget-object p1, Lׅ/fa;->x:Lׅ/g50;

    .line 50
    .line 51
    sget-object v0, Lׅ/ga1;->B:Lׅ/ga1;

    .line 52
    .line 53
    invoke-interface {p2, p1, v0}, Lׅ/ez0;->В(Lׅ/g50;Ljava/lang/Object;)Lׅ/ez0;

    .line 54
    .line 55
    .line 56
    return-void
.end method
