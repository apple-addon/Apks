.class public Lp4/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq4/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp4/b;->d(Lp4/b$n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lq4/a<",
        "Lt4/e;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lp4/b$n;

.field public final synthetic b:Lp4/b;


# direct methods
.method public constructor <init>(Lp4/b;Lp4/b$n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lp4/b$a;->b:Lp4/b;

    .line 2
    .line 3
    iput-object p2, p0, Lp4/b$a;->a:Lp4/b$n;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(JJZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public b(JJZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;ILjava/util/Map;)V
    .locals 0

    .line 1
    check-cast p1, Lt4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lp4/b$a;->e(Lt4/e;ILjava/util/Map;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d(Lq4/f;ILjava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq4/f;",
            "I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 5
    .line 6
    const-string p3, "###\u767b\u5f55\u5931\u8d25, \u53ef\u80fd\u8d26\u53f7\u6216\u5bc6\u7801\u9519\u8bef, \u5f39\u51fa\u91cd\u65b0\u8f93\u5165\u8d26\u53f7\u5bc6\u7801\u6846###"

    .line 7
    .line 8
    invoke-virtual {p2, p3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lp4/b$a;->b:Lp4/b;

    .line 12
    .line 13
    invoke-static {p2}, Lp4/b;->a(Lp4/b;)Lp4/b$o;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    iget-object p2, p0, Lp4/b$a;->b:Lp4/b;

    .line 20
    .line 21
    invoke-static {p2}, Lp4/b;->a(Lp4/b;)Lp4/b$o;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-interface {p2, p1}, Lp4/b$o;->b(Ljava/lang/Exception;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object p2, p0, Lp4/b$a;->a:Lp4/b$n;

    .line 29
    .line 30
    if-eqz p2, :cond_1

    .line 31
    .line 32
    invoke-interface {p2, p1}, Lp4/b$n;->onFailure(Ljava/lang/Exception;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public e(Lt4/e;ILjava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt4/e;",
            "I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lp4/b$a;->b:Lp4/b;

    .line 2
    .line 3
    invoke-static {p2, p1}, Lp4/b;->c(Lp4/b;Lt4/e;)Lt4/e;

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object p2, p0, Lp4/b$a;->b:Lp4/b;

    .line 9
    .line 10
    invoke-static {p2}, Lp4/b;->b(Lp4/b;)Lq4/e;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p1}, Lt4/e;->b()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    invoke-virtual {p2, p3}, Lq4/e;->Q(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object p2, p0, Lp4/b$a;->b:Lp4/b;

    .line 22
    .line 23
    invoke-static {p2}, Lp4/b;->a(Lp4/b;)Lp4/b$o;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    iget-object p2, p0, Lp4/b$a;->b:Lp4/b;

    .line 30
    .line 31
    invoke-static {p2}, Lp4/b;->a(Lp4/b;)Lp4/b$o;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-interface {p2, p1}, Lp4/b$o;->c(Lt4/e;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-object p2, p0, Lp4/b$a;->a:Lp4/b$n;

    .line 39
    .line 40
    if-eqz p2, :cond_2

    .line 41
    .line 42
    invoke-interface {p2, p1}, Lp4/b$n;->a(Lt4/e;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    return-void
.end method
