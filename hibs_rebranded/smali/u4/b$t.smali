.class public Lu4/b$t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv4/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu4/b;->f(Lu4/b$E;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lv4/a<",
        "Ly4/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lu4/b$E;

.field public final synthetic b:Lu4/b;


# direct methods
.method public constructor <init>(Lu4/b;Lu4/b$E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lu4/b$t;->b:Lu4/b;

    .line 2
    .line 3
    iput-object p2, p0, Lu4/b$t;->a:Lu4/b$E;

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
    check-cast p1, Ly4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lu4/b$t;->e(Ly4/c;ILjava/util/Map;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d(Lv4/c;ILjava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv4/c;",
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
    invoke-virtual {p1}, Lv4/c;->b()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    if-eqz p3, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lv4/c;->b()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-virtual {p2, p3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object p2, p0, Lu4/b$t;->b:Lu4/b;

    .line 25
    .line 26
    invoke-static {p2}, Lu4/b;->a(Lu4/b;)Lu4/b$F;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    if-eqz p2, :cond_1

    .line 31
    .line 32
    iget-object p2, p0, Lu4/b$t;->b:Lu4/b;

    .line 33
    .line 34
    invoke-static {p2}, Lu4/b;->a(Lu4/b;)Lu4/b$F;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-interface {p2, p1}, Lu4/b$F;->b(Ljava/lang/Exception;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    iget-object p2, p0, Lu4/b$t;->a:Lu4/b$E;

    .line 42
    .line 43
    if-eqz p2, :cond_2

    .line 44
    .line 45
    invoke-interface {p2, p1}, Lu4/b$E;->onFailure(Ljava/lang/Exception;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    return-void
.end method

.method public e(Ly4/c;ILjava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly4/c;",
            "I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lu4/b$t;->b:Lu4/b;

    .line 2
    .line 3
    invoke-static {p2, p1}, Lu4/b;->c(Lu4/b;Ly4/c;)Ly4/c;

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object p2, p0, Lu4/b$t;->b:Lu4/b;

    .line 9
    .line 10
    invoke-static {p2}, Lu4/b;->b(Lu4/b;)Lv4/b;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p1}, Ly4/c;->b()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    invoke-virtual {p2, p3}, Lv4/b;->Q(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object p2, p0, Lu4/b$t;->b:Lu4/b;

    .line 22
    .line 23
    invoke-static {p2}, Lu4/b;->a(Lu4/b;)Lu4/b$F;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    iget-object p2, p0, Lu4/b$t;->b:Lu4/b;

    .line 30
    .line 31
    invoke-static {p2}, Lu4/b;->a(Lu4/b;)Lu4/b$F;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-interface {p2, p1}, Lu4/b$F;->c(Ly4/c;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-object p2, p0, Lu4/b$t;->a:Lu4/b$E;

    .line 39
    .line 40
    if-eqz p2, :cond_2

    .line 41
    .line 42
    invoke-interface {p2, p1}, Lu4/b$E;->a(Ly4/c;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    return-void
.end method
