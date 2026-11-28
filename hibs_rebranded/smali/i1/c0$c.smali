.class public Li1/c0$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li1/c0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->b:Lf/c0$a;
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;
    .annotation build Lf/O;
    .end annotation
.end field

.field public b:Landroidx/work/d;
    .annotation build Lf/Q;
    .end annotation
.end field

.field public c:Lq1/a;
    .annotation build Lf/O;
    .end annotation
.end field

.field public d:Lu1/c;
    .annotation build Lf/O;
    .end annotation
.end field

.field public e:Landroidx/work/a;
    .annotation build Lf/O;
    .end annotation
.end field

.field public f:Landroidx/work/impl/WorkDatabase;
    .annotation build Lf/O;
    .end annotation
.end field

.field public g:Lr1/w;
    .annotation build Lf/O;
    .end annotation
.end field

.field public final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public i:Landroidx/work/WorkerParameters$a;
    .annotation build Lf/O;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/a;Lu1/c;Lq1/a;Landroidx/work/impl/WorkDatabase;Lr1/w;Ljava/util/List;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroidx/work/a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Lu1/c;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p4    # Lq1/a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p5    # Landroidx/work/impl/WorkDatabase;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p6    # Lr1/w;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p7    # Ljava/util/List;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LambdaLast"
        }
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "context",
            "configuration",
            "workTaskExecutor",
            "foregroundProcessor",
            "database",
            "workSpec",
            "tags"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroidx/work/a;",
            "Lu1/c;",
            "Lq1/a;",
            "Landroidx/work/impl/WorkDatabase;",
            "Lr1/w;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/work/WorkerParameters$a;

    .line 5
    .line 6
    invoke-direct {v0}, Landroidx/work/WorkerParameters$a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Li1/c0$c;->i:Landroidx/work/WorkerParameters$a;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Li1/c0$c;->a:Landroid/content/Context;

    .line 16
    .line 17
    iput-object p3, p0, Li1/c0$c;->d:Lu1/c;

    .line 18
    .line 19
    iput-object p4, p0, Li1/c0$c;->c:Lq1/a;

    .line 20
    .line 21
    iput-object p2, p0, Li1/c0$c;->e:Landroidx/work/a;

    .line 22
    .line 23
    iput-object p5, p0, Li1/c0$c;->f:Landroidx/work/impl/WorkDatabase;

    .line 24
    .line 25
    iput-object p6, p0, Li1/c0$c;->g:Lr1/w;

    .line 26
    .line 27
    iput-object p7, p0, Li1/c0$c;->h:Ljava/util/List;

    .line 28
    .line 29
    return-void
.end method

.method public static synthetic a(Li1/c0$c;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Li1/c0$c;->h:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public b()Li1/c0;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Li1/c0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Li1/c0;-><init>(Li1/c0$c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public c(Landroidx/work/WorkerParameters$a;)Li1/c0$c;
    .locals 0
    .param p1    # Landroidx/work/WorkerParameters$a;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "runtimeExtras"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Li1/c0$c;->i:Landroidx/work/WorkerParameters$a;

    .line 4
    .line 5
    :cond_0
    return-object p0
.end method

.method public d(Landroidx/work/d;)Li1/c0$c;
    .locals 0
    .param p1    # Landroidx/work/d;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "worker"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .annotation build Lf/m0;
    .end annotation

    .line 1
    iput-object p1, p0, Li1/c0$c;->b:Landroidx/work/d;

    .line 2
    .line 3
    return-object p0
.end method
