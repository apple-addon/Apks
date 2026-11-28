.class public Lw7/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw7/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lw7/a<",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# static fields
.field public static final d:Ljava/lang/String; = "application/binary"


# instance fields
.field public a:Ljava/io/InputStream;

.field public b:I

.field public c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "application/binary"

    .line 5
    .line 6
    iput-object v0, p0, Lw7/k;->c:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, Lw7/k;->a:Ljava/io/InputStream;

    .line 9
    .line 10
    iput p2, p0, Lw7/k;->b:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public M()Z
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    const-string v1, "not implemented"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public a()Ljava/io/InputStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lw7/k;->a:Ljava/io/InputStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Ljava/lang/String;)Lw7/k;
    .locals 0

    .line 1
    iput-object p1, p0, Lw7/k;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public f(Lv7/m;Lr7/L;Ls7/a;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lw7/k;->a:Ljava/io/InputStream;

    .line 2
    .line 3
    iget v0, p0, Lw7/k;->b:I

    .line 4
    .line 5
    if-gez v0, :cond_0

    .line 6
    .line 7
    const-wide/32 v0, 0x7fffffff

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    int-to-long v0, v0

    .line 12
    :goto_0
    invoke-static {p1, v0, v1, p2, p3}, Lr7/b0;->g(Ljava/io/InputStream;JLr7/L;Ls7/a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw7/k;->a()Ljava/io/InputStream;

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
    iget-object v0, p0, Lw7/k;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public length()I
    .locals 1

    .line 1
    iget v0, p0, Lw7/k;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public s(Lr7/I;Ls7/a;)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/AssertionError;

    .line 2
    .line 3
    const-string p2, "not implemented"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method
