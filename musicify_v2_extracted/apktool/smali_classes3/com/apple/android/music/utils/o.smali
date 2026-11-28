.class public final Lcom/apple/android/music/utils/o;
.super LSh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LSh/a<",
        "LO7/d;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Landroidx/fragment/app/t;

.field public final synthetic c:LO7/g;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/t;LO7/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/utils/o;->b:Landroidx/fragment/app/t;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/utils/o;->c:LO7/g;

    .line 4
    .line 5
    invoke-direct {p0}, LSh/a;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 2
    .line 3
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 13
    .line 14
    sget-object v2, Lja/Y;->G:LO2/e$a;

    .line 15
    .line 16
    invoke-virtual {v0, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/utils/o;->d()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 9

    .line 1
    check-cast p1, LO7/d;

    .line 2
    .line 3
    const-string v0, "assetArtworkEvent"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v0, p1, LO7/d;->a:I

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-ne v0, v1, :cond_3

    .line 12
    .line 13
    sget-object v1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 14
    .line 15
    iget v1, p1, LO7/d;->b:I

    .line 16
    .line 17
    if-lez v1, :cond_0

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v2, 0x0

    .line 22
    :goto_0
    new-instance v3, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    iget-object v4, p0, Lcom/apple/android/music/utils/o;->b:Landroidx/fragment/app/t;

    .line 28
    .line 29
    const v5, 0x7f1407a7

    .line 30
    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    new-instance v6, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 35
    .line 36
    const v7, 0x7f1405cc

    .line 37
    .line 38
    .line 39
    invoke-virtual {v4, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    new-instance v8, Lcom/apple/android/music/utils/m;

    .line 44
    .line 45
    invoke-direct {v8, p0}, Lcom/apple/android/music/utils/m;-><init>(Lcom/apple/android/music/utils/o;)V

    .line 46
    .line 47
    .line 48
    invoke-direct {v6, v7, v8}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    new-instance v6, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 55
    .line 56
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    new-instance v7, Lcom/apple/android/music/utils/n;

    .line 61
    .line 62
    iget-object v8, p0, Lcom/apple/android/music/utils/o;->c:LO7/g;

    .line 63
    .line 64
    invoke-direct {v7, p1, v8}, Lcom/apple/android/music/utils/n;-><init>(LO7/d;LO7/g;)V

    .line 65
    .line 66
    .line 67
    invoke-direct {v6, v5, v7}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    new-instance p1, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 75
    .line 76
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    new-instance v6, Lcom/apple/android/music/collection/mediaapi/fragment/V;

    .line 81
    .line 82
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-direct {p1, v5, v6}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/utils/o;->d()V

    .line 92
    .line 93
    .line 94
    :goto_1
    move-object p1, v4

    .line 95
    check-cast p1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 96
    .line 97
    const v5, 0x7f14045c

    .line 98
    .line 99
    .line 100
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    if-eqz v2, :cond_2

    .line 105
    .line 106
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    const v2, 0x7f140459

    .line 115
    .line 116
    .line 117
    invoke-virtual {v4, v2, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    goto :goto_2

    .line 122
    :cond_2
    const v1, 0x7f14045b

    .line 123
    .line 124
    .line 125
    invoke-virtual {v4, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    :goto_2
    invoke-virtual {p1, v5, v3, v1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    :cond_3
    const/4 p1, 0x4

    .line 133
    if-ne v0, p1, :cond_4

    .line 134
    .line 135
    sget-object p1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 136
    .line 137
    sget-object p1, Lja/Y;->a:Lja/Y;

    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 147
    .line 148
    sget-object v2, Lja/Y;->G:LO2/e$a;

    .line 149
    .line 150
    invoke-virtual {p1, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0}, Lcom/apple/android/music/utils/o;->d()V

    .line 154
    .line 155
    .line 156
    :cond_4
    if-nez v0, :cond_5

    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/utils/o;->d()V

    .line 159
    .line 160
    .line 161
    :cond_5
    return-void
.end method

.method public final d()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LSh/a;->dispose()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/utils/i;->c:Lcom/apple/android/music/utils/o;

    .line 5
    .line 6
    if-ne v0, p0, :cond_0

    .line 7
    .line 8
    sget-object p0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    sput-object p0, Lcom/apple/android/music/utils/i;->c:Lcom/apple/android/music/utils/o;

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/apple/android/music/common/D0;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/utils/o;->d()V

    .line 17
    .line 18
    .line 19
    return-void
.end method
