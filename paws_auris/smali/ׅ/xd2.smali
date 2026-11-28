.class public final Lׅ/xd2;
.super Lׅ/fa0;
.source "_"


# static fields
.field public static final K:Lׅ/i7;

.field public static final К:Lׅ/i7;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lׅ/xy;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lׅ/wc2;

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    invoke-direct {v1, v2}, Lׅ/wc2;-><init>(I)V

    .line 10
    .line 11
    .line 12
    new-instance v2, Lׅ/i7;

    .line 13
    .line 14
    const-string v3, "ClientTelemetry.API"

    .line 15
    .line 16
    invoke-direct {v2, v3, v1, v0}, Lׅ/i7;-><init>(Ljava/lang/String;Lׅ/vs;Lׅ/xy;)V

    .line 17
    .line 18
    .line 19
    sput-object v2, Lׅ/xd2;->К:Lׅ/i7;

    .line 20
    .line 21
    new-instance v0, Lׅ/xy;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    new-instance v1, Lׅ/wc2;

    .line 27
    .line 28
    const/4 v2, 0x6

    .line 29
    invoke-direct {v1, v2}, Lׅ/wc2;-><init>(I)V

    .line 30
    .line 31
    .line 32
    new-instance v2, Lׅ/i7;

    .line 33
    .line 34
    const-string v3, "CastApi.API"

    .line 35
    .line 36
    invoke-direct {v2, v3, v1, v0}, Lׅ/i7;-><init>(Ljava/lang/String;Lׅ/vs;Lׅ/xy;)V

    .line 37
    .line 38
    .line 39
    sput-object v2, Lׅ/xd2;->K:Lׅ/i7;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public A([Ljava/lang/String;)Lׅ/kx0;
    .locals 3

    .line 1
    invoke-static {}, Lׅ/wz1;->B()Lׅ/wz1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lׅ/ll2;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v1, p0, p1, v2}, Lׅ/ll2;-><init>(Lׅ/xd2;[Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    iput-object v1, v0, Lׅ/wz1;->A:Ljava/lang/Object;

    .line 12
    .line 13
    new-array p1, v2, [Lcom/google/android/gms/common/Feature;

    .line 14
    .line 15
    sget-object v1, Lׅ/ch2;->B:Lcom/google/android/gms/common/Feature;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    aput-object v1, p1, v2

    .line 19
    .line 20
    iput-object p1, v0, Lׅ/wz1;->В:[Lcom/google/android/gms/common/Feature;

    .line 21
    .line 22
    iput-boolean v2, v0, Lׅ/wz1;->B:Z

    .line 23
    .line 24
    const/16 p1, 0x20e9

    .line 25
    .line 26
    iput p1, v0, Lׅ/wz1;->А:I

    .line 27
    .line 28
    invoke-virtual {v0}, Lׅ/wz1;->В()Lׅ/wz1;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p0, v2, p1}, Lׅ/fa0;->А(ILׅ/wz1;)Lׅ/kx0;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
