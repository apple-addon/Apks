.class public final Lׅ/hj2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:Lׅ/hj2;

.field public static final А:Lׅ/hj2;


# instance fields
.field public final B:Ljava/lang/Throwable;

.field public final В:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-boolean v0, Lׅ/rj2;->K:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sput-object v1, Lׅ/hj2;->A:Lׅ/hj2;

    .line 7
    .line 8
    sput-object v1, Lׅ/hj2;->А:Lׅ/hj2;

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance v0, Lׅ/hj2;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-direct {v0, v1, v2}, Lׅ/hj2;-><init>(Ljava/lang/Throwable;Z)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lׅ/hj2;->A:Lׅ/hj2;

    .line 18
    .line 19
    new-instance v0, Lׅ/hj2;

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-direct {v0, v1, v2}, Lׅ/hj2;-><init>(Ljava/lang/Throwable;Z)V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lׅ/hj2;->А:Lׅ/hj2;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>(Ljava/lang/Throwable;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p2, p0, Lׅ/hj2;->В:Z

    .line 5
    .line 6
    iput-object p1, p0, Lׅ/hj2;->B:Ljava/lang/Throwable;

    .line 7
    .line 8
    return-void
.end method
