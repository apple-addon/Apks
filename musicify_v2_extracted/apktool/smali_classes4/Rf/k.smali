.class public final LRf/k;
.super LRf/l;
.source "MusicApp"


# instance fields
.field public final transient c:I

.field public final transient d:I

.field public final synthetic e:LRf/l;


# direct methods
.method public constructor <init>(LRf/l;II)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRf/k;->e:LRf/l;

    .line 5
    .line 6
    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    .line 7
    .line 8
    .line 9
    iput p2, p0, LRf/k;->c:I

    .line 10
    .line 11
    iput p3, p0, LRf/k;->d:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final e()I
    .locals 2

    .line 1
    iget-object v0, p0, LRf/k;->e:LRf/l;

    .line 2
    .line 3
    invoke-virtual {v0}, LRf/i;->f()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, LRf/k;->c:I

    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    iget p0, p0, LRf/k;->d:I

    .line 11
    .line 12
    add-int/2addr v0, p0

    .line 13
    return v0
.end method

.method public final f()I
    .locals 1

    .line 1
    iget-object v0, p0, LRf/k;->e:LRf/l;

    .line 2
    .line 3
    invoke-virtual {v0}, LRf/i;->f()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget p0, p0, LRf/k;->c:I

    .line 8
    .line 9
    add-int/2addr v0, p0

    .line 10
    return v0
.end method

.method public final g()[Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LRf/k;->e:LRf/l;

    .line 2
    .line 3
    invoke-virtual {p0}, LRf/i;->g()[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LRf/k;->d:I

    .line 2
    .line 3
    invoke-static {p1, v0}, LRf/g;->a(II)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LRf/k;->c:I

    .line 7
    .line 8
    add-int/2addr p1, v0

    .line 9
    iget-object p0, p0, LRf/k;->e:LRf/l;

    .line 10
    .line 11
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final n(II)LRf/l;
    .locals 1

    .line 1
    iget v0, p0, LRf/k;->d:I

    .line 2
    .line 3
    invoke-static {p1, p2, v0}, LRf/g;->b(III)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LRf/k;->c:I

    .line 7
    .line 8
    add-int/2addr p1, v0

    .line 9
    add-int/2addr p2, v0

    .line 10
    iget-object p0, p0, LRf/k;->e:LRf/l;

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, LRf/l;->n(II)LRf/l;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final size()I
    .locals 0

    .line 1
    iget p0, p0, LRf/k;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public final bridge synthetic subList(II)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LRf/k;->n(II)LRf/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
