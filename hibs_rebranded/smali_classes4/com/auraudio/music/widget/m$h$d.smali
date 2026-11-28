.class public Lcom/auraudio/music/widget/m$h$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/widget/m$h;->notifyPosiiotn(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/m$h;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/m$h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/m$h$d;->a:Lcom/auraudio/music/widget/m$h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    int-to-double v0, p1

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/widget/m$h$d;->a:Lcom/auraudio/music/widget/m$h;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/widget/m$h;->b(Lcom/auraudio/music/widget/m$h;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    int-to-double v2, p1

    .line 13
    div-double/2addr v0, v2

    .line 14
    const-wide/high16 v2, 0x4059000000000000L    # 100.0

    .line 15
    .line 16
    mul-double v0, v0, v2

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/widget/m$h$d;->a:Lcom/auraudio/music/widget/m$h;

    .line 19
    .line 20
    iget-object p1, p1, Lcom/auraudio/music/widget/m$h;->b:Ljava/lang/ref/WeakReference;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lcom/auraudio/music/widget/m;

    .line 27
    .line 28
    double-to-int v0, v0

    .line 29
    invoke-virtual {p1, v0}, Lcom/auraudio/music/widget/m;->E0(I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m$h$d;->a:Lcom/auraudio/music/widget/m$h;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/widget/m$h;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/widget/m;->u(Lcom/auraudio/music/widget/m;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/widget/m$h$d;->a:Lcom/auraudio/music/widget/m$h;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/widget/m$h;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/widget/m;->u(Lcom/auraudio/music/widget/m;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/m$h$d;->a(Ljava/lang/Integer;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/m$h$d;->a:Lcom/auraudio/music/widget/m$h;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/widget/m$h;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/widget/m;

    .line 10
    .line 11
    invoke-static {v0, p1}, Lcom/auraudio/music/widget/m;->t(Lcom/auraudio/music/widget/m;Loa/c;)Loa/c;

    .line 12
    .line 13
    .line 14
    return-void
.end method
