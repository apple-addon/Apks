.class public Lׅ/ab2;
.super Lׅ/za2;
.source "_"


# instance fields
.field public Н:Lׅ/ag0;


# direct methods
.method public constructor <init>(Lׅ/fb2;Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/za2;-><init>(Lׅ/fb2;Landroid/view/WindowInsets;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lׅ/ab2;->Н:Lׅ/ag0;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public Н(Lׅ/ag0;)V
    .locals 0

    .line 1
    return-void
.end method

.method public Х()Lׅ/ag0;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ab2;->Н:Lׅ/ag0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/xa2;->А:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getMandatorySystemGestureInsets()Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lׅ/ug;->х(Landroid/graphics/Insets;)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {v0}, Lׅ/ug;->у(Landroid/graphics/Insets;)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-static {v0}, Lׅ/ug;->K(Landroid/graphics/Insets;)I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-static {v0}, Lׅ/ug;->Н(Landroid/graphics/Insets;)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-static {v1, v2, v3, v0}, Lׅ/ag0;->В(IIII)Lׅ/ag0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lׅ/ab2;->Н:Lׅ/ag0;

    .line 32
    .line 33
    :cond_0
    iget-object v0, p0, Lׅ/ab2;->Н:Lׅ/ag0;

    .line 34
    .line 35
    return-object v0
.end method
