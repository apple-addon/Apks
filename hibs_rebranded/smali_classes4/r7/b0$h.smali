.class public final Lr7/b0$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/b0;->m(Lr7/L;Lr7/G;Ls7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/L;

.field public final synthetic b:Lr7/G;

.field public final synthetic c:Ls7/a;


# direct methods
.method public constructor <init>(Lr7/L;Lr7/G;Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/b0$h;->a:Lr7/L;

    .line 2
    .line 3
    iput-object p2, p0, Lr7/b0$h;->b:Lr7/G;

    .line 4
    .line 5
    iput-object p3, p0, Lr7/b0$h;->c:Ls7/a;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/b0$h;->a:Lr7/L;

    .line 2
    .line 3
    iget-object v1, p0, Lr7/b0$h;->b:Lr7/G;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lr7/L;->write(Lr7/G;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lr7/b0$h;->b:Lr7/G;

    .line 9
    .line 10
    invoke-virtual {v0}, Lr7/G;->P()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lr7/b0$h;->c:Ls7/a;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lr7/b0$h;->a:Lr7/L;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-interface {v0, v1}, Lr7/L;->setWriteableCallback(Ls7/j;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lr7/b0$h;->c:Ls7/a;

    .line 27
    .line 28
    invoke-interface {v0, v1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method
