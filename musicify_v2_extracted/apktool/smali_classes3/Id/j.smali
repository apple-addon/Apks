.class public LId/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJd/b;
.implements LDh/e;
.implements Ltj/k;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 2
    new-instance p1, Ljava/util/concurrent/locks/ReentrantLock;

    invoke-direct {p1}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LId/j;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LId/j;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse;

    .line 2
    .line 3
    const-string v0, "result"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse;->getStatusCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object p0, p0, LId/j;->a:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lcom/apple/android/music/utils/y;

    .line 15
    .line 16
    iput v0, p0, Lcom/apple/android/music/utils/y;->p:I

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse;->getBody()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/apple/android/music/utils/y;->q:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/utils/y;->c()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public get()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object p0, p0, LId/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJd/c;

    .line 4
    .line 5
    iget-object p0, p0, LJd/c;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Landroid/content/Context;

    .line 8
    .line 9
    new-instance v0, LB3/h;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v1, LQd/b;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, v2}, LQd/b;-><init>(I)V

    .line 18
    .line 19
    .line 20
    new-instance v2, LId/i;

    .line 21
    .line 22
    invoke-direct {v2, p0, v0, v1}, LId/i;-><init>(Landroid/content/Context;LQd/a;LQd/a;)V

    .line 23
    .line 24
    .line 25
    return-object v2
.end method

.method public lock()V
    .locals 0

    .line 1
    iget-object p0, p0, LId/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Ljava/util/concurrent/locks/ReentrantLock;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public unlock()V
    .locals 0

    .line 1
    iget-object p0, p0, LId/j;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Ljava/util/concurrent/locks/ReentrantLock;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
