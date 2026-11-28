.class public final Lׅ/tw2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final C:Ljava/lang/String;

.field public static final o:Lׅ/sn0;

.field public static С:J


# instance fields
.field public final A:Ljava/util/List;

.field public final B:Ljava/util/List;

.field public H:Ljava/lang/String;

.field public K:Ljava/lang/String;

.field public O:I

.field public P:Ljava/lang/String;

.field public final X:Ljava/lang/String;

.field public p:Ljava/lang/String;

.field public final x:J

.field public final y:J

.field public final А:Ljava/util/List;

.field public final В:Lׅ/ln2;

.field public К:Ljava/lang/String;

.field public Н:Lׅ/i42;

.field public О:Ljava/lang/String;

.field public Р:Ljava/lang/String;

.field public final Х:Lׅ/qn2;

.field public о:I

.field public р:Ljava/lang/String;

.field public у:Lׅ/wj;

.field public final х:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/sn0;

    .line 2
    .line 3
    const-string v1, "SessionFlowSummary"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/sn0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/tw2;->o:Lׅ/sn0;

    .line 10
    .line 11
    const-string v0, "22.1.0"

    .line 12
    .line 13
    sput-object v0, Lׅ/tw2;->C:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    sput-wide v0, Lׅ/tw2;->С:J

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Lׅ/qn2;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/rc0;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v1, Lׅ/ln2;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Lׅ/ln2;-><init>(Lׅ/rc0;)V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lׅ/tw2;->В:Lׅ/ln2;

    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Lj$/util/DesugarCollections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lׅ/tw2;->B:Ljava/util/List;

    .line 26
    .line 27
    new-instance v0, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, Lj$/util/DesugarCollections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Lׅ/tw2;->А:Ljava/util/List;

    .line 37
    .line 38
    new-instance v0, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-static {v0}, Lj$/util/DesugarCollections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lׅ/tw2;->A:Ljava/util/List;

    .line 48
    .line 49
    new-instance v0, Ljava/util/HashMap;

    .line 50
    .line 51
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-static {v0}, Lj$/util/DesugarCollections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p0, Lׅ/tw2;->х:Ljava/util/Map;

    .line 59
    .line 60
    const/4 v0, 0x0

    .line 61
    iput v0, p0, Lׅ/tw2;->O:I

    .line 62
    .line 63
    iput-object p1, p0, Lׅ/tw2;->Х:Lׅ/qn2;

    .line 64
    .line 65
    iput-object p2, p0, Lׅ/tw2;->X:Ljava/lang/String;

    .line 66
    .line 67
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 68
    .line 69
    .line 70
    move-result-wide p1

    .line 71
    iput-wide p1, p0, Lׅ/tw2;->x:J

    .line 72
    .line 73
    sget-wide p1, Lׅ/tw2;->С:J

    .line 74
    .line 75
    const-wide/16 v0, 0x1

    .line 76
    .line 77
    add-long/2addr v0, p1

    .line 78
    sput-wide v0, Lׅ/tw2;->С:J

    .line 79
    .line 80
    iput-wide p1, p0, Lׅ/tw2;->y:J

    .line 81
    .line 82
    return-void
.end method


# virtual methods
.method public final B(I)V
    .locals 4

    .line 1
    add-int/lit8 v0, p1, -0x1

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lׅ/tw2;->х:Ljava/util/Map;

    .line 8
    .line 9
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Lׅ/qe2;

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    new-instance v2, Lׅ/k30;

    .line 18
    .line 19
    invoke-direct {v2, p1}, Lׅ/k30;-><init>(I)V

    .line 20
    .line 21
    .line 22
    new-instance p1, Lׅ/qe2;

    .line 23
    .line 24
    invoke-direct {p1, v2}, Lׅ/qe2;-><init>(Lׅ/k30;)V

    .line 25
    .line 26
    .line 27
    iget-wide v2, p0, Lׅ/tw2;->x:J

    .line 28
    .line 29
    iput-wide v2, p1, Lׅ/qe2;->А:J

    .line 30
    .line 31
    invoke-interface {v1, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iget-object p1, v2, Lׅ/qe2;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 38
    .line 39
    .line 40
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 41
    .line 42
    .line 43
    move-result-wide v0

    .line 44
    iput-wide v0, v2, Lׅ/qe2;->B:J

    .line 45
    .line 46
    return-void
.end method

.method public final В(Lׅ/wj;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-virtual {p0, p1}, Lׅ/tw2;->B(I)V

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {}, Lׅ/uh;->у()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p1, Lׅ/wj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    const/4 p1, 0x3

    .line 16
    invoke-virtual {p0, p1}, Lׅ/tw2;->B(I)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object v1, v0, Lcom/google/android/gms/cast/CastDevice;->О:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p1, p0, Lׅ/tw2;->у:Lׅ/wj;

    .line 23
    .line 24
    iget-object v2, p0, Lׅ/tw2;->K:Ljava/lang/String;

    .line 25
    .line 26
    if-nez v2, :cond_3

    .line 27
    .line 28
    iput-object v1, p0, Lׅ/tw2;->K:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v1, v0, Lcom/google/android/gms/cast/CastDevice;->y:Ljava/lang/String;

    .line 31
    .line 32
    iput-object v1, p0, Lׅ/tw2;->H:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/google/android/gms/cast/CastDevice;->K()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    iput v1, p0, Lׅ/tw2;->O:I

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/google/android/gms/cast/CastDevice;->Н()Lcom/google/android/gms/cast/internal/zzaa;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    iget-object v1, v0, Lcom/google/android/gms/cast/internal/zzaa;->x:Ljava/lang/String;

    .line 47
    .line 48
    iput-object v1, p0, Lׅ/tw2;->Р:Ljava/lang/String;

    .line 49
    .line 50
    iget-object v1, v0, Lcom/google/android/gms/cast/internal/zzaa;->y:Ljava/lang/String;

    .line 51
    .line 52
    iput-object v1, p0, Lׅ/tw2;->P:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v1, v0, Lcom/google/android/gms/cast/internal/zzaa;->K:Ljava/lang/String;

    .line 55
    .line 56
    iput-object v1, p0, Lׅ/tw2;->р:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v1, v0, Lcom/google/android/gms/cast/internal/zzaa;->H:Ljava/lang/String;

    .line 59
    .line 60
    iput-object v1, p0, Lׅ/tw2;->p:Ljava/lang/String;

    .line 61
    .line 62
    iget-object v0, v0, Lcom/google/android/gms/cast/internal/zzaa;->Р:Ljava/lang/String;

    .line 63
    .line 64
    iput-object v0, p0, Lׅ/tw2;->О:Ljava/lang/String;

    .line 65
    .line 66
    :cond_2
    invoke-virtual {p1}, Lׅ/mp1;->А()I

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_3
    invoke-static {v2, v1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_4

    .line 75
    .line 76
    const/4 p1, 0x5

    .line 77
    invoke-virtual {p0, p1}, Lׅ/tw2;->B(I)V

    .line 78
    .line 79
    .line 80
    :cond_4
    return-void
.end method
