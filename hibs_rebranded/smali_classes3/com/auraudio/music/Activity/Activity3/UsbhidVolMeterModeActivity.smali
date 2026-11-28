.class public Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;
    }
.end annotation


# static fields
.field public static final d:I = 0x0

.field public static final e:I = 0x1

.field public static final f:I = 0x2


# instance fields
.field public a:Landroid/widget/ListView;

.field public b:Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;

.field public c:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->c:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;)[I
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->E3()[I

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;Landroid/content/Context;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->K3(Landroid/content/Context;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;)Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->b:Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;

    .line 2
    .line 3
    return-object p0
.end method

.method private E3()[I
    .locals 1

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method private F3()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->G3()[I

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    array-length v2, v0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v2, :cond_0

    .line 13
    .line 14
    aget v4, v0, v3

    .line 15
    .line 16
    invoke-static {p0, v4}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->H3(Landroid/content/Context;I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    add-int/lit8 v3, v3, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-object v1
.end method

.method private G3()[I
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x0

    .line 4
    filled-new-array {v2, v0, v1}, [I

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public static H3(Landroid/content/Context;I)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    const-string p0, ""

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const p1, 0x7f130720

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const p1, 0x7f13071f

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const p1, 0x7f13071e

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    :goto_0
    return-object p0
.end method

.method private synthetic I3(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-virtual {p0, p3}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->D3(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic J3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private K3(Landroid/content/Context;I)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x5d

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->F3()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v2, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/lang/CharSequence;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, Landroid/widget/TextView;

    .line 31
    .line 32
    invoke-direct {v1, p1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->E3()[I

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    aget p2, v2, p2

    .line 40
    .line 41
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {v1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    const/high16 p2, 0x41200000    # 10.0f

    .line 49
    .line 50
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    invoke-virtual {v1, p1, p1, p1, p1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 55
    .line 56
    .line 57
    const/4 p1, 0x0

    .line 58
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 59
    .line 60
    .line 61
    const/high16 p1, 0x41700000    # 15.0f

    .line 62
    .line 63
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 64
    .line 65
    .line 66
    const/4 p1, -0x1

    .line 67
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 71
    .line 72
    .line 73
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 74
    .line 75
    new-instance p2, LB4/d5;

    .line 76
    .line 77
    invoke-direct {p2, v0}, LB4/d5;-><init>(LP6/A;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, LP6/A;->show()V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public static L3(Landroid/content/Context;I)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "mode"

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private synthetic lambda$onCreate$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->I3(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->lambda$onCreate$0(Z)V

    return-void
.end method

.method public static synthetic w3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->J3(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x3(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->lambda$onCreate$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->c:I

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public final D3(I)V
    .locals 2

    .line 1
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$a;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1, v1}, LZ6/n;->F1(ILZ6/q;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d005e

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    const p1, 0x7f0a07d2

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 18
    .line 19
    new-instance v0, LB4/a5;

    .line 20
    .line 21
    invoke-direct {v0, p0}, LB4/a5;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 25
    .line 26
    .line 27
    const p1, 0x7f0a094a

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Landroid/widget/TextView;

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const v1, 0x7f130721

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    const v0, 0x7f0a03e9

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Landroid/widget/ImageButton;

    .line 58
    .line 59
    const/4 v1, 0x1

    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 61
    .line 62
    .line 63
    const v1, 0x7f1300fa

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 71
    .line 72
    .line 73
    new-instance v1, LB4/b5;

    .line 74
    .line 75
    invoke-direct {v1, p0}, LB4/b5;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    const v1, 0x7f0a04b2

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Landroid/widget/ListView;

    .line 89
    .line 90
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->a:Landroid/widget/ListView;

    .line 91
    .line 92
    const/4 v2, 0x0

    .line 93
    invoke-virtual {v1, v2}, Landroid/widget/ListView;->setDivider(Landroid/graphics/drawable/Drawable;)V

    .line 94
    .line 95
    .line 96
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;

    .line 97
    .line 98
    invoke-direct {v1, p0, p0}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;Landroid/content/Context;)V

    .line 99
    .line 100
    .line 101
    iput-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->b:Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;

    .line 102
    .line 103
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->F3()Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v1, v2}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;->d(Ljava/util/List;)V

    .line 108
    .line 109
    .line 110
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->a:Landroid/widget/ListView;

    .line 111
    .line 112
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->b:Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;

    .line 113
    .line 114
    invoke-virtual {v1, v2}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 115
    .line 116
    .line 117
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->a:Landroid/widget/ListView;

    .line 118
    .line 119
    new-instance v2, LB4/c5;

    .line 120
    .line 121
    invoke-direct {v2, p0}, LB4/c5;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1, v2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 125
    .line 126
    .line 127
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    const/4 v2, 0x0

    .line 132
    if-eqz v1, :cond_0

    .line 133
    .line 134
    invoke-virtual {p1, v2}, Landroid/view/View;->setFocusable(Z)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v0, v2}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 138
    .line 139
    .line 140
    :cond_0
    const p1, 0x7f0a01ec

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    const-string v0, "mode"

    .line 155
    .line 156
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    iput p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->c:I

    .line 161
    .line 162
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
