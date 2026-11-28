.class public final Lׅ/r7;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/w7;
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public A:Lׅ/s7;

.field public B:Lׅ/b4;

.field public X:Ljava/lang/CharSequence;

.field public final synthetic x:Landroidx/appcompat/widget/B;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/r7;->x:Landroidx/appcompat/widget/B;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final A(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    const-string p1, "AppCompatSpinner"

    .line 2
    .line 3
    const-string v0, "Cannot set popup background for MODE_DIALOG, ignoring"

    .line 4
    .line 5
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final B()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final K(Landroid/widget/ListAdapter;)V
    .locals 0

    .line 1
    check-cast p1, Lׅ/s7;

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/r7;->A:Lׅ/s7;

    .line 4
    .line 5
    return-void
.end method

.method public final X(I)V
    .locals 1

    .line 1
    const-string p1, "AppCompatSpinner"

    .line 2
    .line 3
    const-string v0, "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring"

    .line 4
    .line 5
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final dismiss()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/r7;->B:Lׅ/b4;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/z6;->dismiss()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lׅ/r7;->B:Lׅ/b4;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final isShowing()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/r7;->B:Lׅ/b4;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    .line 1
    iget-object p1, p0, Lׅ/r7;->x:Landroidx/appcompat/widget/B;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getOnItemClickListener()Landroid/widget/AdapterView$OnItemClickListener;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/r7;->A:Lׅ/s7;

    .line 13
    .line 14
    invoke-virtual {v0, p2}, Lׅ/s7;->getItemId(I)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {p1, v2, p2, v0, v1}, Landroid/widget/AdapterView;->performItemClick(Landroid/view/View;IJ)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0}, Lׅ/r7;->dismiss()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final x(I)V
    .locals 1

    .line 1
    const-string p1, "AppCompatSpinner"

    .line 2
    .line 3
    const-string v0, "Cannot set horizontal offset for MODE_DIALOG, ignoring"

    .line 4
    .line 5
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final y(II)V
    .locals 2

    .line 1
    iget-object p1, p0, Lׅ/r7;->A:Lׅ/s7;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Lׅ/a4;

    .line 7
    .line 8
    iget-object p2, p0, Lׅ/r7;->x:Landroidx/appcompat/widget/B;

    .line 9
    .line 10
    iget-object v0, p2, Landroidx/appcompat/widget/B;->A:Landroid/content/Context;

    .line 11
    .line 12
    invoke-direct {p1, v0}, Lׅ/a4;-><init>(Landroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p1, Lׅ/a4;->X:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lׅ/w3;

    .line 18
    .line 19
    iget-object v1, p0, Lׅ/r7;->X:Ljava/lang/CharSequence;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    iput-object v1, v0, Lׅ/w3;->A:Ljava/lang/CharSequence;

    .line 24
    .line 25
    :cond_1
    iget-object v1, p0, Lׅ/r7;->A:Lׅ/s7;

    .line 26
    .line 27
    invoke-virtual {p2}, Landroid/widget/AdapterView;->getSelectedItemPosition()I

    .line 28
    .line 29
    .line 30
    iput-object v1, v0, Lׅ/w3;->X:Ljava/lang/Object;

    .line 31
    .line 32
    iput-object p0, v0, Lׅ/w3;->x:Landroid/content/DialogInterface$OnClickListener;

    .line 33
    .line 34
    const/4 p2, 0x1

    .line 35
    iput-boolean p2, v0, Lׅ/w3;->y:Z

    .line 36
    .line 37
    invoke-virtual {p1}, Lׅ/a4;->В()Lׅ/b4;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object p1, p0, Lׅ/r7;->B:Lׅ/b4;

    .line 42
    .line 43
    iget-object p1, p1, Lׅ/b4;->K:Lׅ/z3;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    const/4 p1, 0x0

    .line 49
    throw p1
.end method

.method public final А(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/r7;->X:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-void
.end method

.method public final В()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final К()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/r7;->X:Ljava/lang/CharSequence;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Х(I)V
    .locals 1

    .line 1
    const-string p1, "AppCompatSpinner"

    .line 2
    .line 3
    const-string v0, "Cannot set vertical offset for MODE_DIALOG, ignoring"

    .line 4
    .line 5
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final у()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method
