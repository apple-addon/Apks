.class public final synthetic Lׅ/hr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:Lׅ/ni;

.field public final synthetic X:Landroid/preference/Preference;

.field public final synthetic x:Lׅ/nr1;

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lׅ/ni;ILandroid/preference/Preference;Lׅ/nr1;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/hr1;->B:Lׅ/ni;

    .line 5
    .line 6
    iput p2, p0, Lׅ/hr1;->A:I

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/hr1;->X:Landroid/preference/Preference;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/hr1;->x:Lׅ/nr1;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/hr1;->y:Ljava/lang/Object;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lׅ/hr1;->A:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lׅ/hr1;->B:Lׅ/ni;

    .line 8
    .line 9
    invoke-interface {v1, v0}, Lkotlin/reflect/KMutableProperty0;->set(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lׅ/hr1;->X:Landroid/preference/Preference;

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/hr1;->x:Lׅ/nr1;

    .line 15
    .line 16
    if-eqz v0, :cond_7

    .line 17
    .line 18
    invoke-virtual {v1}, Lׅ/js1;->Н()Landroid/widget/ListView;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    goto :goto_3

    .line 25
    :cond_0
    invoke-virtual {v2}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    goto :goto_3

    .line 32
    :cond_1
    invoke-interface {v3}, Landroid/widget/Adapter;->getCount()I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    const/4 v5, 0x0

    .line 37
    :goto_0
    if-ge v5, v4, :cond_3

    .line 38
    .line 39
    invoke-interface {v3, v5}, Landroid/widget/Adapter;->getItem(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    if-ne v6, v0, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    const/4 v5, -0x1

    .line 50
    :goto_1
    if-gez v5, :cond_4

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    invoke-virtual {v2}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    sub-int v3, v5, v3

    .line 58
    .line 59
    if-ltz v3, :cond_5

    .line 60
    .line 61
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    if-ge v3, v4, :cond_5

    .line 66
    .line 67
    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    goto :goto_2

    .line 72
    :cond_5
    const/4 v3, 0x0

    .line 73
    :goto_2
    if-nez v3, :cond_6

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_6
    new-instance v4, Lׅ/aq1;

    .line 77
    .line 78
    invoke-virtual {v0}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    sub-int/2addr v3, v2

    .line 91
    invoke-direct {v4, v0, v6, v5, v3}, Lׅ/aq1;-><init>(Landroid/preference/Preference;Ljava/lang/String;II)V

    .line 92
    .line 93
    .line 94
    iput-object v4, v1, Lׅ/bq1;->s:Lׅ/aq1;

    .line 95
    .line 96
    :cond_7
    :goto_3
    iget-object v1, v1, Lׅ/nr1;->V:Lׅ/yq1;

    .line 97
    .line 98
    iget-object v2, p0, Lׅ/hr1;->y:Ljava/lang/Object;

    .line 99
    .line 100
    invoke-virtual {v1, v0, v2}, Lׅ/yq1;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 104
    .line 105
    return-object v0
.end method
