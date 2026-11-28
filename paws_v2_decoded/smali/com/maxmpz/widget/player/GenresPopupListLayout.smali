.class public Lcom/maxmpz/widget/player/GenresPopupListLayout;
.super Lׅ/be;
.source "_"


# instance fields
.field public final C0:I

.field public D0:Lׅ/X;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/player/GenresPopupListLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/be;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 p1, -0x1

    .line 3
    iput p1, p0, Lcom/maxmpz/widget/player/GenresPopupListLayout;->C0:I

    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Lׅ/be;->y0:Z

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lׅ/be;->x0:Z

    return-void
.end method


# virtual methods
.method public final L1(Landroid/content/Context;Lׅ/u62;Lׅ/ae;)Lׅ/c4;
    .locals 0

    .line 1
    new-instance p3, Lׅ/g80;

    .line 2
    .line 3
    invoke-direct {p3, p0, p1, p2}, Lׅ/g80;-><init>(Lcom/maxmpz/widget/player/GenresPopupListLayout;Landroid/content/Context;Lׅ/u62;)V

    .line 4
    .line 5
    .line 6
    return-object p3
.end method

.method public final onItemClick(Lׅ/s51;)V
    .locals 4

    .line 1
    iget v0, p1, Lׅ/s51;->В:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/be;->j0:Lׅ/c4;

    .line 4
    .line 5
    check-cast v1, Lׅ/g80;

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-ltz v0, :cond_2

    .line 10
    .line 11
    iget v2, v1, Lׅ/a61;->x:I

    .line 12
    .line 13
    if-ge v0, v2, :cond_2

    .line 14
    .line 15
    iget-object v3, p0, Lcom/maxmpz/widget/player/GenresPopupListLayout;->D0:Lׅ/X;

    .line 16
    .line 17
    if-eqz v3, :cond_2

    .line 18
    .line 19
    if-ltz v0, :cond_1

    .line 20
    .line 21
    if-lt v0, v2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v1, v1, Lׅ/g80;->р:[Ljava/lang/String;

    .line 25
    .line 26
    aget-object v0, v1, v0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 30
    :goto_1
    iget-object v1, v3, Lׅ/X;->A:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v1, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;

    .line 33
    .line 34
    sget v2, Lcom/maxmpz/audioplayer/dialogs/EditTagActivity;->s:I

    .line 35
    .line 36
    const v2, 0x7f0d0253

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lcom/maxmpz/widget/base/EditText;

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    invoke-super {p0, p1}, Lׅ/be;->onItemClick(Lׅ/s51;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
