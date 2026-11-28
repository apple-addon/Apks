.class public final LMd/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LMd/e;


# static fields
.field public static final f:Ljava/util/logging/Logger;


# instance fields
.field public final a:LNd/q;

.field public final b:Ljava/util/concurrent/Executor;

.field public final c:LId/e;

.field public final d:LOd/d;

.field public final e:LPd/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LHd/y;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, LMd/c;->f:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;LId/e;LNd/q;LOd/d;LPd/b;)V
    .locals 0
    .annotation runtime Ljavax/inject/Inject;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMd/c;->b:Ljava/util/concurrent/Executor;

    .line 5
    .line 6
    iput-object p2, p0, LMd/c;->c:LId/e;

    .line 7
    .line 8
    iput-object p3, p0, LMd/c;->a:LNd/q;

    .line 9
    .line 10
    iput-object p4, p0, LMd/c;->d:LOd/d;

    .line 11
    .line 12
    iput-object p5, p0, LMd/c;->e:LPd/b;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(LHd/l;LHd/j;LEd/j;)V
    .locals 1

    .line 1
    new-instance v0, LMd/a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p3, p2}, LMd/a;-><init>(LMd/c;LHd/l;LEd/j;LHd/j;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LMd/c;->b:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    invoke-interface {p0, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
