.class public final Lׅ/qk0;
.super Landroid/widget/BaseAdapter;
.source "_"


# instance fields
.field public final synthetic B:Lׅ/rk0;

.field public В:I


# direct methods
.method public constructor <init>(Lׅ/rk0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/qk0;->B:Lׅ/rk0;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    iput p1, p0, Lׅ/qk0;->В:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/qk0;->В()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final B(I)Lׅ/ys0;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/qk0;->B:Lׅ/rk0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/rk0;->X:Lׅ/ts0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lׅ/ts0;->y()V

    .line 6
    .line 7
    .line 8
    iget-object v1, v1, Lׅ/ts0;->P:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget v0, p0, Lׅ/qk0;->В:I

    .line 14
    .line 15
    if-ltz v0, :cond_0

    .line 16
    .line 17
    if-lt p1, v0, :cond_0

    .line 18
    .line 19
    add-int/lit8 p1, p1, 0x1

    .line 20
    .line 21
    :cond_0
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lׅ/ys0;

    .line 26
    .line 27
    return-object p1
.end method

.method public final getCount()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/qk0;->B:Lׅ/rk0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/rk0;->X:Lׅ/ts0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lׅ/ts0;->y()V

    .line 6
    .line 7
    .line 8
    iget-object v1, v1, Lׅ/ts0;->P:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget v0, p0, Lׅ/qk0;->В:I

    .line 18
    .line 19
    if-gez v0, :cond_0

    .line 20
    .line 21
    return v1

    .line 22
    :cond_0
    add-int/lit8 v1, v1, -0x1

    .line 23
    .line 24
    return v1
.end method

.method public final bridge synthetic getItem(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/qk0;->B(I)Lׅ/ys0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final getItemId(I)J
    .locals 2

    .line 1
    int-to-long v0, p1

    .line 2
    return-wide v0
.end method

.method public final getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lׅ/qk0;->B:Lׅ/rk0;

    .line 4
    .line 5
    iget-object p2, p2, Lׅ/rk0;->A:Landroid/view/LayoutInflater;

    .line 6
    .line 7
    const v0, 0x7f040013

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p2, v0, p3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    :cond_0
    if-nez p2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lׅ/qk0;->B(I)Lׅ/ys0;

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    throw p1

    .line 22
    :cond_1
    new-instance p1, Ljava/lang/ClassCastException;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 25
    .line 26
    .line 27
    throw p1
.end method

.method public final notifyDataSetChanged()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/qk0;->В()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final В()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/qk0;->B:Lׅ/rk0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/rk0;->X:Lׅ/ts0;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lׅ/qk0;->В:I

    .line 10
    .line 11
    return-void
.end method
