.class public final synthetic LGf/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LGf/m;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LGf/m;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 11

    .line 1
    const/4 p1, 0x1

    .line 2
    iget-object v0, p0, LGf/m;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LGf/m;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->u0:I

    .line 10
    .line 11
    check-cast v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 12
    .line 13
    iget-object p0, v0, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 14
    .line 15
    if-eqz p0, :cond_3

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/search/SearchViewModel;->citations:[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 18
    .line 19
    if-eqz p0, :cond_3

    .line 20
    .line 21
    array-length v1, p0

    .line 22
    if-le v1, p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_3

    .line 29
    .line 30
    new-instance p1, Lcom/apple/android/music/common/actionsheet/T;

    .line 31
    .line 32
    invoke-direct {p1}, Lcom/apple/android/music/common/actionsheet/T;-><init>()V

    .line 33
    .line 34
    .line 35
    new-instance v0, Landroid/os/Bundle;

    .line 36
    .line 37
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const-class v0, Lcom/apple/android/music/common/actionsheet/T;

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p1, p0, v0}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_3

    .line 62
    .line 63
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-eqz p1, :cond_3

    .line 68
    .line 69
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->link:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 74
    .line 75
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 76
    .line 77
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 82
    .line 83
    const/4 v10, 0x0

    .line 84
    if-eqz p1, :cond_1

    .line 85
    .line 86
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getUrl()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    move-object v5, p1

    .line 91
    goto :goto_0

    .line 92
    :cond_1
    move-object v5, v10

    .line 93
    :goto_0
    const/4 v6, 0x0

    .line 94
    const/4 v7, 0x0

    .line 95
    const-string v4, "Source"

    .line 96
    .line 97
    const/4 v8, 0x0

    .line 98
    const-string v9, "searchQueryContext"

    .line 99
    .line 100
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    new-instance p1, Lu/a$d;

    .line 104
    .line 105
    invoke-direct {p1}, Lu/a$d;-><init>()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1}, Lu/a$d;->a()Lu/a;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 121
    .line 122
    if-eqz p0, :cond_2

    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getUrl()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v10

    .line 128
    :cond_2
    invoke-static {v10}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-virtual {p1, v0, p0}, Lu/a;->a(Landroid/content/Context;Landroid/net/Uri;)V

    .line 133
    .line 134
    .line 135
    :cond_3
    :goto_1
    return-void

    .line 136
    :pswitch_0
    sget p0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->n0:I

    .line 137
    .line 138
    check-cast v0, Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 139
    .line 140
    invoke-virtual {v0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-virtual {v0}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->U()Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getArePlayerControlsVisible()Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    xor-int/2addr p1, v0

    .line 153
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setArePlayerControlsVisible(Z)V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :pswitch_1
    check-cast v0, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 158
    .line 159
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->p1()V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :pswitch_2
    check-cast v0, LGf/q;

    .line 164
    .line 165
    invoke-virtual {v0}, LGf/q;->u()V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
