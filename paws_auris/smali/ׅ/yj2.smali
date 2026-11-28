.class public final Lׅ/yj2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:Lׅ/yj2;


# instance fields
.field public final B:Ljava/util/concurrent/Executor;

.field public А:Lׅ/yj2;

.field public final В:Ljava/lang/Runnable;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/yj2;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/yj2;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/yj2;->A:Lׅ/yj2;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lׅ/yj2;->В:Ljava/lang/Runnable;

    iput-object v0, p0, Lׅ/yj2;->B:Ljava/util/concurrent/Executor;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/yj2;->В:Ljava/lang/Runnable;

    iput-object p2, p0, Lׅ/yj2;->B:Ljava/util/concurrent/Executor;

    return-void
.end method
