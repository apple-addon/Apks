.class public Lw7/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw7/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lw7/a<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# static fields
.field public static final c:Ljava/lang/String; = "text/plain"


# instance fields
.field public a:[B

.field public b:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lw7/m;-><init>()V

    .line 3
    iput-object p1, p0, Lw7/m;->b:Ljava/lang/String;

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

.method public a()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw7/m;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public f(Lv7/m;Lr7/L;Ls7/a;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lw7/m;->a:[B

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lw7/m;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lw7/m;->a:[B

    .line 12
    .line 13
    :cond_0
    iget-object p1, p0, Lw7/m;->a:[B

    .line 14
    .line 15
    invoke-static {p2, p1, p3}, Lr7/b0;->n(Lr7/L;[BLs7/a;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw7/m;->a()Ljava/lang/String;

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
    const-string v0, "text/plain"

    .line 2
    .line 3
    return-object v0
.end method

.method public length()I
    .locals 1

    .line 1
    iget-object v0, p0, Lw7/m;->a:[B

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lw7/m;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lw7/m;->a:[B

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lw7/m;->a:[B

    .line 14
    .line 15
    array-length v0, v0

    .line 16
    return v0
.end method

.method public s(Lr7/I;Ls7/a;)V
    .locals 1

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
    new-instance v0, Lw7/m$a;

    .line 11
    .line 12
    invoke-direct {v0, p0, p2}, Lw7/m$a;-><init>(Lw7/m;Ls7/a;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, v0}, Lu7/B;->N0(Lu7/C;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lw7/m;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
