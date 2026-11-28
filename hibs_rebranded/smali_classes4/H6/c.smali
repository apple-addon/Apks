.class public final synthetic LH6/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/CountDownLatch;

.field public final synthetic b:Ljava/util/concurrent/ExecutorService;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:LH6/d$a;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/CountDownLatch;Ljava/util/concurrent/ExecutorService;IILH6/d$a;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH6/c;->a:Ljava/util/concurrent/CountDownLatch;

    .line 5
    .line 6
    iput-object p2, p0, LH6/c;->b:Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    iput p3, p0, LH6/c;->c:I

    .line 9
    .line 10
    iput p4, p0, LH6/c;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LH6/c;->e:LH6/d$a;

    .line 13
    .line 14
    iput-object p6, p0, LH6/c;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, LH6/c;->g:Ljava/lang/String;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LH6/c;->a:Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    iget-object v1, p0, LH6/c;->b:Ljava/util/concurrent/ExecutorService;

    .line 4
    .line 5
    iget v2, p0, LH6/c;->c:I

    .line 6
    .line 7
    iget v3, p0, LH6/c;->d:I

    .line 8
    .line 9
    iget-object v4, p0, LH6/c;->e:LH6/d$a;

    .line 10
    .line 11
    iget-object v5, p0, LH6/c;->f:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, p0, LH6/c;->g:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static/range {v0 .. v6}, LH6/d;->b(Ljava/util/concurrent/CountDownLatch;Ljava/util/concurrent/ExecutorService;IILH6/d$a;Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
