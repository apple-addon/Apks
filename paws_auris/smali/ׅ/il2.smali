.class public final Lׅ/il2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:Lׅ/il2;

.field public static final А:Lׅ/il2;


# instance fields
.field public final В:Ljava/lang/Throwable;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-boolean v0, Lׅ/nq2;->x:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sput-object v1, Lׅ/il2;->А:Lׅ/il2;

    .line 7
    .line 8
    sput-object v1, Lׅ/il2;->B:Lׅ/il2;

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance v0, Lׅ/il2;

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lׅ/il2;-><init>(Ljava/util/concurrent/CancellationException;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lׅ/il2;->А:Lׅ/il2;

    .line 17
    .line 18
    new-instance v0, Lׅ/il2;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lׅ/il2;-><init>(Ljava/util/concurrent/CancellationException;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lׅ/il2;->B:Lׅ/il2;

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/CancellationException;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/il2;->В:Ljava/lang/Throwable;

    .line 5
    .line 6
    return-void
.end method
