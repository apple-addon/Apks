.class public final Lׅ/en2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:Lׅ/en2;


# instance fields
.field public final B:Ljava/util/concurrent/Executor;

.field public А:Lׅ/en2;

.field public final В:Ljava/lang/Runnable;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/en2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, v1}, Lׅ/en2;-><init>(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/en2;->A:Lׅ/en2;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/en2;->В:Ljava/lang/Runnable;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/en2;->B:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    return-void
.end method
