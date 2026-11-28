.class public final Lׅ/mt0;
.super Landroid/widget/BaseAdapter;
.source "_"


# instance fields
.field public final A:Landroid/view/LayoutInflater;

.field public B:I

.field public final А:Z

.field public final В:Lׅ/ot0;

.field public final х:I


# direct methods
.method public constructor <init>(Lׅ/ot0;Landroid/view/LayoutInflater;ZI)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lׅ/mt0;->B:I

    .line 6
    .line 7
    iput-boolean p3, p0, Lׅ/mt0;->А:Z

    .line 8
    .line 9
    iput-object p2, p0, Lׅ/mt0;->A:Landroid/view/LayoutInflater;

    .line 10
    .line 11
    iput-object p1, p0, Lׅ/mt0;->В:Lׅ/ot0;

    .line 12
    .line 13
    iput p4, p0, Lׅ/mt0;->х:I

    .line 14
    .line 15
    invoke-virtual {p0}, Lׅ/mt0;->В()V

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final B(I)Lׅ/tt0;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/mt0;->А:Z

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/mt0;->В:Lׅ/ot0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, Lׅ/ot0;->y()V

    .line 8
    .line 9
    .line 10
    iget-object v0, v1, Lׅ/ot0;->P:Ljava/util/ArrayList;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v1}, Lׅ/ot0;->K()Ljava/util/ArrayList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :goto_0
    iget v1, p0, Lׅ/mt0;->B:I

    .line 18
    .line 19
    if-ltz v1, :cond_1

    .line 20
    .line 21
    if-lt p1, v1, :cond_1

    .line 22
    .line 23
    add-int/lit8 p1, p1, 0x1

    .line 24
    .line 25
    :cond_1
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lׅ/tt0;

    .line 30
    .line 31
    return-object p1
.end method

.method public final getCount()I
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/mt0;->А:Z

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/mt0;->В:Lׅ/ot0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, Lׅ/ot0;->y()V

    .line 8
    .line 9
    .line 10
    iget-object v0, v1, Lׅ/ot0;->P:Ljava/util/ArrayList;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v1}, Lׅ/ot0;->K()Ljava/util/ArrayList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    :goto_0
    iget v1, p0, Lׅ/mt0;->B:I

    .line 18
    .line 19
    if-gez v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    return v0

    .line 26
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    add-int/lit8 v0, v0, -0x1

    .line 31
    .line 32
    return v0
.end method

.method public final bridge synthetic getItem(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/mt0;->B(I)Lׅ/tt0;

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
    iget p2, p0, Lׅ/mt0;->х:I

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iget-object v1, p0, Lׅ/mt0;->A:Landroid/view/LayoutInflater;

    .line 7
    .line 8
    invoke-virtual {v1, p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Lׅ/mt0;->B(I)Lׅ/tt0;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    iget p3, p3, Lׅ/tt0;->A:I

    .line 17
    .line 18
    add-int/lit8 p1, p1, -0x1

    .line 19
    .line 20
    if-ltz p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lׅ/mt0;->B(I)Lׅ/tt0;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget p1, p1, Lׅ/tt0;->A:I

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move p1, p3

    .line 30
    :goto_0
    if-nez p2, :cond_2

    .line 31
    .line 32
    iget-object p2, p0, Lׅ/mt0;->В:Lׅ/ot0;

    .line 33
    .line 34
    invoke-virtual {p2}, Lׅ/ot0;->Н()Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    const/4 p1, 0x0

    .line 39
    throw p1

    .line 40
    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    .line 41
    .line 42
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 43
    .line 44
    .line 45
    throw p1
.end method

.method public final notifyDataSetChanged()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/mt0;->В()V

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
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/mt0;->В:Lׅ/ot0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ot0;->b:Lׅ/tt0;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/ot0;->y()V

    .line 8
    .line 9
    .line 10
    iget-object v0, v0, Lׅ/ot0;->P:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x0

    .line 17
    :goto_0
    if-ge v3, v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    check-cast v4, Lׅ/tt0;

    .line 24
    .line 25
    if-ne v4, v1, :cond_0

    .line 26
    .line 27
    iput v3, p0, Lׅ/mt0;->B:I

    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v0, -0x1

    .line 34
    iput v0, p0, Lׅ/mt0;->B:I

    .line 35
    .line 36
    return-void
.end method
