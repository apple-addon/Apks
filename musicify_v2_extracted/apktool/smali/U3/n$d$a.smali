.class public final LU3/n$d$a;
.super Lz3/P$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU3/n$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final J:Z

.field public final K:Z

.field public final L:Z

.field public final M:Z

.field public final N:Z

.field public final O:Z

.field public final P:Z

.field public final Q:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/util/Map<",
            "LR3/T;",
            "LU3/n$e;",
            ">;>;"
        }
    .end annotation
.end field

.field public final R:Landroid/util/SparseBooleanArray;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 15
    invoke-direct {p0}, Lz3/P$b;-><init>()V

    .line 16
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, LU3/n$d$a;->Q:Landroid/util/SparseArray;

    .line 17
    new-instance v0, Landroid/util/SparseBooleanArray;

    invoke-direct {v0}, Landroid/util/SparseBooleanArray;-><init>()V

    iput-object v0, p0, LU3/n$d$a;->R:Landroid/util/SparseBooleanArray;

    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, LU3/n$d$a;->J:Z

    .line 19
    iput-boolean v0, p0, LU3/n$d$a;->K:Z

    .line 20
    iput-boolean v0, p0, LU3/n$d$a;->L:Z

    .line 21
    iput-boolean v0, p0, LU3/n$d$a;->M:Z

    .line 22
    iput-boolean v0, p0, LU3/n$d$a;->N:Z

    .line 23
    iput-boolean v0, p0, LU3/n$d$a;->O:Z

    .line 24
    iput-boolean v0, p0, LU3/n$d$a;->P:Z

    return-void
.end method

.method public constructor <init>(LU3/n$d;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-virtual {p0, p1}, Lz3/P$b;->d(Lz3/P;)V

    .line 3
    iget-boolean v0, p1, LU3/n$d;->w0:Z

    iput-boolean v0, p0, LU3/n$d$a;->J:Z

    .line 4
    iget-boolean v0, p1, LU3/n$d;->x0:Z

    iput-boolean v0, p0, LU3/n$d$a;->K:Z

    .line 5
    iget-boolean v0, p1, LU3/n$d;->y0:Z

    iput-boolean v0, p0, LU3/n$d$a;->L:Z

    .line 6
    iget-boolean v0, p1, LU3/n$d;->z0:Z

    iput-boolean v0, p0, LU3/n$d$a;->M:Z

    .line 7
    iget-boolean v0, p1, LU3/n$d;->A0:Z

    iput-boolean v0, p0, LU3/n$d$a;->N:Z

    .line 8
    iget-boolean v0, p1, LU3/n$d;->B0:Z

    iput-boolean v0, p0, LU3/n$d$a;->O:Z

    .line 9
    iget-boolean v0, p1, LU3/n$d;->C0:Z

    iput-boolean v0, p0, LU3/n$d$a;->P:Z

    .line 10
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    const/4 v1, 0x0

    .line 11
    :goto_0
    iget-object v2, p1, LU3/n$d;->D0:Landroid/util/SparseArray;

    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    move-result v3

    if-ge v1, v3, :cond_0

    .line 12
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v3

    new-instance v4, Ljava/util/HashMap;

    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map;

    invoke-direct {v4, v2}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    invoke-virtual {v0, v3, v4}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 13
    :cond_0
    iput-object v0, p0, LU3/n$d$a;->Q:Landroid/util/SparseArray;

    .line 14
    iget-object p1, p1, LU3/n$d;->E0:Landroid/util/SparseBooleanArray;

    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->clone()Landroid/util/SparseBooleanArray;

    move-result-object p1

    iput-object p1, p0, LU3/n$d$a;->R:Landroid/util/SparseBooleanArray;

    return-void
.end method


# virtual methods
.method public final a(Lz3/O;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lz3/P$b;->H:Ljava/util/HashMap;

    .line 2
    .line 3
    iget-object v0, p1, Lz3/O;->a:Lz3/N;

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final b()Lz3/P;
    .locals 1

    .line 1
    new-instance v0, LU3/n$d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LU3/n$d;-><init>(LU3/n$d$a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final c()Lz3/P$b;
    .locals 0

    .line 1
    invoke-super {p0}, Lz3/P$b;->c()Lz3/P$b;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final f(Ljava/util/Set;)Lz3/P$b;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lz3/P$b;->f(Ljava/util/Set;)Lz3/P$b;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final g(II)Lz3/P$b;
    .locals 0

    .line 1
    iput p1, p0, Lz3/P$b;->a:I

    .line 2
    .line 3
    iput p2, p0, Lz3/P$b;->b:I

    .line 4
    .line 5
    return-object p0
.end method

.method public final h(IZ)Lz3/P$b;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lz3/P$b;->h(IZ)Lz3/P$b;

    .line 2
    .line 3
    .line 4
    return-object p0
.end method
