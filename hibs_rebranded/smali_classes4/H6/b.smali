.class public final synthetic LH6/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/util/concurrent/CountDownLatch;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LH6/d$a;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/CountDownLatch;Ljava/lang/String;IILjava/lang/String;LH6/d$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH6/b;->a:Ljava/util/concurrent/CountDownLatch;

    .line 5
    .line 6
    iput-object p2, p0, LH6/b;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, LH6/b;->c:I

    .line 9
    .line 10
    iput p4, p0, LH6/b;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LH6/b;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, LH6/b;->f:LH6/d$a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, LH6/b;->a:Ljava/util/concurrent/CountDownLatch;

    .line 2
    .line 3
    iget-object v1, p0, LH6/b;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget v2, p0, LH6/b;->c:I

    .line 6
    .line 7
    iget v3, p0, LH6/b;->d:I

    .line 8
    .line 9
    iget-object v4, p0, LH6/b;->e:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, LH6/b;->f:LH6/d$a;

    .line 12
    .line 13
    invoke-static/range {v0 .. v5}, LH6/d;->a(Ljava/util/concurrent/CountDownLatch;Ljava/lang/String;IILjava/lang/String;LH6/d$a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
