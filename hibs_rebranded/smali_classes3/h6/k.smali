.class public Lh6/k;
.super LM6/y;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh6/k$b;
    }
.end annotation


# instance fields
.field public a:Lh6/i;

.field public b:Lh6/j;

.field public c:Lh6/l;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/TextView;

.field public g:Lcom/auraudio/music/ui/widgets/ChildViewPager;

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/widget/TextView;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/y;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t1(Lh6/k;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lh6/k;->h:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic u1(Lh6/k;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lh6/k;->h:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic w1(Lh6/k;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lh6/k;->d:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x1(Lh6/k;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lh6/k;->e:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic y1(Lh6/k;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lh6/k;->f:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final A1()V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lh6/k$a;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lh6/k$a;-><init>(Lh6/k;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->updateDownloadedAudios(Lc6/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :pswitch_0
    iget-object p1, p0, Lh6/k;->g:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_1
    iget-object p1, p0, Lh6/k;->g:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :pswitch_2
    iget-object p1, p0, Lh6/k;->g:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x7f0a027f
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const p2, 0x7f0d029a

    .line 2
    .line 3
    .line 4
    const/4 p3, 0x0

    .line 5
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const p2, 0x7f0a027f

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Landroid/widget/TextView;

    .line 17
    .line 18
    iput-object p2, p0, Lh6/k;->d:Landroid/widget/TextView;

    .line 19
    .line 20
    const p2, 0x7f0a0280

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    check-cast p2, Landroid/widget/TextView;

    .line 28
    .line 29
    iput-object p2, p0, Lh6/k;->e:Landroid/widget/TextView;

    .line 30
    .line 31
    const p2, 0x7f0a0281

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Landroid/widget/TextView;

    .line 39
    .line 40
    iput-object p2, p0, Lh6/k;->f:Landroid/widget/TextView;

    .line 41
    .line 42
    const p2, 0x7f0a09db

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    check-cast p2, Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 50
    .line 51
    iput-object p2, p0, Lh6/k;->g:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 52
    .line 53
    new-instance p2, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 56
    .line 57
    .line 58
    new-instance p3, Lh6/i;

    .line 59
    .line 60
    invoke-direct {p3}, Lh6/i;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object p3, p0, Lh6/k;->a:Lh6/i;

    .line 64
    .line 65
    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    new-instance p3, Lh6/j;

    .line 69
    .line 70
    invoke-direct {p3}, Lh6/j;-><init>()V

    .line 71
    .line 72
    .line 73
    iput-object p3, p0, Lh6/k;->b:Lh6/j;

    .line 74
    .line 75
    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    new-instance p3, Lh6/l;

    .line 79
    .line 80
    invoke-direct {p3}, Lh6/l;-><init>()V

    .line 81
    .line 82
    .line 83
    iput-object p3, p0, Lh6/k;->c:Lh6/l;

    .line 84
    .line 85
    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    new-instance p3, Lcom/auraudio/music/ui/adapters3/v;

    .line 89
    .line 90
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-direct {p3, v0, p2}, Lcom/auraudio/music/ui/adapters3/v;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 95
    .line 96
    .line 97
    iget-object p2, p0, Lh6/k;->g:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 98
    .line 99
    invoke-virtual {p2, p3}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 100
    .line 101
    .line 102
    iget-object p2, p0, Lh6/k;->g:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 103
    .line 104
    const/4 p3, 0x2

    .line 105
    invoke-virtual {p2, p3}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 106
    .line 107
    .line 108
    iget-object p2, p0, Lh6/k;->g:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 109
    .line 110
    new-instance p3, Lh6/k$b;

    .line 111
    .line 112
    invoke-direct {p3, p0}, Lh6/k$b;-><init>(Lh6/k;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p2, p3}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 116
    .line 117
    .line 118
    iget-object p2, p0, Lh6/k;->d:Landroid/widget/TextView;

    .line 119
    .line 120
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 121
    .line 122
    .line 123
    iget-object p2, p0, Lh6/k;->e:Landroid/widget/TextView;

    .line 124
    .line 125
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 126
    .line 127
    .line 128
    iget-object p2, p0, Lh6/k;->f:Landroid/widget/TextView;

    .line 129
    .line 130
    invoke-virtual {p2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 131
    .line 132
    .line 133
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    iget-object p3, p0, Lh6/k;->d:Landroid/widget/TextView;

    .line 138
    .line 139
    const/4 v0, 0x0

    .line 140
    invoke-virtual {p2, p3, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 141
    .line 142
    .line 143
    iget-object p2, p0, Lh6/k;->g:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 144
    .line 145
    invoke-virtual {p2, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p0}, Lh6/k;->A1()V

    .line 149
    .line 150
    .line 151
    return-object p1
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public z1()I
    .locals 1

    .line 1
    iget-object v0, p0, Lh6/k;->g:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
