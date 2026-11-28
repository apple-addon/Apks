.class public final Lr7/b0$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/b0;->i(Lr7/I;Lr7/L;Ls7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Lr7/I;

.field public final synthetic c:Lr7/L;

.field public final synthetic d:Ls7/a;


# direct methods
.method public constructor <init>(Lr7/I;Lr7/L;Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/b0$e;->b:Lr7/I;

    .line 2
    .line 3
    iput-object p2, p0, Lr7/b0$e;->c:Lr7/L;

    .line 4
    .line 5
    iput-object p3, p0, Lr7/b0$e;->d:Ls7/a;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lr7/b0$e;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lr7/b0$e;->a:Z

    .line 8
    .line 9
    iget-object v0, p0, Lr7/b0$e;->b:Lr7/I;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-interface {v0, v1}, Lr7/I;->m(Ls7/d;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lr7/b0$e;->b:Lr7/I;

    .line 16
    .line 17
    invoke-interface {v0, v1}, Lr7/I;->L(Ls7/a;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lr7/b0$e;->c:Lr7/L;

    .line 21
    .line 22
    invoke-interface {v0, v1}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lr7/b0$e;->c:Lr7/L;

    .line 26
    .line 27
    invoke-interface {v0, v1}, Lr7/L;->setWriteableCallback(Ls7/j;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lr7/b0$e;->d:Ls7/a;

    .line 31
    .line 32
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
