.class public abstract LN8/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN8/c$e;,
        LN8/c$g;,
        LN8/c$h;,
        LN8/c$f;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Params:",
        "Ljava/lang/Object;",
        "Progress:",
        "Ljava/lang/Object;",
        "Result:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public volatile a:I

.field public final b:LN8/c$h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LN8/c$h<",
            "TParams;TResult;>;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/concurrent/FutureTask;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/FutureTask<",
            "TResult;>;"
        }
    .end annotation
.end field

.field public d:Landroid/os/Handler;

.field public e:I

.field public f:[Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[TParams;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget v0, LN8/c$f;->a:I

    .line 5
    .line 6
    iput v0, p0, LN8/c;->a:I

    .line 7
    .line 8
    const/4 v0, 0x5

    .line 9
    iput v0, p0, LN8/c;->e:I

    .line 10
    .line 11
    new-instance v0, LN8/c$a;

    .line 12
    .line 13
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, p0, v1}, LN8/c$a;-><init>(LN8/c;Landroid/os/Looper;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LN8/c;->d:Landroid/os/Handler;

    .line 21
    .line 22
    new-instance v0, LN8/c$b;

    .line 23
    .line 24
    invoke-direct {v0, p0}, LN8/c$b;-><init>(LN8/c;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, LN8/c;->b:LN8/c$h;

    .line 28
    .line 29
    new-instance v1, LN8/c$c;

    .line 30
    .line 31
    invoke-direct {v1, p0, v0}, LN8/c$c;-><init>(LN8/c;LN8/c$h;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, LN8/c;->c:Ljava/util/concurrent/FutureTask;

    .line 35
    .line 36
    return-void
.end method

.method public static synthetic a(LN8/c;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LN8/c;->c(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget p1, LN8/c$f;->c:I

    .line 5
    .line 6
    iput p1, p0, LN8/c;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public varargs abstract b()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TResult;"
        }
    .end annotation
.end method

.method public c(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TResult;)V"
        }
    .end annotation

    .line 1
    return-void
.end method
