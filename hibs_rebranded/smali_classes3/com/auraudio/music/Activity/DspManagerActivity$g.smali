.class public Lcom/auraudio/music/Activity/DspManagerActivity$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/DspManagerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "g"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/DspManagerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/DspManagerActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/DspManagerActivity;->I3(Lcom/auraudio/music/Activity/DspManagerActivity;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string p2, "param_list"

    .line 15
    .line 16
    invoke-virtual {p1, p3, p2}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfo(ILjava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 21
    .line 22
    .line 23
    move-result-object p4

    .line 24
    iget-object p5, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 25
    .line 26
    invoke-virtual {p4, p5}, Lcom/hiby/music/sdk/util/DspUtil;->getLangusgecode(Landroid/content/Context;)I

    .line 27
    .line 28
    .line 29
    move-result p4

    .line 30
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 31
    .line 32
    .line 33
    move-result-object p5

    .line 34
    invoke-virtual {p5, p3, p2, p4}, Lcom/hiby/music/sdk/util/DspUtil;->GetDsplayTableString(ILjava/lang/String;I)Ljava/util/HashMap;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-static {}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->getInstance()Lcom/auraudio/music/tools/DspLanguageTransformUtlis;

    .line 39
    .line 40
    .line 41
    move-result-object p4

    .line 42
    invoke-virtual {p4, p2}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->setmLaguageStringMap(Ljava/util/HashMap;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    const/4 p4, 0x0

    .line 50
    const/4 p5, 0x1

    .line 51
    if-nez p2, :cond_3

    .line 52
    .line 53
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    iget-object p2, p2, Lcom/hiby/music/sdk/util/DspUtil;->activatedDsp:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-lt p3, v0, :cond_1

    .line 64
    .line 65
    return-void

    .line 66
    :cond_1
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    check-cast p2, Ljava/lang/String;

    .line 71
    .line 72
    const-string v0, "eq"

    .line 73
    .line 74
    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_2

    .line 79
    .line 80
    new-instance p2, Landroid/content/Intent;

    .line 81
    .line 82
    iget-object p4, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 83
    .line 84
    const-class v0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity;

    .line 85
    .line 86
    invoke-direct {p2, p4, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 87
    .line 88
    .line 89
    const-string p4, "DspInfo"

    .line 90
    .line 91
    invoke-virtual {p2, p4, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 92
    .line 93
    .line 94
    const-string p1, "DspPosition"

    .line 95
    .line 96
    invoke-virtual {p2, p1, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 100
    .line 101
    invoke-virtual {p1, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 105
    .line 106
    invoke-static {p1, p5}, Lcom/auraudio/music/Activity/DspManagerActivity;->F3(Lcom/auraudio/music/Activity/DspManagerActivity;Z)Z

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 111
    .line 112
    invoke-static {v0}, Lcom/auraudio/music/Activity/DspManagerActivity;->y3(Lcom/auraudio/music/Activity/DspManagerActivity;)Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v0, p4}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setEnableDeleteItem(Z)V

    .line 117
    .line 118
    .line 119
    new-instance v0, LP6/A;

    .line 120
    .line 121
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 122
    .line 123
    const v2, 0x7f140154

    .line 124
    .line 125
    .line 126
    invoke-direct {v0, v1, v2, p4}, LP6/A;-><init>(Landroid/content/Context;IZ)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, p5}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 130
    .line 131
    .line 132
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 133
    .line 134
    invoke-virtual {v1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 135
    .line 136
    .line 137
    new-instance p2, Lcom/auraudio/music/Activity/DspManagerActivity$g$a;

    .line 138
    .line 139
    invoke-direct {p2, p0}, Lcom/auraudio/music/Activity/DspManagerActivity$g$a;-><init>(Lcom/auraudio/music/Activity/DspManagerActivity$g;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, p2}, LP6/A;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 143
    .line 144
    .line 145
    iget-object p2, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 146
    .line 147
    invoke-static {p2, p5}, Lcom/auraudio/music/Activity/DspManagerActivity;->J3(Lcom/auraudio/music/Activity/DspManagerActivity;Z)Z

    .line 148
    .line 149
    .line 150
    const/4 p2, 0x0

    .line 151
    invoke-static {p1, p4, p2}, Lcom/auraudio/music/tools/DspManagerUtils;->getDspViewLaytout(Ljava/lang/String;ZLjava/lang/String;)LE4/b;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    invoke-static {}, Lcom/auraudio/music/tools/DSPCtrl;->getInstance()Lcom/auraudio/music/tools/DSPCtrl;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    iget-object v4, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 160
    .line 161
    const/4 v6, 0x0

    .line 162
    move v2, p3

    .line 163
    move-object v5, v0

    .line 164
    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/tools/DSPCtrl;->creatView(ILE4/b;Landroid/content/Context;LP6/A;Z)Landroid/view/View;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {v0, p1}, LP6/A;->p(Landroid/view/View;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0}, LP6/A;->show()V

    .line 172
    .line 173
    .line 174
    goto :goto_0

    .line 175
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 176
    .line 177
    invoke-static {p1}, Lcom/auraudio/music/Activity/DspManagerActivity;->y3(Lcom/auraudio/music/Activity/DspManagerActivity;)Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-virtual {p1, p5}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->setEnableDeleteItem(Z)V

    .line 182
    .line 183
    .line 184
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$g;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 185
    .line 186
    invoke-static {p1, p4}, Lcom/auraudio/music/Activity/DspManagerActivity;->J3(Lcom/auraudio/music/Activity/DspManagerActivity;Z)Z

    .line 187
    .line 188
    .line 189
    :goto_0
    return-void
.end method
