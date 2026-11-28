.class public final Lׅ/sn1;
.super Lׅ/c4;
.source "_"

# interfaces
.implements Lׅ/u51;


# instance fields
.field public final p:Ljava/util/ArrayList;

.field public О:Z

.field public final р:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/dialogs/SelectAlbumArtActivity;Lׅ/u62;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/c4;-><init>(Landroid/content/Context;Lׅ/u62;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/ArrayList;

    .line 5
    .line 6
    const/16 p2, 0xa

    .line 7
    .line 8
    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/sn1;->р:Ljava/util/ArrayList;

    .line 12
    .line 13
    new-instance p1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lׅ/sn1;->p:Ljava/util/ArrayList;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/sn1;->p:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-lez v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/a61;->B:Lׅ/cr;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1, p0}, Lׅ/cr;->В(Lׅ/a61;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    iget-object v2, p0, Lׅ/sn1;->р:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v1}, Lׅ/sn1;->c(Lׅ/cr;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final c(Lׅ/cr;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/sn1;->О:Z

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/sn1;->р:Ljava/util/ArrayList;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0, v0}, Lׅ/a61;->p(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, p0}, Lׅ/cr;->B(Lׅ/c4;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lׅ/sn1;->p:Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    iput-boolean p1, p0, Lׅ/sn1;->О:Z

    .line 27
    .line 28
    return-void
.end method

.method public final o(I)I
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    const p1, 0x7f040076

    .line 4
    .line 5
    .line 6
    return p1

    .line 7
    :cond_0
    const/4 v0, -0x4

    .line 8
    if-ne p1, v0, :cond_1

    .line 9
    .line 10
    const p1, 0x7f04006d

    .line 11
    .line 12
    .line 13
    return p1

    .line 14
    :cond_1
    invoke-super {p0, p1}, Lׅ/c4;->o(I)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public final О(Lׅ/s51;Landroid/view/View;II)V
    .locals 2

    .line 1
    instance-of p1, p2, Lׅ/d61;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p2

    .line 6
    check-cast p1, Lׅ/d61;

    .line 7
    .line 8
    invoke-interface {p1, p4}, Lׅ/d61;->A(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 p1, -0x4

    .line 12
    if-ne p4, p1, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    if-ltz p4, :cond_3

    .line 16
    .line 17
    iget-object p1, p0, Lׅ/sn1;->р:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lׅ/on1;

    .line 24
    .line 25
    const p3, 0x7f0d01de

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    check-cast p3, Lcom/maxmpz/widget/player/list/AAImageView;

    .line 33
    .line 34
    iget-object p4, p1, Lׅ/on1;->В:Landroid/graphics/Bitmap;

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-virtual {p3, p4, v1, v0}, Lcom/maxmpz/widget/player/list/AAImageView;->F0(Landroid/graphics/Bitmap;IZ)V

    .line 39
    .line 40
    .line 41
    const p3, 0x7f0d001d

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Lcom/maxmpz/widget/base/FastTextView;

    .line 49
    .line 50
    iget-object p3, p1, Lׅ/on1;->B:Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result p3

    .line 56
    if-nez p3, :cond_2

    .line 57
    .line 58
    iget-object p1, p1, Lׅ/on1;->B:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    const/16 p1, 0x8

    .line 68
    .line 69
    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    :cond_3
    :goto_0
    return-void
.end method

.method public final Р()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/sn1;->A()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final С(Landroid/graphics/Bitmap;Ljava/lang/String;Z)V
    .locals 1

    .line 1
    new-instance v0, Lׅ/on1;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lׅ/on1;->В:Landroid/graphics/Bitmap;

    .line 7
    .line 8
    iput-object p2, v0, Lׅ/on1;->B:Ljava/lang/String;

    .line 9
    .line 10
    iput-boolean p3, v0, Lׅ/on1;->А:Z

    .line 11
    .line 12
    iget-object p1, p0, Lׅ/a61;->B:Lׅ/cr;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1, p0}, Lׅ/cr;->В(Lׅ/a61;)Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    iget-object p2, p0, Lׅ/sn1;->р:Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lׅ/sn1;->c(Lׅ/cr;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object p1, p0, Lׅ/sn1;->p:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final р()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lׅ/a61;->p(I)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lׅ/sn1;->p:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
