.class public final Loa/a;
.super Loa/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Loa/f<",
        "Lra/a;",
        ">;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x721258278bee89a1L


# direct methods
.method public constructor <init>(Lra/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Loa/f;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lra/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Loa/a;->b(Lra/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(Lra/a;)V
    .locals 0
    .param p1    # Lra/a;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    :try_start_0
    invoke-interface {p1}, Lra/a;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catchall_0
    move-exception p1

    .line 6
    invoke-static {p1}, LHa/k;->e(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    throw p1
.end method
