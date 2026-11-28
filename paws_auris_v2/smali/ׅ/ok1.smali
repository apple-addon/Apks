.class public final Lׅ/ok1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Z

.field public final B:Landroid/net/Uri;

.field public volatile А:Z

.field public final В:Ljava/lang/Object;

.field public final х:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lׅ/ok1;

    .line 2
    .line 3
    sget-object v1, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 4
    .line 5
    const-string v2, "/"

    .line 6
    .line 7
    const-string v3, ""

    .line 8
    .line 9
    invoke-direct {v0, v2, v3, v1}, Lׅ/ok1;-><init>(Ljava/lang/String;Ljava/lang/Object;Landroid/net/Uri;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/Object;Landroid/net/Uri;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lׅ/ok1;->В:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p3, p0, Lׅ/ok1;->B:Landroid/net/Uri;

    .line 7
    .line 8
    invoke-static {p1}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput-boolean p1, p0, Lׅ/ok1;->A:Z

    .line 13
    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    .line 18
    const/16 v0, 0x1e

    .line 19
    .line 20
    if-lt p2, v0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p2, 0x0

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    const/4 p2, 0x1

    .line 26
    :goto_1
    iput-boolean p2, p0, Lׅ/ok1;->А:Z

    .line 27
    .line 28
    if-eqz p1, :cond_2

    .line 29
    .line 30
    invoke-static {p3}, Lׅ/fk1;->P(Landroid/net/Uri;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-static {p1}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    const/4 p1, 0x0

    .line 43
    :goto_2
    iput-object p1, p0, Lׅ/ok1;->х:Ljava/lang/String;

    .line 44
    .line 45
    return-void
.end method
