.class public Landroidx/emoji2/text/m;
.super Landroidx/emoji2/text/g$d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/emoji2/text/m$c;,
        Landroidx/emoji2/text/m$b;,
        Landroidx/emoji2/text/m$d;,
        Landroidx/emoji2/text/m$a;
    }
.end annotation


# static fields
.field public static final k:Landroidx/emoji2/text/m$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroidx/emoji2/text/m$b;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/emoji2/text/m$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Landroidx/emoji2/text/m;->k:Landroidx/emoji2/text/m$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LZ/g;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # LZ/g;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    new-instance v0, Landroidx/emoji2/text/m$c;

    sget-object v1, Landroidx/emoji2/text/m;->k:Landroidx/emoji2/text/m$b;

    invoke-direct {v0, p1, p2, v1}, Landroidx/emoji2/text/m$c;-><init>(Landroid/content/Context;LZ/g;Landroidx/emoji2/text/m$b;)V

    invoke-direct {p0, v0}, Landroidx/emoji2/text/g$d;-><init>(Landroidx/emoji2/text/g$j;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LZ/g;Landroidx/emoji2/text/m$b;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # LZ/g;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Landroidx/emoji2/text/m$b;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->a:Lf/c0$a;
        }
    .end annotation

    .line 2
    new-instance v0, Landroidx/emoji2/text/m$c;

    invoke-direct {v0, p1, p2, p3}, Landroidx/emoji2/text/m$c;-><init>(Landroid/content/Context;LZ/g;Landroidx/emoji2/text/m$b;)V

    invoke-direct {p0, v0}, Landroidx/emoji2/text/g$d;-><init>(Landroidx/emoji2/text/g$j;)V

    return-void
.end method


# virtual methods
.method public l(Landroid/os/Handler;)Landroidx/emoji2/text/m;
    .locals 0
    .param p1    # Landroid/os/Handler;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-object p0

    .line 4
    :cond_0
    invoke-static {p1}, Landroidx/emoji2/text/d;->b(Landroid/os/Handler;)Ljava/util/concurrent/Executor;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0, p1}, Landroidx/emoji2/text/m;->m(Ljava/util/concurrent/Executor;)Landroidx/emoji2/text/m;

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public m(Ljava/util/concurrent/Executor;)Landroidx/emoji2/text/m;
    .locals 1
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/emoji2/text/g$d;->a()Landroidx/emoji2/text/g$j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/emoji2/text/m$c;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroidx/emoji2/text/m$c;->g(Ljava/util/concurrent/Executor;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public n(Landroidx/emoji2/text/m$d;)Landroidx/emoji2/text/m;
    .locals 1
    .param p1    # Landroidx/emoji2/text/m$d;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/emoji2/text/g$d;->a()Landroidx/emoji2/text/g$j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/emoji2/text/m$c;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroidx/emoji2/text/m$c;->h(Landroidx/emoji2/text/m$d;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method
