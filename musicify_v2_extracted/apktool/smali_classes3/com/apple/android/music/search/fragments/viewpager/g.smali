.class public final synthetic Lcom/apple/android/music/search/fragments/viewpager/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/search/fragments/viewpager/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget v0, p0, Lcom/apple/android/music/search/fragments/viewpager/g;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/g;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/google/android/material/search/SearchView;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/android/material/search/SearchView;->k()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/g;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, LJ4/D;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    :try_start_0
    invoke-virtual {p0}, LZf/b;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, LJ4/x;

    .line 24
    .line 25
    sput-object p0, Lia/a;->f:LJ4/x;

    .line 26
    .line 27
    sget-object p0, Lia/a;->a:Lia/a;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lia/a;->d()V
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    goto :goto_2

    .line 36
    :catch_0
    move-exception v0

    .line 37
    move-object p0, v0

    .line 38
    goto :goto_0

    .line 39
    :catch_1
    move-exception v0

    .line 40
    move-object p0, v0

    .line 41
    goto :goto_1

    .line 42
    :goto_0
    sput-boolean v1, Lia/a;->b:Z

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    sget-object p0, Lia/a;->a:Lia/a;

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lia/a;->e()V

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :goto_1
    sput-boolean v1, Lia/a;->b:Z

    .line 57
    .line 58
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    sget-object p0, Lia/a;->a:Lia/a;

    .line 62
    .line 63
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    invoke-static {}, Lia/a;->e()V

    .line 67
    .line 68
    .line 69
    :goto_2
    return-void

    .line 70
    :pswitch_1
    sget v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->u0:I

    .line 71
    .line 72
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/g;->b:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->J1()Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    if-eqz v0, :cond_1

    .line 81
    .line 82
    iget p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->i0:I

    .line 83
    .line 84
    iget-object v1, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 85
    .line 86
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->refreshViews()V

    .line 90
    .line 91
    .line 92
    iget-boolean v1, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->l0:Z

    .line 93
    .line 94
    const/4 v2, 0x1

    .line 95
    if-nez v1, :cond_0

    .line 96
    .line 97
    iput-boolean v2, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->l0:Z

    .line 98
    .line 99
    const/4 v1, 0x0

    .line 100
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    :cond_0
    iput-boolean v2, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->l0:Z

    .line 104
    .line 105
    iget-object v1, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->g0:Lz9/f;

    .line 106
    .line 107
    invoke-virtual {v1}, Lz9/f;->e()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->filter:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 112
    .line 113
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 114
    .line 115
    new-instance v7, Ljava/util/ArrayList;

    .line 116
    .line 117
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 118
    .line 119
    .line 120
    new-instance v1, Ljava/util/HashMap;

    .line 121
    .line 122
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 123
    .line 124
    .line 125
    const-string v2, "id"

    .line 126
    .line 127
    invoke-virtual {v1, v2, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    const-string v2, "locationType"

    .line 131
    .line 132
    const-string v6, "searchController"

    .line 133
    .line 134
    invoke-virtual {v1, v2, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    const-string v2, "locationPosition"

    .line 142
    .line 143
    invoke-virtual {v1, v2, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    const-string p0, "name"

    .line 147
    .line 148
    invoke-virtual {v1, p0, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    const-string p0, "kind"

    .line 152
    .line 153
    const-string v2, "filter"

    .line 154
    .line 155
    invoke-virtual {v1, p0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    const/4 v6, 0x0

    .line 166
    const/4 v8, 0x0

    .line 167
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 168
    .line 169
    .line 170
    :cond_1
    return-void

    .line 171
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
