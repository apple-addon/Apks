.class public final Lׅ/w10;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/v10;


# instance fields
.field public A:Lׅ/cx;

.field public final B:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/w10;->B:Landroid/view/View;

    .line 5
    .line 6
    return-void
.end method

.method public static В(ILandroid/view/ViewGroup;Z)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    instance-of v3, v2, Lׅ/v10;

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    move-object v3, v2

    .line 17
    check-cast v3, Lׅ/v10;

    .line 18
    .line 19
    invoke-interface {v3, p0, p2}, Lׅ/v10;->z(IZ)V

    .line 20
    .line 21
    .line 22
    :cond_0
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    check-cast v2, Landroid/view/ViewGroup;

    .line 27
    .line 28
    invoke-static {p0, v2, p2}, Lׅ/w10;->В(ILandroid/view/ViewGroup;Z)V

    .line 29
    .line 30
    .line 31
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    return-void
.end method


# virtual methods
.method public final B([I)[I
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/w10;->A:Lׅ/cx;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget v1, v0, Lׅ/cx;->B:I

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    array-length v1, p1

    .line 11
    add-int/lit8 v1, v1, -0x1

    .line 12
    .line 13
    :goto_0
    if-ltz v1, :cond_1

    .line 14
    .line 15
    aget v2, p1, v1

    .line 16
    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    add-int/lit8 v1, v1, -0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object v2, v0, Lׅ/cx;->В:[I

    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    iget v0, v0, Lׅ/cx;->B:I

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-static {v2, v3, p1, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 30
    .line 31
    .line 32
    :cond_2
    :goto_1
    return-object p1
.end method

.method public final i0(IZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/w10;->B:Landroid/view/View;

    .line 2
    .line 3
    check-cast v0, Landroid/view/ViewGroup;

    .line 4
    .line 5
    invoke-static {p1, v0, p2}, Lׅ/w10;->В(ILandroid/view/ViewGroup;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final z(IZ)V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/w10;->A:Lׅ/cx;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    goto :goto_3

    .line 8
    :cond_0
    new-instance v0, Lׅ/cx;

    .line 9
    .line 10
    const/4 v1, 0x4

    .line 11
    invoke-direct {v0, v1}, Lׅ/cx;-><init>(I)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lׅ/w10;->A:Lׅ/cx;

    .line 15
    .line 16
    :cond_1
    iget-object v1, v0, Lׅ/cx;->В:[I

    .line 17
    .line 18
    iget v2, v0, Lׅ/cx;->B:I

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    :goto_0
    const/4 v4, -0x1

    .line 22
    if-ge v3, v2, :cond_3

    .line 23
    .line 24
    aget v5, v1, v3

    .line 25
    .line 26
    if-ne v5, p1, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_3
    const/4 v3, -0x1

    .line 33
    :goto_1
    if-eq v3, v4, :cond_4

    .line 34
    .line 35
    if-nez p2, :cond_4

    .line 36
    .line 37
    invoke-virtual {v0, v3}, Lׅ/cx;->А(I)V

    .line 38
    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_4
    if-ne v3, v4, :cond_5

    .line 42
    .line 43
    if-eqz p2, :cond_5

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Lׅ/cx;->В(I)V

    .line 46
    .line 47
    .line 48
    :goto_2
    iget-object v0, p0, Lׅ/w10;->B:Landroid/view/View;

    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/view/View;->refreshDrawableState()V

    .line 51
    .line 52
    .line 53
    check-cast v0, Lׅ/v10;

    .line 54
    .line 55
    invoke-interface {v0, p1, p2}, Lׅ/v10;->i0(IZ)V

    .line 56
    .line 57
    .line 58
    :cond_5
    :goto_3
    return-void
.end method
