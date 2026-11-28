.class public Lg8/d;
.super Lg8/g;
.source "SourceFile"


# instance fields
.field public b:[B


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lg8/g;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public h(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    iput-object v0, p0, Lg8/d;->b:[B

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ld8/d;->r([B)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public i()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lg8/d;->b:[B

    .line 2
    .line 3
    return-object v0
.end method
