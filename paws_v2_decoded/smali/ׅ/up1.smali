.class public final synthetic Lׅ/up1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:Lׅ/ni;

.field public final synthetic X:Landroid/preference/Preference;

.field public final synthetic x:Lׅ/zp1;

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lׅ/ni;ILandroid/preference/Preference;Lׅ/zp1;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/up1;->B:Lׅ/ni;

    .line 5
    .line 6
    iput p2, p0, Lׅ/up1;->A:I

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/up1;->X:Landroid/preference/Preference;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/up1;->x:Lׅ/zp1;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/up1;->y:Ljava/lang/Object;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lׅ/up1;->A:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lׅ/up1;->B:Lׅ/ni;

    .line 8
    .line 9
    invoke-interface {v1, v0}, Lkotlin/reflect/KMutableProperty0;->set(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lׅ/up1;->X:Landroid/preference/Preference;

    .line 13
    .line 14
    iget-object v1, p0, Lׅ/up1;->x:Lׅ/zp1;

    .line 15
    .line 16
    if-eqz v0, :cond_5

    .line 17
    .line 18
    invoke-virtual {v1}, Lׅ/yq1;->P()Landroid/widget/ListView;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    goto :goto_1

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
    goto :goto_1

    .line 32
    :cond_1
    invoke-static {v3, v0}, Lׅ/yq1;->K(Landroid/widget/ListAdapter;Landroid/preference/Preference;)I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-gez v3, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    invoke-virtual {v2}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    sub-int v4, v3, v4

    .line 44
    .line 45
    if-ltz v4, :cond_3

    .line 46
    .line 47
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-ge v4, v5, :cond_3

    .line 52
    .line 53
    invoke-virtual {v2, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    goto :goto_0

    .line 58
    :cond_3
    const/4 v4, 0x0

    .line 59
    :goto_0
    if-nez v4, :cond_4

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_4
    new-instance v5, Lׅ/mo1;

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/preference/Preference;->getKey()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-virtual {v4}, Landroid/view/View;->getTop()I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    sub-int/2addr v4, v2

    .line 77
    invoke-direct {v5, v0, v6, v3, v4}, Lׅ/mo1;-><init>(Landroid/preference/Preference;Ljava/lang/String;II)V

    .line 78
    .line 79
    .line 80
    iput-object v5, v1, Lׅ/no1;->u:Lׅ/mo1;

    .line 81
    .line 82
    :cond_5
    :goto_1
    iget-object v1, v1, Lׅ/zp1;->Y:Lׅ/jp1;

    .line 83
    .line 84
    iget-object v2, p0, Lׅ/up1;->y:Ljava/lang/Object;

    .line 85
    .line 86
    invoke-virtual {v1, v0, v2}, Lׅ/jp1;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 90
    .line 91
    return-object v0
.end method
