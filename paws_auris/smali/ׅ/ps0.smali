.class public final Lׅ/ps0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:J

.field public final B:Lׅ/u70;

.field public А:J

.field public final В:Landroid/os/Handler;

.field public х:Z


# direct methods
.method public constructor <init>(Lׅ/u70;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lׅ/ps0;->В:Landroid/os/Handler;

    .line 14
    .line 15
    iput-object p1, p0, Lׅ/ps0;->B:Lׅ/u70;

    .line 16
    .line 17
    return-void
.end method
