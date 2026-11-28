.class public Lod/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lpd/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lod/a$a;
    }
.end annotation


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

.method public static final b()Ljavax/el/ExpressionFactory;
    .locals 1

    .line 1
    sget-object v0, Lod/a$a;->a:Ljavax/el/ExpressionFactory;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final d()Z
    .locals 1

    .line 1
    sget-object v0, Lod/a$a;->a:Ljavax/el/ExpressionFactory;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method


# virtual methods
.method public a(Ljava/lang/Object;Lqd/f;)Z
    .locals 2

    .line 1
    invoke-virtual {p2}, Lqd/f;->g()Lpd/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lpd/h;->c()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lod/b;

    .line 10
    .line 11
    invoke-direct {v1, p1}, Lod/b;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0, v1, p2, p1}, Lod/a;->c(Ljava/lang/String;Lod/b;Lqd/f;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public final c(Ljava/lang/String;Lod/b;Lqd/f;Ljava/lang/Object;)Z
    .locals 2

    .line 1
    invoke-static {}, Lod/a;->b()Ljavax/el/ExpressionFactory;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {v0, p2, p1, v1}, Ljavax/el/ExpressionFactory;->createValueExpression(Ljavax/el/ELContext;Ljava/lang/String;Ljava/lang/Class;)Ljavax/el/ValueExpression;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :try_start_0
    invoke-virtual {p1, p2}, Ljavax/el/ValueExpression;->getValue(Ljavax/el/ELContext;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    return p1

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    new-instance p2, Lkd/e;

    .line 24
    .line 25
    const-string v0, "Error while evaluating EL expression on message"

    .line 26
    .line 27
    invoke-direct {p2, p1, v0, p3}, Lkd/e;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lqd/f;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, p4}, Lkd/e;->k(Ljava/lang/Object;)Lkd/e;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p3, p1}, Lqd/f;->h(Lkd/e;)V

    .line 35
    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    return p1
.end method
