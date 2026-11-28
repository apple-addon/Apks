.class public final LA5/b$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA5/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public a:LA5/f;

.field public b:LA5/g;

.field public c:LA5/h;

.field public d:Landroidx/viewpager2/widget/ViewPager2;

.field public e:J

.field public final synthetic f:LA5/b;


# direct methods
.method public constructor <init>(LA5/b;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA5/b$c;->f:LA5/b;

    .line 5
    .line 6
    const-wide/16 v0, -0x1

    .line 7
    .line 8
    iput-wide v0, p0, LA5/b$c;->e:J

    .line 9
    .line 10
    return-void
.end method

.method public static a(Landroidx/recyclerview/widget/RecyclerView;)Landroidx/viewpager2/widget/ViewPager2;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Landroidx/viewpager2/widget/ViewPager2;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Landroidx/viewpager2/widget/ViewPager2;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v2, "Expected ViewPager2 instance. Got: "

    .line 17
    .line 18
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw v0
.end method


# virtual methods
.method public final b(Z)V
    .locals 9

    .line 1
    iget-object v0, p0, LA5/b$c;->f:LA5/b;

    .line 2
    .line 3
    iget-object v1, v0, LA5/b;->e:Landroidx/fragment/app/G;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/fragment/app/G;->Q()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_4

    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, LA5/b$c;->d:Landroidx/viewpager2/widget/ViewPager2;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroidx/viewpager2/widget/ViewPager2;->getScrollState()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    goto/16 :goto_4

    .line 22
    .line 23
    :cond_1
    iget-object v1, v0, LA5/b;->f:LF/u;

    .line 24
    .line 25
    invoke-virtual {v1}, LF/u;->f()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_b

    .line 30
    .line 31
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_2

    .line 36
    .line 37
    goto/16 :goto_4

    .line 38
    .line 39
    :cond_2
    iget-object v2, p0, LA5/b$c;->d:Landroidx/viewpager2/widget/ViewPager2;

    .line 40
    .line 41
    invoke-virtual {v2}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-lt v2, v3, :cond_3

    .line 50
    .line 51
    goto/16 :goto_4

    .line 52
    .line 53
    :cond_3
    invoke-virtual {v0, v2}, LA5/b;->e(I)J

    .line 54
    .line 55
    .line 56
    move-result-wide v2

    .line 57
    iget-wide v4, p0, LA5/b$c;->e:J

    .line 58
    .line 59
    cmp-long v4, v2, v4

    .line 60
    .line 61
    if-nez v4, :cond_4

    .line 62
    .line 63
    if-nez p1, :cond_4

    .line 64
    .line 65
    goto :goto_4

    .line 66
    :cond_4
    invoke-virtual {v1, v2, v3}, LF/u;->b(J)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    check-cast p1, Landroidx/fragment/app/o;

    .line 71
    .line 72
    if-eqz p1, :cond_b

    .line 73
    .line 74
    invoke-virtual {p1}, Landroidx/fragment/app/o;->isAdded()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-nez p1, :cond_5

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_5
    iput-wide v2, p0, LA5/b$c;->e:J

    .line 82
    .line 83
    iget-object p1, v0, LA5/b;->e:Landroidx/fragment/app/G;

    .line 84
    .line 85
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    new-instance v0, Landroidx/fragment/app/a;

    .line 89
    .line 90
    invoke-direct {v0, p1}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 91
    .line 92
    .line 93
    const/4 p1, 0x0

    .line 94
    const/4 v2, 0x0

    .line 95
    move v3, p1

    .line 96
    :goto_0
    invoke-virtual {v1}, LF/u;->k()I

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    if-ge v3, v4, :cond_9

    .line 101
    .line 102
    invoke-virtual {v1, v3}, LF/u;->h(I)J

    .line 103
    .line 104
    .line 105
    move-result-wide v4

    .line 106
    invoke-virtual {v1, v3}, LF/u;->l(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    check-cast v6, Landroidx/fragment/app/o;

    .line 111
    .line 112
    invoke-virtual {v6}, Landroidx/fragment/app/o;->isAdded()Z

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    if-nez v7, :cond_6

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_6
    iget-wide v7, p0, LA5/b$c;->e:J

    .line 120
    .line 121
    cmp-long v7, v4, v7

    .line 122
    .line 123
    if-eqz v7, :cond_7

    .line 124
    .line 125
    sget-object v7, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 126
    .line 127
    invoke-virtual {v0, v6, v7}, Landroidx/fragment/app/a;->n(Landroidx/fragment/app/o;Landroidx/lifecycle/u$b;)Landroidx/fragment/app/a;

    .line 128
    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_7
    move-object v2, v6

    .line 132
    :goto_1
    iget-wide v7, p0, LA5/b$c;->e:J

    .line 133
    .line 134
    cmp-long v4, v4, v7

    .line 135
    .line 136
    if-nez v4, :cond_8

    .line 137
    .line 138
    const/4 v4, 0x1

    .line 139
    goto :goto_2

    .line 140
    :cond_8
    move v4, p1

    .line 141
    :goto_2
    invoke-virtual {v6, v4}, Landroidx/fragment/app/o;->setMenuVisibility(Z)V

    .line 142
    .line 143
    .line 144
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_9
    if-eqz v2, :cond_a

    .line 148
    .line 149
    sget-object p0, Landroidx/lifecycle/u$b;->RESUMED:Landroidx/lifecycle/u$b;

    .line 150
    .line 151
    invoke-virtual {v0, v2, p0}, Landroidx/fragment/app/a;->n(Landroidx/fragment/app/o;Landroidx/lifecycle/u$b;)Landroidx/fragment/app/a;

    .line 152
    .line 153
    .line 154
    :cond_a
    iget-object p0, v0, Landroidx/fragment/app/S;->a:Ljava/util/ArrayList;

    .line 155
    .line 156
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 157
    .line 158
    .line 159
    move-result p0

    .line 160
    if-nez p0, :cond_b

    .line 161
    .line 162
    invoke-virtual {v0}, Landroidx/fragment/app/a;->i()V

    .line 163
    .line 164
    .line 165
    :cond_b
    :goto_4
    return-void
.end method
