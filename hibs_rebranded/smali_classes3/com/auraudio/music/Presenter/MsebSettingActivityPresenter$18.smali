.class Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showTuningStyleDialog()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

.field final synthetic val$local:Landroid/widget/Button;

.field final synthetic val$localOnItemClickListener:Landroid/widget/AdapterView$OnItemClickListener;

.field final synthetic val$mseb_style_listview:Landroid/widget/ListView;

.field final synthetic val$network_tips:Landroid/widget/TextView;

.field final synthetic val$online:Landroid/widget/Button;

.field final synthetic val$onlineOnItemClickListener:Landroid/widget/AdapterView$OnItemClickListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/TextView;Landroid/widget/ListView;Landroid/widget/AdapterView$OnItemClickListener;Landroid/widget/AdapterView$OnItemClickListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$local:Landroid/widget/Button;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$online:Landroid/widget/Button;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$network_tips:Landroid/widget/TextView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$mseb_style_listview:Landroid/widget/ListView;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$localOnItemClickListener:Landroid/widget/AdapterView$OnItemClickListener;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$onlineOnItemClickListener:Landroid/widget/AdapterView$OnItemClickListener;

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a0503

    .line 6
    .line 7
    .line 8
    const v2, 0x7f0603e2

    .line 9
    .line 10
    .line 11
    const v3, 0x7f0603d0

    .line 12
    .line 13
    .line 14
    const/16 v4, 0x8

    .line 15
    .line 16
    const/4 v5, 0x1

    .line 17
    const/4 v6, 0x0

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$local:Landroid/widget/Button;

    .line 21
    .line 22
    invoke-virtual {p1, v5}, Landroid/view/View;->setSelected(Z)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$online:Landroid/widget/Button;

    .line 26
    .line 27
    invoke-virtual {p1, v6}, Landroid/view/View;->setSelected(Z)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$network_tips:Landroid/widget/TextView;

    .line 31
    .line 32
    invoke-virtual {p1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$mseb_style_listview:Landroid/widget/ListView;

    .line 36
    .line 37
    invoke-virtual {p1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$mseb_style_listview:Landroid/widget/ListView;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$localOnItemClickListener:Landroid/widget/AdapterView$OnItemClickListener;

    .line 45
    .line 46
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$1100(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Landroid/widget/ListView;Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$mseb_style_listview:Landroid/widget/ListView;

    .line 50
    .line 51
    invoke-virtual {p1, v5}, Landroid/view/View;->setLongClickable(Z)V

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$local:Landroid/widget/Button;

    .line 59
    .line 60
    invoke-virtual {p1, v0, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$online:Landroid/widget/Button;

    .line 68
    .line 69
    invoke-virtual {p1, v0, v2}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_1

    .line 73
    .line 74
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    const v0, 0x7f0a05ee

    .line 79
    .line 80
    .line 81
    if-ne p1, v0, :cond_3

    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$local:Landroid/widget/Button;

    .line 84
    .line 85
    invoke-virtual {p1, v6}, Landroid/view/View;->setSelected(Z)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$online:Landroid/widget/Button;

    .line 89
    .line 90
    invoke-virtual {p1, v5}, Landroid/view/View;->setSelected(Z)V

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 94
    .line 95
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 96
    .line 97
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-static {p1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_2

    .line 106
    .line 107
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$network_tips:Landroid/widget/TextView;

    .line 108
    .line 109
    invoke-virtual {p1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 110
    .line 111
    .line 112
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$mseb_style_listview:Landroid/widget/ListView;

    .line 113
    .line 114
    invoke-virtual {p1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 118
    .line 119
    invoke-static {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    if-nez p1, :cond_1

    .line 124
    .line 125
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 126
    .line 127
    new-instance v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;

    .line 128
    .line 129
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 130
    .line 131
    invoke-direct {v0, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V

    .line 132
    .line 133
    .line 134
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$302(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;)Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;

    .line 135
    .line 136
    .line 137
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$mseb_style_listview:Landroid/widget/ListView;

    .line 138
    .line 139
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$onlineOnItemClickListener:Landroid/widget/AdapterView$OnItemClickListener;

    .line 140
    .line 141
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 142
    .line 143
    .line 144
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$mseb_style_listview:Landroid/widget/ListView;

    .line 145
    .line 146
    invoke-virtual {p1, v6}, Landroid/view/View;->setLongClickable(Z)V

    .line 147
    .line 148
    .line 149
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$mseb_style_listview:Landroid/widget/ListView;

    .line 150
    .line 151
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 152
    .line 153
    invoke-static {v0}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-virtual {p1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 158
    .line 159
    .line 160
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 161
    .line 162
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->initOnlineData()V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$mseb_style_listview:Landroid/widget/ListView;

    .line 167
    .line 168
    invoke-virtual {p1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 169
    .line 170
    .line 171
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$network_tips:Landroid/widget/TextView;

    .line 172
    .line 173
    invoke-virtual {p1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 174
    .line 175
    .line 176
    :goto_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$local:Landroid/widget/Button;

    .line 181
    .line 182
    invoke-virtual {p1, v0, v2}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 183
    .line 184
    .line 185
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$18;->val$online:Landroid/widget/Button;

    .line 190
    .line 191
    invoke-virtual {p1, v0, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 192
    .line 193
    .line 194
    :cond_3
    :goto_1
    return-void
.end method
