.class public Lca/m$a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lca/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lca/m$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lca/j<",
        "Ljava/lang/Throwable;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lca/m$a;


# direct methods
.method public constructor <init>(Lca/m$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lca/m$a$b;->a:Lca/m$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lca/m$a$b;->b(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lca/m$a$b;->a:Lca/m$a;

    .line 2
    .line 3
    invoke-static {v0}, Lca/m$a;->c(Lca/m$a;)Lca/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lca/e;->isCanceled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lca/m$a$b;->a:Lca/m$a;

    .line 14
    .line 15
    iget-object v0, v0, Lca/m$a;->d:Lca/m;

    .line 16
    .line 17
    invoke-static {v0}, Lca/m;->b(Lca/m;)Lca/i;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0, p1}, Lca/i;->onError(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
