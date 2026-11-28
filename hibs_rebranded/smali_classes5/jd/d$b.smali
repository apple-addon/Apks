.class public Ljd/d$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljd/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ljd/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# static fields
.field public static final d:Ljava/util/concurrent/ThreadFactory;


# instance fields
.field public a:I

.field public b:Ljava/util/concurrent/BlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/BlockingQueue<",
            "Lhd/d;",
            ">;"
        }
    .end annotation
.end field

.field public c:Ljava/util/concurrent/ThreadFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljd/d$b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljd/d$b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ljd/d$b;->d:Ljava/util/concurrent/ThreadFactory;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final a()Ljd/d$b;
    .locals 3

    .line 1
    new-instance v0, Ljd/d$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljd/d$b;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-virtual {v0, v1}, Ljd/d$b;->g(I)Ljd/d$b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Ljd/d$b;->d:Ljava/util/concurrent/ThreadFactory;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljd/d$b;->e(Ljava/util/concurrent/ThreadFactory;)Ljd/d$b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 18
    .line 19
    const v2, 0x7fffffff

    .line 20
    .line 21
    .line 22
    invoke-direct {v1, v2}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljd/d$b;->f(Ljava/util/concurrent/BlockingQueue;)Ljd/d$b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method


# virtual methods
.method public b()Ljava/util/concurrent/ThreadFactory;
    .locals 1

    .line 1
    iget-object v0, p0, Ljd/d$b;->c:Ljava/util/concurrent/ThreadFactory;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Ljava/util/concurrent/BlockingQueue;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/concurrent/BlockingQueue<",
            "Lhd/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljd/d$b;->b:Ljava/util/concurrent/BlockingQueue;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, Ljd/d$b;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public e(Ljava/util/concurrent/ThreadFactory;)Ljd/d$b;
    .locals 0

    .line 1
    iput-object p1, p0, Ljd/d$b;->c:Ljava/util/concurrent/ThreadFactory;

    .line 2
    .line 3
    return-object p0
.end method

.method public f(Ljava/util/concurrent/BlockingQueue;)Ljd/d$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/BlockingQueue<",
            "Lhd/d;",
            ">;)",
            "Ljd/d$b;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ljd/d$b;->b:Ljava/util/concurrent/BlockingQueue;

    .line 2
    .line 3
    return-object p0
.end method

.method public g(I)Ljd/d$b;
    .locals 0

    .line 1
    iput p1, p0, Ljd/d$b;->a:I

    .line 2
    .line 3
    return-object p0
.end method
