.class public final Lru/rustore/sdk/pay/internal/l2$a;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/l2;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/l2;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/l2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/l2$a;->a:Lru/rustore/sdk/pay/internal/l2;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/t2;

    .line 2
    .line 3
    const-string v0, "state"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lru/rustore/sdk/pay/internal/t2$c;->a:Lru/rustore/sdk/pay/internal/t2$c;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/16 v2, 0x8

    .line 16
    .line 17
    if-eqz v0, :cond_4

    .line 18
    .line 19
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/l2$a;->a:Lru/rustore/sdk/pay/internal/l2;

    .line 20
    .line 21
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/l2;->c:Landroid/view/View;

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/l2;->f:Landroid/widget/LinearLayout;

    .line 30
    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 35
    .line 36
    .line 37
    :goto_1
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/l2;->g:Landroid/widget/LinearLayout;

    .line 38
    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 43
    .line 44
    .line 45
    :goto_2
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/l2;->i:Landroid/view/View;

    .line 46
    .line 47
    if-nez p1, :cond_3

    .line 48
    .line 49
    goto/16 :goto_a

    .line 50
    .line 51
    :cond_3
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_a

    .line 55
    .line 56
    :cond_4
    sget-object v0, Lru/rustore/sdk/pay/internal/t2$b;->a:Lru/rustore/sdk/pay/internal/t2$b;

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_9

    .line 63
    .line 64
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/l2$a;->a:Lru/rustore/sdk/pay/internal/l2;

    .line 65
    .line 66
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/l2;->g:Landroid/widget/LinearLayout;

    .line 67
    .line 68
    if-nez v0, :cond_5

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_5
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 72
    .line 73
    .line 74
    :goto_3
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/l2;->i:Landroid/view/View;

    .line 75
    .line 76
    if-nez v0, :cond_6

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_6
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 80
    .line 81
    .line 82
    :goto_4
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/l2;->c:Landroid/view/View;

    .line 83
    .line 84
    if-nez v0, :cond_7

    .line 85
    .line 86
    goto :goto_5

    .line 87
    :cond_7
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 88
    .line 89
    .line 90
    :goto_5
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/l2;->f:Landroid/widget/LinearLayout;

    .line 91
    .line 92
    if-nez p1, :cond_8

    .line 93
    .line 94
    goto :goto_a

    .line 95
    :cond_8
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    goto :goto_a

    .line 99
    :cond_9
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/t2$a;

    .line 100
    .line 101
    if-eqz v0, :cond_f

    .line 102
    .line 103
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/l2$a;->a:Lru/rustore/sdk/pay/internal/l2;

    .line 104
    .line 105
    check-cast p1, Lru/rustore/sdk/pay/internal/t2$a;

    .line 106
    .line 107
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/t2$a;->a:Ljava/util/ArrayList;

    .line 108
    .line 109
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/l2;->f:Landroid/widget/LinearLayout;

    .line 110
    .line 111
    if-nez v3, :cond_a

    .line 112
    .line 113
    goto :goto_6

    .line 114
    :cond_a
    invoke-virtual {v3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 115
    .line 116
    .line 117
    :goto_6
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/l2;->i:Landroid/view/View;

    .line 118
    .line 119
    if-nez v3, :cond_b

    .line 120
    .line 121
    goto :goto_7

    .line 122
    :cond_b
    invoke-virtual {v3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 123
    .line 124
    .line 125
    :goto_7
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/l2;->c:Landroid/view/View;

    .line 126
    .line 127
    if-nez v2, :cond_c

    .line 128
    .line 129
    goto :goto_8

    .line 130
    :cond_c
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 131
    .line 132
    .line 133
    :goto_8
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/l2;->h:Landroidx/recyclerview/widget/RecyclerView;

    .line 134
    .line 135
    if-nez v2, :cond_d

    .line 136
    .line 137
    goto :goto_9

    .line 138
    :cond_d
    new-instance v3, Lru/rustore/sdk/pay/internal/f2;

    .line 139
    .line 140
    new-instance v4, Lru/rustore/sdk/pay/internal/m2;

    .line 141
    .line 142
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/l2;->a:Lkotlin/Lazy;

    .line 143
    .line 144
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    check-cast v5, Lru/rustore/sdk/pay/internal/y2;

    .line 149
    .line 150
    invoke-direct {v4, v5}, Lru/rustore/sdk/pay/internal/m2;-><init>(Lru/rustore/sdk/pay/internal/y2;)V

    .line 151
    .line 152
    .line 153
    invoke-direct {v3, p1, v4}, Lru/rustore/sdk/pay/internal/f2;-><init>(Ljava/util/ArrayList;Lru/rustore/sdk/pay/internal/m2;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/RecyclerView;->G(Lׅ/ta1;)V

    .line 157
    .line 158
    .line 159
    :goto_9
    iget-object p1, v0, Lru/rustore/sdk/pay/internal/l2;->g:Landroid/widget/LinearLayout;

    .line 160
    .line 161
    if-nez p1, :cond_e

    .line 162
    .line 163
    goto :goto_a

    .line 164
    :cond_e
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 165
    .line 166
    .line 167
    :cond_f
    :goto_a
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 168
    .line 169
    return-object p1
.end method
