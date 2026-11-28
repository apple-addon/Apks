.class public final synthetic Lׅ/bs1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:Lׅ/js1;

.field public final synthetic X:I

.field public final synthetic x:Landroid/widget/ListView;

.field public final synthetic y:I


# direct methods
.method public synthetic constructor <init>(Lׅ/js1;ILandroid/widget/ListAdapter;ILandroid/widget/ListView;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/bs1;->B:Lׅ/js1;

    .line 5
    .line 6
    iput p2, p0, Lׅ/bs1;->A:I

    .line 7
    .line 8
    iput p4, p0, Lׅ/bs1;->X:I

    .line 9
    .line 10
    iput-object p5, p0, Lׅ/bs1;->x:Landroid/widget/ListView;

    .line 11
    .line 12
    iput p6, p0, Lׅ/bs1;->y:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/bs1;->A:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/bs1;->x:Landroid/widget/ListView;

    .line 4
    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget v2, p0, Lׅ/bs1;->X:I

    .line 8
    .line 9
    add-int/lit8 v2, v2, -0x1

    .line 10
    .line 11
    if-ne v0, v2, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget v2, p0, Lׅ/bs1;->y:I

    .line 15
    .line 16
    if-le v2, v0, :cond_1

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/bs1;->B:Lׅ/js1;

    .line 19
    .line 20
    invoke-virtual {v2}, Lׅ/js1;->d()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    add-int/lit8 v2, v0, -0x1

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Landroid/widget/ListView;->smoothScrollToPosition(I)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    add-int/lit8 v2, v0, 0x1

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Landroid/widget/ListView;->smoothScrollToPosition(I)V

    .line 35
    .line 36
    .line 37
    :goto_0
    add-int/lit8 v0, v0, -0x1

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setSelection(I)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_2
    :goto_1
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->smoothScrollToPosition(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setSelection(I)V

    .line 47
    .line 48
    .line 49
    return-void
.end method
