.class public abstract Lg8/f;
.super Ld8/b;
.source "SourceFile"

# interfaces
.implements Ld8/c;
.implements Ld8/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lg8/g;",
        ">",
        "Ld8/b;",
        "Ld8/c;",
        "Ld8/a;"
    }
.end annotation


# instance fields
.field public final a:S


# direct methods
.method public constructor <init>(S)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ld8/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-short p1, p0, Lg8/f;->a:S

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public d(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Unmarshal Not Implemented."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public e()S
    .locals 1

    .line 1
    iget-short v0, p0, Lg8/f;->a:S

    .line 2
    .line 3
    return v0
.end method

.method public abstract f()Lg8/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation
.end method

.method public g()[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/apache/commons/io/output/ByteArrayOutputStream;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/apache/commons/io/output/ByteArrayOutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ld8/e;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Ld8/e;-><init>(Ljava/io/OutputStream;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, v1}, Ld8/c;->b(Ld8/e;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Lorg/apache/commons/io/output/ByteArrayOutputStream;->toByteArray()[B

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method
