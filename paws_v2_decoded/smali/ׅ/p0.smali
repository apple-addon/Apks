.class public final Lׅ/p0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/n0;


# instance fields
.field public final B:Lׅ/ch;


# direct methods
.method public constructor <init>(Lׅ/ch;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/p0;->B:Lׅ/ch;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final А()V
    .locals 0

    .line 1
    return-void
.end method

.method public final В()V
    .locals 0

    .line 1
    return-void
.end method

.method public final х()I
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lׅ/p0;->B:Lׅ/ch;

    .line 2
    .line 3
    invoke-interface {v0}, Lׅ/ch;->Х()Z

    .line 4
    .line 5
    .line 6
    move-result v0
    :try_end_0
    .catch Lׅ/dh; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    return v0

    .line 8
    :catchall_0
    const-string v0, ""

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const-string v2, "AbsVolDetectorViaBT"

    .line 12
    .line 13
    invoke-static {v2, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 14
    .line 15
    .line 16
    const/4 v0, -0x1

    .line 17
    return v0

    .line 18
    :catch_0
    const/4 v0, -0x2

    .line 19
    return v0
.end method
