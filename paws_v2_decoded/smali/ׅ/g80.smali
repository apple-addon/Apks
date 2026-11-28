.class public final Lׅ/g80;
.super Lׅ/c4;
.source "_"


# instance fields
.field public final synthetic p:Lcom/maxmpz/widget/player/GenresPopupListLayout;

.field public final р:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/maxmpz/widget/player/GenresPopupListLayout;Landroid/content/Context;Lׅ/u62;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/g80;->p:Lcom/maxmpz/widget/player/GenresPopupListLayout;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, Lׅ/c4;-><init>(Landroid/content/Context;Lׅ/u62;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const p2, 0x7f0f001b

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lׅ/g80;->р:[Ljava/lang/String;

    .line 18
    .line 19
    array-length p1, p1

    .line 20
    invoke-virtual {p0, p1}, Lׅ/a61;->p(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final o(I)I
    .locals 0

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const p1, 0x7f040074

    .line 4
    .line 5
    .line 6
    return p1

    .line 7
    :cond_0
    invoke-super {p0, p1}, Lׅ/c4;->o(I)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public final О(Lׅ/s51;Landroid/view/View;II)V
    .locals 8

    .line 1
    instance-of p1, p2, Lׅ/i61;

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    if-ltz p4, :cond_2

    .line 6
    .line 7
    move-object v0, p2

    .line 8
    check-cast v0, Lׅ/i61;

    .line 9
    .line 10
    instance-of p1, p2, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 11
    .line 12
    const/4 p3, 0x1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    check-cast p2, Lcom/maxmpz/widget/player/list/AAItemView;

    .line 16
    .line 17
    iput-boolean p3, p2, Lcom/maxmpz/widget/player/list/AAItemView;->W:Z

    .line 18
    .line 19
    :cond_0
    iget-object p1, p0, Lׅ/g80;->р:[Ljava/lang/String;

    .line 20
    .line 21
    aget-object v3, p1, p4

    .line 22
    .line 23
    int-to-long v1, p4

    .line 24
    iget-object p1, p0, Lׅ/g80;->p:Lcom/maxmpz/widget/player/GenresPopupListLayout;

    .line 25
    .line 26
    iget p1, p1, Lcom/maxmpz/widget/player/GenresPopupListLayout;->C0:I

    .line 27
    .line 28
    if-ne p4, p1, :cond_1

    .line 29
    .line 30
    const/4 v7, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p3, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    :goto_0
    const/4 v4, 0x0

    .line 35
    const/4 v6, 0x0

    .line 36
    move v5, p4

    .line 37
    invoke-interface/range {v0 .. v7}, Lׅ/i61;->r(JLjava/lang/String;Ljava/lang/String;IIZ)V

    .line 38
    .line 39
    .line 40
    :cond_2
    return-void
.end method
