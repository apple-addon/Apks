.class public LB7/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LB7/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LB7/a<",
        "Lorg/json/JSONObject;",
        ">;"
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


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "application/json"

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic b(Lr7/L;Ljava/lang/Object;Ls7/a;)V
    .locals 0

    .line 1
    check-cast p2, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LB7/g;->d(Lr7/L;Lorg/json/JSONObject;Ls7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(Lr7/I;)Lu7/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr7/I;",
            ")",
            "Lu7/B<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LB7/i;

    .line 2
    .line 3
    invoke-direct {v0}, LB7/i;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, LB7/i;->c(Lr7/I;)Lu7/B;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Lu7/i;

    .line 11
    .line 12
    invoke-direct {v0}, Lu7/i;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, v0}, Lu7/B;->G1(Lu7/a0;)Lu7/B;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public d(Lr7/L;Lorg/json/JSONObject;Ls7/a;)V
    .locals 1

    .line 1
    new-instance v0, LB7/i;

    .line 2
    .line 3
    invoke-direct {v0}, LB7/i;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {v0, p1, p2, p3}, LB7/i;->f(Lr7/L;Ljava/lang/String;Ls7/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public getType()Ljava/lang/reflect/Type;
    .locals 1

    .line 1
    const-class v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object v0
.end method
