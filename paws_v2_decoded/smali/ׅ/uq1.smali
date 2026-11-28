.class public final Lׅ/uq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# instance fields
.field public final synthetic A:Landroid/widget/ListView;

.field public B:Z

.field public final synthetic X:Landroid/preference/Preference;

.field public final synthetic x:I

.field public final synthetic y:Lׅ/yq1;


# direct methods
.method public constructor <init>(Lׅ/yq1;Landroid/widget/ListView;Landroid/preference/Preference;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/uq1;->y:Lׅ/yq1;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/uq1;->A:Landroid/widget/ListView;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/uq1;->X:Landroid/preference/Preference;

    .line 9
    .line 10
    iput p4, p0, Lׅ/uq1;->x:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onPreDraw()Z
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/uq1;->A:Landroid/widget/ListView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/uq1;->y:Lׅ/yq1;

    .line 10
    .line 11
    iget-boolean v2, v2, Lׅ/yq1;->с:Z

    .line 12
    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    iget-object v2, p0, Lׅ/uq1;->X:Landroid/preference/Preference;

    .line 16
    .line 17
    invoke-static {v1, v2}, Lׅ/yq1;->K(Landroid/widget/ListAdapter;Landroid/preference/Preference;)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, -0x1

    .line 23
    :goto_0
    const/4 v2, 0x1

    .line 24
    if-gez v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 31
    .line 32
    .line 33
    return v2

    .line 34
    :cond_1
    iget-boolean v3, p0, Lׅ/uq1;->B:Z

    .line 35
    .line 36
    const/4 v4, 0x0

    .line 37
    if-nez v3, :cond_2

    .line 38
    .line 39
    iput-boolean v2, p0, Lׅ/uq1;->B:Z

    .line 40
    .line 41
    iget v2, p0, Lׅ/uq1;->x:I

    .line 42
    .line 43
    invoke-virtual {v0, v1, v2}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 44
    .line 45
    .line 46
    return v4

    .line 47
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v3, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    sub-int v3, v1, v3

    .line 59
    .line 60
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    if-eqz v3, :cond_3

    .line 65
    .line 66
    invoke-virtual {v3}, Landroid/view/View;->getBottom()I

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    sub-int/2addr v6, v7

    .line 79
    if-le v5, v6, :cond_3

    .line 80
    .line 81
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    sub-int/2addr v2, v5

    .line 90
    invoke-virtual {v0}, Landroid/view/View;->getPaddingBottom()I

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    sub-int/2addr v2, v5

    .line 95
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    sub-int/2addr v2, v3

    .line 100
    invoke-static {v4, v2}, Ljava/lang/Math;->max(II)I

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    invoke-virtual {v0, v1, v2}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 105
    .line 106
    .line 107
    return v4

    .line 108
    :cond_3
    return v2
.end method
