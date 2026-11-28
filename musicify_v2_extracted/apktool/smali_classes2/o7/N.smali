.class public final Lo7/N;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lu3/a;

.field public final b:Landroid/os/Handler;

.field public c:LQj/o0;

.field public d:J

.field public e:Ljava/lang/String;

.field public final f:Lo7/K;


# direct methods
.method public constructor <init>(Lu3/a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/N;->a:Lu3/a;

    .line 5
    .line 6
    new-instance p1, Landroid/os/Handler;

    .line 7
    .line 8
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lo7/N;->b:Landroid/os/Handler;

    .line 16
    .line 17
    new-instance p1, Lo7/K;

    .line 18
    .line 19
    invoke-direct {p1, p0}, Lo7/K;-><init>(Lo7/N;)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lo7/N;->f:Lo7/K;

    .line 23
    .line 24
    return-void
.end method
