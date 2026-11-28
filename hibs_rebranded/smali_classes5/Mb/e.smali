.class public abstract LMb/e;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:[B

.field public b:[B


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
.method public a()[B
    .locals 1

    .line 1
    iget-object v0, p0, LMb/e;->b:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public b()[B
    .locals 1

    .line 1
    iget-object v0, p0, LMb/e;->a:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract c([B)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public d([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LMb/e;->b:[B

    .line 2
    .line 3
    return-void
.end method

.method public e([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LMb/e;->a:[B

    .line 2
    .line 3
    return-void
.end method

.method public abstract f()[B
.end method
