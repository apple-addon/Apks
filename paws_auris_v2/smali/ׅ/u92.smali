.class public final Lׅ/u92;
.super Lׅ/w60;
.source "_"


# instance fields
.field public X:I

.field public final x:Landroid/util/SparseArray;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/A;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/w60;-><init>(Landroidx/fragment/app/A;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Landroid/util/SparseArray;

    .line 5
    .line 6
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lׅ/u92;->x:Landroid/util/SparseArray;

    .line 10
    .line 11
    iput p2, p0, Lׅ/u92;->X:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final A(I)Landroidx/fragment/app/B;
    .locals 3

    .line 1
    new-instance v0, Lׅ/t92;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/t92;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroid/os/Bundle;

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-direct {v1, v2}, Landroid/os/Bundle;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const-string v2, "index"

    .line 13
    .line 14
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public final А()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/u92;->X:I

    .line 2
    .line 3
    return v0
.end method

.method public final Х(Landroid/view/ViewGroup;I)Landroidx/fragment/app/B;
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/w60;->Х(Landroid/view/ViewGroup;I)Landroidx/fragment/app/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lׅ/u92;->x:Landroid/util/SparseArray;

    .line 6
    .line 7
    move-object v1, p1

    .line 8
    check-cast v1, Lׅ/t92;

    .line 9
    .line 10
    invoke-virtual {v0, p2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-object p1
.end method
