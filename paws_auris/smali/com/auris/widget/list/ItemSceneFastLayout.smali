.class public Lcom/auris/widget/list/ItemSceneFastLayout;
.super Lcom/auris/widget/base/SceneFastLayout;
.source "_"

# interfaces
.implements Lׅ/th0;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, p1, v0, v1, v1}, Lcom/auris/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auris/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/auris/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auris/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public G0(III)V
    .locals 7

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v6, 0x0

    .line 3
    iget-object v0, p0, Lcom/auris/widget/base/SceneFastLayout;->u:Lׅ/do1;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    move v1, p1

    .line 7
    move v4, p2

    .line 8
    move v5, p3

    .line 9
    invoke-virtual/range {v0 .. v6}, Lׅ/do1;->p(IZZIIZ)I

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final Q()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auris/widget/base/SceneFastLayout;->u:Lׅ/do1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/do1;->X:I

    .line 4
    .line 5
    return v0
.end method

.method public final S0(III)Z
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auris/widget/base/SceneFastLayout;->u:Lׅ/do1;

    .line 2
    .line 3
    iget v1, v0, Lׅ/do1;->B:I

    .line 4
    .line 5
    const/4 v7, 0x0

    .line 6
    const/4 v8, 0x1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    xor-int/lit8 v6, v1, 0x1

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, 0x0

    .line 16
    move v1, p1

    .line 17
    move v4, p2

    .line 18
    move v5, p3

    .line 19
    invoke-virtual/range {v0 .. v6}, Lׅ/do1;->p(IZZIIZ)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-ne p1, v8, :cond_1

    .line 24
    .line 25
    return v8

    .line 26
    :cond_1
    return v7
.end method

.method public final Р(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/widget/base/SceneFastLayout;->u:Lׅ/do1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1, p1}, Lׅ/do1;->b(ZZ)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final о(F)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, Lcom/auris/widget/base/SceneFastLayout;->u:Lׅ/do1;

    .line 4
    .line 5
    invoke-virtual {v2, p1, v0, v0, v1}, Lׅ/do1;->r(FZIF)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
