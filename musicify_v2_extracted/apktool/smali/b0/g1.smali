.class public final synthetic Lb0/g1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lb0/g1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb0/g1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lb0/g1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lb0/g1;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lb0/g1;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, v0, Lb0/g1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, v0, Lb0/g1;->b:Ljava/lang/Object;

    .line 8
    .line 9
    iget v0, v0, Lb0/g1;->a:I

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    move-object/from16 v0, p1

    .line 15
    .line 16
    check-cast v0, Ljava/lang/Integer;

    .line 17
    .line 18
    sget-object v4, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->l:Lcom/apple/android/music/search/d;

    .line 19
    .line 20
    check-cast v3, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 21
    .line 22
    invoke-virtual {v3}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    check-cast v2, Landroid/content/Context;

    .line 33
    .line 34
    invoke-static {v2}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    add-int/2addr v2, v0

    .line 39
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    int-to-float v0, v0

    .line 48
    check-cast v1, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;

    .line 49
    .line 50
    iput v0, v1, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;->i0:F

    .line 51
    .line 52
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$n;->F0()V

    .line 53
    .line 54
    .line 55
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object v0

    .line 58
    :pswitch_0
    move-object/from16 v0, p1

    .line 59
    .line 60
    check-cast v0, Lz1/c$d;

    .line 61
    .line 62
    check-cast v3, Lkotlin/jvm/internal/B;

    .line 63
    .line 64
    iget-boolean v4, v3, Lkotlin/jvm/internal/B;->a:Z

    .line 65
    .line 66
    check-cast v2, Lz1/c$d;

    .line 67
    .line 68
    if-eqz v4, :cond_2

    .line 69
    .line 70
    iget-object v4, v0, Lz1/c$d;->a:Ljava/lang/Object;

    .line 71
    .line 72
    instance-of v4, v4, Lz1/L;

    .line 73
    .line 74
    if-eqz v4, :cond_2

    .line 75
    .line 76
    iget v4, v2, Lz1/c$d;->b:I

    .line 77
    .line 78
    iget v5, v0, Lz1/c$d;->b:I

    .line 79
    .line 80
    if-ne v5, v4, :cond_2

    .line 81
    .line 82
    iget v4, v2, Lz1/c$d;->c:I

    .line 83
    .line 84
    iget v6, v0, Lz1/c$d;->c:I

    .line 85
    .line 86
    if-ne v6, v4, :cond_2

    .line 87
    .line 88
    new-instance v4, Lz1/c$d;

    .line 89
    .line 90
    check-cast v1, Lz1/L;

    .line 91
    .line 92
    if-nez v1, :cond_1

    .line 93
    .line 94
    new-instance v7, Lz1/L;

    .line 95
    .line 96
    const/16 v24, 0x0

    .line 97
    .line 98
    const/16 v25, 0x0

    .line 99
    .line 100
    const-wide/16 v8, 0x0

    .line 101
    .line 102
    const-wide/16 v10, 0x0

    .line 103
    .line 104
    const/4 v12, 0x0

    .line 105
    const/4 v13, 0x0

    .line 106
    const/4 v14, 0x0

    .line 107
    const/4 v15, 0x0

    .line 108
    const/16 v16, 0x0

    .line 109
    .line 110
    const-wide/16 v17, 0x0

    .line 111
    .line 112
    const/16 v19, 0x0

    .line 113
    .line 114
    const/16 v20, 0x0

    .line 115
    .line 116
    const/16 v21, 0x0

    .line 117
    .line 118
    const-wide/16 v22, 0x0

    .line 119
    .line 120
    const v26, 0xffff

    .line 121
    .line 122
    .line 123
    invoke-direct/range {v7 .. v26}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 124
    .line 125
    .line 126
    move-object v1, v7

    .line 127
    :cond_1
    invoke-direct {v4, v5, v6, v1}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_2
    move-object v4, v0

    .line 132
    :goto_0
    invoke-virtual {v2, v0}, Lz1/c$d;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    iput-boolean v0, v3, Lkotlin/jvm/internal/B;->a:Z

    .line 137
    .line 138
    return-object v4

    .line 139
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
