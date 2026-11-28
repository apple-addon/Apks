.class public Lׅ/c4;
.super Lׅ/a61;
.source "_"


# instance fields
.field public final synthetic H:I

.field public K:[Lׅ/jl0;

.field public final P:Ljava/lang/Object;

.field public final y:Lׅ/u62;

.field public final Р:Lׅ/od;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/u62;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/c4;->H:I

    .line 4
    invoke-direct {p0, p2}, Lׅ/c4;-><init>(Lׅ/u62;)V

    .line 5
    iput-object p1, p0, Lׅ/c4;->P:Ljava/lang/Object;

    .line 6
    sget-object p2, Lׅ/od;->у:[Ljava/lang/StackTraceElement;

    .line 7
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p1

    check-cast p1, Lׅ/od;

    .line 8
    iput-object p1, p0, Lׅ/c4;->Р:Lׅ/od;

    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/widget/app/AlertDialogActivity;Lׅ/d4;Lׅ/u62;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/c4;->H:I

    iput-object p2, p0, Lׅ/c4;->P:Ljava/lang/Object;

    .line 9
    invoke-direct {p0, p3}, Lׅ/c4;-><init>(Lׅ/u62;)V

    .line 10
    sget-object p2, Lׅ/od;->у:[Ljava/lang/StackTraceElement;

    .line 11
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p1

    check-cast p1, Lׅ/od;

    .line 12
    iput-object p1, p0, Lׅ/c4;->Р:Lׅ/od;

    return-void
.end method

.method public constructor <init>(Lׅ/u62;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lׅ/c4;->y:Lׅ/u62;

    .line 3
    sget-object p1, Lׅ/kx1;->В:Landroid/graphics/Rect;

    return-void
.end method

.method public static final C([JLandroid/database/Cursor;)V
    .locals 7

    .line 1
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    goto :goto_2

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    const-wide/16 v1, 0x0

    .line 7
    .line 8
    if-eqz p1, :cond_3

    .line 9
    .line 10
    invoke-interface {p1}, Landroid/database/Cursor;->isClosed()Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-nez v3, :cond_3

    .line 15
    .line 16
    array-length v3, p0

    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_0
    if-ge v4, v3, :cond_2

    .line 19
    .line 20
    aget-wide v5, p0, v4

    .line 21
    .line 22
    long-to-int v6, v5

    .line 23
    :try_start_0
    invoke-interface {p1, v6}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    if-eqz v5, :cond_1

    .line 28
    .line 29
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 30
    .line 31
    .line 32
    move-result-wide v5

    .line 33
    aput-wide v5, p0, v4

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    aput-wide v1, p0, v4
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catch_0
    aput-wide v1, p0, v4

    .line 40
    .line 41
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    :goto_2
    return-void

    .line 45
    :cond_3
    array-length p1, p0

    .line 46
    invoke-static {p0, v0, p1, v1, v2}, Ljava/util/Arrays;->fill([JIIJ)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method private O(Lׅ/s51;Landroid/view/View;II)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final K(ILׅ/s51;)Z
    .locals 4

    .line 1
    iget v0, p0, Lׅ/a61;->x:I

    .line 2
    .line 3
    if-lt p1, v0, :cond_0

    .line 4
    .line 5
    const-string p2, " count="

    .line 6
    .line 7
    const-string v1, " me="

    .line 8
    .line 9
    const-string v2, "bad pos="

    .line 10
    .line 11
    invoke-static {p1, v0, v2, p2, v1}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string p2, "PowerListItemProviderWithTypes"

    .line 23
    .line 24
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    return p1

    .line 29
    :cond_0
    invoke-virtual {p0, p1}, Lׅ/c4;->o(I)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v1, p2, Lׅ/s51;->A:Landroid/view/View;

    .line 34
    .line 35
    iget-object v2, p0, Lׅ/c4;->y:Lׅ/u62;

    .line 36
    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {v2, v0}, Lׅ/u62;->B(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lׅ/c4;->о(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v2, v1}, Lׅ/u62;->В(Landroid/view/View;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    iget v3, p2, Lׅ/s51;->А:I

    .line 54
    .line 55
    if-eq v3, v0, :cond_2

    .line 56
    .line 57
    invoke-virtual {p2}, Lׅ/s51;->Х()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v0}, Lׅ/u62;->B(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-nez v1, :cond_2

    .line 65
    .line 66
    invoke-virtual {p0, v0}, Lׅ/c4;->о(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v2, v1}, Lׅ/u62;->В(Landroid/view/View;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    :goto_0
    invoke-virtual {p0, p2, v1, v0, p1}, Lׅ/c4;->О(Lׅ/s51;Landroid/view/View;II)V

    .line 74
    .line 75
    .line 76
    iput-object v1, p2, Lׅ/s51;->A:Landroid/view/View;

    .line 77
    .line 78
    iput v0, p2, Lׅ/s51;->А:I

    .line 79
    .line 80
    iput p1, p2, Lׅ/s51;->В:I

    .line 81
    .line 82
    const/4 p1, 0x1

    .line 83
    return p1
.end method

.method public o(I)I
    .locals 2

    .line 1
    iget v0, p0, Lׅ/c4;->H:I

    .line 2
    .line 3
    const v1, 0x7f04006e

    .line 4
    .line 5
    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    const/4 v0, -0x4

    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const v1, 0x7f0d0140

    .line 14
    .line 15
    .line 16
    :goto_0
    return v1

    .line 17
    :pswitch_0
    iget-object v0, p0, Lׅ/c4;->P:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lׅ/d4;

    .line 20
    .line 21
    if-ltz p1, :cond_3

    .line 22
    .line 23
    iget-object v1, v0, Lׅ/d4;->u:Ljava/util/ArrayList;

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-static {p1, v1}, Lkotlin/collections/CollectionsKt;->Р(ILjava/util/List;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lׅ/d31;

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    iget p1, p1, Lׅ/d31;->В:I

    .line 36
    .line 37
    move v1, p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/4 p1, 0x0

    .line 40
    const/4 v1, 0x0

    .line 41
    :goto_1
    iget p1, v0, Lׅ/d4;->q:I

    .line 42
    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    move v1, p1

    .line 47
    :cond_3
    :goto_2
    return v1

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public Н(II)Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/c4;->H:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lׅ/a61;->Н(II)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :pswitch_0
    invoke-virtual {p0, p2}, Lׅ/c4;->o(I)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-ne p2, p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    return p1

    .line 21
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public О(Lׅ/s51;Landroid/view/View;II)V
    .locals 6

    .line 1
    iget p1, p0, Lׅ/c4;->H:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object p1, p0, Lׅ/c4;->P:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, Lׅ/d4;

    .line 10
    .line 11
    if-ltz p4, :cond_4

    .line 12
    .line 13
    const-string p3, "null cannot be cast to non-null type com.maxmpz.widget.app.AlertDialogCheckableBindable"

    .line 14
    .line 15
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    move-object v0, p2

    .line 19
    check-cast v0, Lׅ/b4;

    .line 20
    .line 21
    iget-object p2, p1, Lׅ/d4;->r:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-virtual {p2, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    move-object v2, p2

    .line 28
    check-cast v2, Ljava/lang/CharSequence;

    .line 29
    .line 30
    iget-object p2, p1, Lׅ/d4;->u:Ljava/util/ArrayList;

    .line 31
    .line 32
    if-eqz p2, :cond_0

    .line 33
    .line 34
    invoke-virtual {p2, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Lׅ/d31;

    .line 39
    .line 40
    :goto_0
    move-object v3, p2

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    const/4 p2, 0x0

    .line 43
    goto :goto_0

    .line 44
    :goto_1
    iget-boolean v4, p1, Lׅ/d4;->v:Z

    .line 45
    .line 46
    iget p2, p1, Lׅ/d4;->t:I

    .line 47
    .line 48
    if-eq p2, p4, :cond_3

    .line 49
    .line 50
    iget-object p1, p1, Lׅ/d4;->s:[Z

    .line 51
    .line 52
    const/4 p2, 0x0

    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    aget-boolean p1, p1, p4

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_1
    const/4 p1, 0x0

    .line 59
    :goto_2
    if-eqz p1, :cond_2

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_2
    const/4 v5, 0x0

    .line 63
    :goto_3
    move v1, p4

    .line 64
    goto :goto_5

    .line 65
    :cond_3
    :goto_4
    const/4 p2, 0x1

    .line 66
    const/4 v5, 0x1

    .line 67
    goto :goto_3

    .line 68
    :goto_5
    invoke-interface/range {v0 .. v5}, Lׅ/b4;->q0(ILjava/lang/CharSequence;Lׅ/d31;ZZ)V

    .line 69
    .line 70
    .line 71
    :cond_4
    return-void

    .line 72
    nop

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public о(I)Landroid/view/View;
    .locals 4

    .line 1
    iget v0, p0, Lׅ/c4;->H:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/c4;->Р:Lׅ/od;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    const v0, 0x7f0d0140

    .line 11
    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    const p1, 0x7f04007d

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p1, v2, v3}, Lׅ/od;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const v0, 0x7f0d0143

    .line 24
    .line 25
    .line 26
    if-ne p1, v0, :cond_1

    .line 27
    .line 28
    const p1, 0x7f04007a

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, p1, v2, v3}, Lׅ/od;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const v0, 0x7f0d0141

    .line 37
    .line 38
    .line 39
    if-ne p1, v0, :cond_2

    .line 40
    .line 41
    const p1, 0x7f040077

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, p1, v2, v3}, Lׅ/od;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const v0, 0x7f0d0142

    .line 50
    .line 51
    .line 52
    if-ne p1, v0, :cond_3

    .line 53
    .line 54
    new-instance p1, Lcom/maxmpz/widget/base/NonOverlappingView;

    .line 55
    .line 56
    iget-object v0, p0, Lׅ/c4;->P:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Landroid/content/Context;

    .line 59
    .line 60
    invoke-direct {p1, v0}, Lcom/maxmpz/widget/base/NonOverlappingView;-><init>(Landroid/content/Context;)V

    .line 61
    .line 62
    .line 63
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 64
    .line 65
    .line 66
    move-result-wide v0

    .line 67
    const v2, 0xffffff

    .line 68
    .line 69
    .line 70
    int-to-double v2, v2

    .line 71
    mul-double v0, v0, v2

    .line 72
    .line 73
    double-to-int v0, v0

    .line 74
    const/high16 v1, -0x1000000

    .line 75
    .line 76
    or-int/2addr v0, v1

    .line 77
    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    invoke-virtual {v1, p1, v2, v3}, Lׅ/od;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    :goto_0
    return-object p1

    .line 86
    :pswitch_0
    invoke-virtual {v1, p1, v2, v3}, Lׅ/od;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    return-object p1

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
