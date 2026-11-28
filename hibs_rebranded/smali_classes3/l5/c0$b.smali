.class public Ll5/c0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp4/b$n;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll5/c0;->D(Lp4/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lp4/c;

.field public final synthetic b:Ll5/c0;


# direct methods
.method public constructor <init>(Ll5/c0;Lp4/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ll5/c0$b;->b:Ll5/c0;

    .line 2
    .line 3
    iput-object p2, p0, Ll5/c0$b;->a:Lp4/c;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lt4/e;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lt4/e;->e()Lt4/b3;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lt4/e;->e()Lt4/b3;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lt4/b3;->j()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Ll5/c0$b;->b:Ll5/c0;

    .line 20
    .line 21
    iget-object v0, p0, Ll5/c0$b;->a:Lp4/c;

    .line 22
    .line 23
    invoke-static {p1, v0}, Ll5/c0;->A(Ll5/c0;Lp4/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object p1, p0, Ll5/c0$b;->a:Lp4/c;

    .line 28
    .line 29
    new-instance v0, Ljava/lang/Exception;

    .line 30
    .line 31
    const-string v1, "result is null"

    .line 32
    .line 33
    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v1, "login failed"

    .line 37
    .line 38
    invoke-interface {p1, v0, v1}, Lp4/c;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :goto_0
    return-void
.end method

.method public onFailure(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/c0$b;->a:Lp4/c;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, p1, v1}, Lp4/c;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
