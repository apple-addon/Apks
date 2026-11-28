.class public final Lׅ/v81;
.super Lׅ/pw0;
.source "_"


# direct methods
.method public constructor <init>([B)V
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    invoke-direct {p0, v0}, Lׅ/pw0;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput v0, p0, Lׅ/pw0;->B:I

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/pw0;->В:[B

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {p1, v2, v1, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
