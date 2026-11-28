.class public final synthetic LA5/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/CountDownLatch;

.field public final synthetic b:Ljava/util/concurrent/ExecutorService;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:LA5/e$a;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/CountDownLatch;Ljava/util/concurrent/ExecutorService;IILA5/e$a;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA5/c;->a:Ljava/util/concurrent/CountDownLatch;

    .line 5
    .line 6
    iput-object p2, p0, LA5/c;->b:Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    iput p3, p0, LA5/c;->c:I

    .line 9
    .line 10
    iput p4, p0, LA5/c;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LA5/c;->e:LA5/e$a;

    .line 13
    .line 14
    iput-object p6, p0, LA5/c;->f:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, LA5/c;->a:Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    iget-object v1, p0, LA5/c;->b:Ljava/util/concurrent/ExecutorService;

    .line 4
    .line 5
    iget v2, p0, LA5/c;->c:I

    .line 6
    .line 7
    iget v3, p0, LA5/c;->d:I

    .line 8
    .line 9
    iget-object v4, p0, LA5/c;->e:LA5/e$a;

    .line 10
    .line 11
    iget-object v5, p0, LA5/c;->f:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static/range {v0 .. v5}, LA5/e;->c(Ljava/util/concurrent/CountDownLatch;Ljava/util/concurrent/ExecutorService;IILA5/e$a;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
