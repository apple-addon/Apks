.class public final Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final В:Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->В:Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;

    .line 7
    .line 8
    return-void
.end method

.method private final native native_output_get_generic_property(III)I
.end method

.method private final native native_output_get_options(II[B)J
.end method

.method private final native native_output_get_sample_formats(II)I
.end method

.method private final native native_output_get_sample_rates(IIZ)I
.end method

.method private final native native_output_get_supported_devices(I)I
.end method

.method public static final А(II[B)J
    .locals 1

    .line 1
    :try_start_0
    sget-object v0, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->В:Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->native_output_get_options(II[B)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    return-wide p0

    .line 8
    :catchall_0
    move-exception p0

    .line 9
    const-string p1, "OutputInternalHelper"

    .line 10
    .line 11
    const-string p2, ""

    .line 12
    .line 13
    invoke-static {p1, p2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 14
    .line 15
    .line 16
    const-wide/16 p0, 0x0

    .line 17
    .line 18
    return-wide p0
.end method

.method public static final В(I)I
    .locals 2

    .line 1
    :try_start_0
    sget-object v0, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->В:Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->native_output_get_supported_devices(I)I

    .line 4
    .line 5
    .line 6
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    return p0

    .line 8
    :catchall_0
    move-exception p0

    .line 9
    const-string v0, "OutputInternalHelper"

    .line 10
    .line 11
    const-string v1, ""

    .line 12
    .line 13
    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 14
    .line 15
    .line 16
    const/4 p0, -0x1

    .line 17
    return p0
.end method


# virtual methods
.method public final A(II)I
    .locals 1

    .line 1
    :try_start_0
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->native_output_get_sample_formats(II)I

    .line 2
    .line 3
    .line 4
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    return p1

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    const-string p2, "OutputInternalHelper"

    .line 8
    .line 9
    const-string v0, ""

    .line 10
    .line 11
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1
.end method

.method public final B(II)I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->native_output_get_generic_property(III)I

    .line 3
    .line 4
    .line 5
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    return p1

    .line 7
    :catchall_0
    move-exception p1

    .line 8
    const-string p2, "OutputInternalHelper"

    .line 9
    .line 10
    const-string v0, ""

    .line 11
    .line 12
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return p1
.end method

.method public final х(IIZ)I
    .locals 0

    .line 1
    :try_start_0
    invoke-direct {p0, p1, p2, p3}, Lcom/maxmpz/audioplayer/plugin/OutputInternalHelper;->native_output_get_sample_rates(IIZ)I

    .line 2
    .line 3
    .line 4
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    return p1

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    const-string p2, "OutputInternalHelper"

    .line 8
    .line 9
    const-string p3, ""

    .line 10
    .line 11
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1
.end method
