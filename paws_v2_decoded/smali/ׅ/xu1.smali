.class public final Lׅ/xu1;
.super Lׅ/bx;
.source "_"


# instance fields
.field public final y:I


# direct methods
.method public constructor <init>(ILjava/lang/Class;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, p1, p2}, Lׅ/bx;-><init>(ZILjava/lang/Class;)V

    .line 3
    .line 4
    .line 5
    iput p1, p0, Lׅ/xu1;->y:I

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final y()Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/bx;->A:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/xu1;->y:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method
