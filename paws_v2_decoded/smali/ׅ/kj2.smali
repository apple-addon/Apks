.class public final Lׅ/kj2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:Lׅ/kj2;

.field public static final А:Lׅ/kj2;


# instance fields
.field public final В:Ljava/lang/Throwable;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lׅ/kj2;

    .line 2
    .line 3
    new-instance v1, Lׅ/jj2;

    .line 4
    .line 5
    const-string v2, "Failure occurred while trying to finish a future."

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v1, v2, v3}, Lׅ/jj2;-><init>(Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    invoke-direct {v0, v1}, Lׅ/kj2;-><init>(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lׅ/kj2;->B:Lׅ/kj2;

    .line 15
    .line 16
    new-instance v0, Lׅ/kj2;

    .line 17
    .line 18
    new-instance v1, Lׅ/jj2;

    .line 19
    .line 20
    const-string v2, "Failure.exception is unexpectedly null."

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    invoke-direct {v1, v2, v3}, Lׅ/jj2;-><init>(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v0, v1}, Lׅ/kj2;-><init>(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lׅ/kj2;->А:Lׅ/kj2;

    .line 30
    .line 31
    return-void
.end method

.method public constructor <init>(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lׅ/kj2;->В:Ljava/lang/Throwable;

    .line 8
    .line 9
    return-void
.end method
