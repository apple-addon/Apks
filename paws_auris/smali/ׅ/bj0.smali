.class public final Lׅ/bj0;
.super Lׅ/u9;
.source "_"


# instance fields
.field public A:I

.field public final B:Lׅ/ev;

.field public А:I


# direct methods
.method public constructor <init>(Lׅ/ev;)V
    .locals 1

    .line 1
    iget v0, p1, Lׅ/ev;->B:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lׅ/u9;-><init>(I)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lׅ/bj0;->B:Lׅ/ev;

    .line 7
    .line 8
    const/4 p1, -0x1

    .line 9
    iput p1, p0, Lׅ/bj0;->A:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final B()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/bj0;->А:I

    .line 2
    .line 3
    return v0
.end method

.method public final А()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/bj0;->A:I

    .line 2
    .line 3
    return v0
.end method

.method public final В()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/bj0;->B:Lׅ/ev;

    .line 2
    .line 3
    iget v0, v0, Lׅ/ev;->А:I

    .line 4
    .line 5
    return v0
.end method
