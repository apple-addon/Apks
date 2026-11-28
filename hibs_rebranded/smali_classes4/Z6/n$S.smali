.class public LZ6/n$S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n;->e1(LZ6/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "[B>;"
    }
.end annotation


# instance fields
.field public a:Loa/c;

.field public final synthetic b:LZ6/d;

.field public final synthetic c:LZ6/n;


# direct methods
.method public constructor <init>(LZ6/n;LZ6/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ6/n$S;->c:LZ6/n;

    .line 2
    .line 3
    iput-object p2, p0, LZ6/n$S;->b:LZ6/d;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private a()V
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/n$S;->a:Loa/c;

    .line 2
    .line 3
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LZ6/n$S;->a:Loa/c;

    .line 10
    .line 11
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method


# virtual methods
.method public b([B)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/n$S;->b:LZ6/d;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LZ6/d;->onSuccess([B)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onComplete()V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ6/n$S;->a()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ6/n$S;->a()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, [B

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LZ6/n$S;->b([B)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n$S;->a:Loa/c;

    .line 2
    .line 3
    return-void
.end method
