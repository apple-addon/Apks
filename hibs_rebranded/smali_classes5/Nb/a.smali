.class public LNb/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/p;


# instance fields
.field public a:[B

.field public b:I

.field public c:I


# direct methods
.method public constructor <init>([BII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LNb/a;->a:[B

    .line 5
    .line 6
    iput p2, p0, LNb/a;->b:I

    .line 7
    .line 8
    iput p3, p0, LNb/a;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public k([BI)I
    .locals 3

    .line 1
    iget-object v0, p0, LNb/a;->a:[B

    .line 2
    .line 3
    iget v1, p0, LNb/a;->b:I

    .line 4
    .line 5
    iget v2, p0, LNb/a;->c:I

    .line 6
    .line 7
    invoke-static {v0, v1, p1, p2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 8
    .line 9
    .line 10
    iget p1, p0, LNb/a;->c:I

    .line 11
    .line 12
    return p1
.end method

.method public size()I
    .locals 1

    .line 1
    iget v0, p0, LNb/a;->c:I

    .line 2
    .line 3
    return v0
.end method
