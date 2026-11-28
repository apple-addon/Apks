.class public final Lׅ/fi2;
.super Lׅ/ji2;
.source "_"


# instance fields
.field public final transient X:I

.field public final transient x:I

.field public final synthetic y:Lׅ/ji2;


# direct methods
.method public constructor <init>(Lׅ/ji2;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/fi2;->y:Lׅ/ji2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lׅ/fi2;->X:I

    .line 7
    .line 8
    iput p3, p0, Lׅ/fi2;->x:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final A()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/fi2;->y:Lׅ/ji2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bi2;->А()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lׅ/fi2;->X:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    iget v1, p0, Lׅ/fi2;->x:I

    .line 11
    .line 12
    add-int/2addr v0, v1

    .line 13
    return v0
.end method

.method public final B()[Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/fi2;->y:Lׅ/ji2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bi2;->B()[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final X(II)Lׅ/ji2;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/fi2;->x:I

    .line 2
    .line 3
    invoke-static {p1, p2, v0}, Lׅ/my1;->p(III)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lׅ/fi2;->X:I

    .line 7
    .line 8
    add-int/2addr p1, v0

    .line 9
    add-int/2addr p2, v0

    .line 10
    iget-object v0, p0, Lׅ/fi2;->y:Lׅ/ji2;

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2}, Lׅ/ji2;->X(II)Lׅ/ji2;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/fi2;->x:I

    .line 2
    .line 3
    invoke-static {p1, v0}, Lׅ/my1;->P(II)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lׅ/fi2;->X:I

    .line 7
    .line 8
    add-int/2addr p1, v0

    .line 9
    iget-object v0, p0, Lׅ/fi2;->y:Lׅ/ji2;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final size()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/fi2;->x:I

    .line 2
    .line 3
    return v0
.end method

.method public final bridge synthetic subList(II)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lׅ/fi2;->X(II)Lׅ/ji2;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final А()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/fi2;->y:Lׅ/ji2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bi2;->А()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lׅ/fi2;->X:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    return v0
.end method

.method public final х()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
