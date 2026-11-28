.class public Lw7/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw7/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lw7/a<",
        "Lorg/json/JSONObject;",
        ">;"
    }
.end annotation


# static fields
.field public static final c:Ljava/lang/String; = "application/json"


# instance fields
.field public a:[B

.field public b:Lorg/json/JSONObject;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lorg/json/JSONObject;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lw7/h;-><init>()V

    .line 3
    iput-object p1, p0, Lw7/h;->b:Lorg/json/JSONObject;

    return-void
.end method


# virtual methods
.method public M()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public a()Lorg/json/JSONObject;
    .locals 1

    .line 1
    iget-object v0, p0, Lw7/h;->b:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Lv7/m;Lr7/L;Ls7/a;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lw7/h;->a:[B

    .line 2
    .line 3
    invoke-static {p2, p1, p3}, Lr7/b0;->n(Lr7/L;[BLs7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw7/h;->a()Lorg/json/JSONObject;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getContentType()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "application/json"

    .line 2
    .line 3
    return-object v0
.end method

.method public length()I
    .locals 1

    .line 1
    iget-object v0, p0, Lw7/h;->b:Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lw7/h;->a:[B

    .line 12
    .line 13
    array-length v0, v0

    .line 14
    return v0
.end method

.method public s(Lr7/I;Ls7/a;)V
    .locals 1

    .line 1
    new-instance v0, LB7/g;

    .line 2
    .line 3
    invoke-direct {v0}, LB7/g;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, LB7/g;->c(Lr7/I;)Lu7/B;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Lw7/h$a;

    .line 11
    .line 12
    invoke-direct {v0, p0, p2}, Lw7/h$a;-><init>(Lw7/h;Ls7/a;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, v0}, Lu7/B;->N0(Lu7/C;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
