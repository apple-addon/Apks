.class public Lu7/H;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Ljava/util/Iterator;Lu7/b0;Lu7/Y;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lu7/H;->b(Ljava/util/Iterator;Lu7/b0;Lu7/Y;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Ljava/util/Iterator;Lu7/b0;Lu7/Y;Ljava/lang/Exception;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lu7/H;->e(Ljava/util/Iterator;Lu7/b0;Lu7/Y;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static c(Ljava/lang/Iterable;Lu7/b0;)Lu7/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "F:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "TF;>;",
            "Lu7/b0<",
            "TT;TF;>;)",
            "Lu7/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lu7/Y;

    .line 2
    .line 3
    invoke-direct {v0}, Lu7/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {p0, p1, v0, v1}, Lu7/H;->e(Ljava/util/Iterator;Lu7/b0;Lu7/Y;Ljava/lang/Exception;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public static d([Ljava/lang/Object;Lu7/b0;)Lu7/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "F:",
            "Ljava/lang/Object;",
            ">([TF;",
            "Lu7/b0<",
            "TT;TF;>;)",
            "Lu7/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1}, Lu7/H;->c(Ljava/lang/Iterable;Lu7/b0;)Lu7/B;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static e(Ljava/util/Iterator;Lu7/b0;Lu7/Y;Ljava/lang/Exception;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "F:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Iterator<",
            "TF;>;",
            "Lu7/b0<",
            "TT;TF;>;",
            "Lu7/Y<",
            "TT;>;",
            "Ljava/lang/Exception;",
            ")V"
        }
    .end annotation

    .line 1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    :try_start_0
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    invoke-interface {p1, p3}, Lu7/b0;->then(Ljava/lang/Object;)Lu7/B;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    new-instance v0, Lu7/F;

    .line 19
    .line 20
    invoke-direct {v0, p2}, Lu7/F;-><init>(Lu7/Y;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p3, v0}, Lu7/B;->t2(Lu7/Z;)Lu7/B;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    new-instance v0, Lu7/G;

    .line 28
    .line 29
    invoke-direct {v0, p0, p1, p2}, Lu7/G;-><init>(Ljava/util/Iterator;Lu7/b0;Lu7/Y;)V

    .line 30
    .line 31
    .line 32
    invoke-interface {p3, v0}, Lu7/B;->I1(Lu7/w;)Lu7/B;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :catch_0
    move-exception p3

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    if-nez p3, :cond_1

    .line 39
    .line 40
    new-instance p0, Ljava/lang/Exception;

    .line 41
    .line 42
    const-string p1, "empty list"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, p0}, Lu7/Y;->O(Ljava/lang/Exception;)Z

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    invoke-virtual {p2, p3}, Lu7/Y;->O(Ljava/lang/Exception;)Z

    .line 52
    .line 53
    .line 54
    :goto_1
    return-void
.end method

.method public static f(Ljava/util/List;)Lu7/B;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "Lu7/B<",
            "TT;>;>;)",
            "Lu7/B<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lu7/Y;

    .line 7
    .line 8
    invoke-direct {v1}, Lu7/Y;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Lu7/Y;->R(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    return-object v1

    .line 21
    :cond_0
    new-instance v2, Lu7/H$a;

    .line 22
    .line 23
    invoke-direct {v2, v0, p0, v1}, Lu7/H$a;-><init>(Ljava/util/ArrayList;Ljava/util/List;Lu7/Y;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lu7/B;

    .line 32
    .line 33
    invoke-interface {p0, v2}, Lu7/B;->N0(Lu7/C;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method

.method public static varargs g([Lu7/B;)Lu7/B;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lu7/B<",
            "TT;>;)",
            "Lu7/B<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lu7/H;->f(Ljava/util/List;)Lu7/B;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
