.class public Lcom/auraudio/music/ui/fragment/P0$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/P0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/P0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/P0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/P0$c;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)Z"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/P0$c;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/P0;->u1(Lcom/auraudio/music/ui/fragment/P0;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string p2, "UMENG_CHANNEL"

    .line 8
    .line 9
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/Util;->getAppMetaData(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "GooglePlay"

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 p2, 0x1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    return p2

    .line 23
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/P0$c;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/P0;->w1(Lcom/auraudio/music/ui/fragment/P0;)Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1, p3}, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->getItem(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/tools/DspManagerUtils;->checkIsDownloaded(Lcom/auraudio/music/tools/DspPluginItemInfo;)Z

    .line 36
    .line 37
    .line 38
    move-result p4

    .line 39
    if-nez p4, :cond_1

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/P0$c;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 42
    .line 43
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/P0;->u1(Lcom/auraudio/music/ui/fragment/P0;)Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const p3, 0x7f13023e

    .line 52
    .line 53
    .line 54
    invoke-static {p1, p3}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 55
    .line 56
    .line 57
    return p2

    .line 58
    :cond_1
    iget-object p4, p0, Lcom/auraudio/music/ui/fragment/P0$c;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p5

    .line 64
    invoke-static {p4, p5}, Lcom/auraudio/music/ui/fragment/P0;->x1(Lcom/auraudio/music/ui/fragment/P0;Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result p4

    .line 68
    if-eqz p4, :cond_2

    .line 69
    .line 70
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/P0$c;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 71
    .line 72
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/P0;->u1(Lcom/auraudio/music/ui/fragment/P0;)Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    const p3, 0x7f130242

    .line 81
    .line 82
    .line 83
    invoke-static {p1, p3}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 84
    .line 85
    .line 86
    return p2

    .line 87
    :cond_2
    new-instance p4, LP6/A;

    .line 88
    .line 89
    iget-object p5, p0, Lcom/auraudio/music/ui/fragment/P0$c;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 90
    .line 91
    invoke-static {p5}, Lcom/auraudio/music/ui/fragment/P0;->u1(Lcom/auraudio/music/ui/fragment/P0;)Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object p5

    .line 95
    const v0, 0x7f140154

    .line 96
    .line 97
    .line 98
    invoke-direct {p4, p5, v0}, LP6/A;-><init>(Landroid/content/Context;I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p4, p2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 102
    .line 103
    .line 104
    iget-object p5, p4, LP6/A;->f:Landroid/widget/TextView;

    .line 105
    .line 106
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$c;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 107
    .line 108
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    const v1, 0x7f130240

    .line 113
    .line 114
    .line 115
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {p5, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 120
    .line 121
    .line 122
    iget-object p5, p4, LP6/A;->c:Landroid/widget/TextView;

    .line 123
    .line 124
    new-instance v0, Lcom/auraudio/music/ui/fragment/P0$c$a;

    .line 125
    .line 126
    invoke-direct {v0, p0, p3, p1, p4}, Lcom/auraudio/music/ui/fragment/P0$c$a;-><init>(Lcom/auraudio/music/ui/fragment/P0$c;ILcom/auraudio/music/tools/DspPluginItemInfo;LP6/A;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p5, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 130
    .line 131
    .line 132
    iget-object p1, p4, LP6/A;->d:Landroid/widget/TextView;

    .line 133
    .line 134
    new-instance p3, Lcom/auraudio/music/ui/fragment/P0$c$b;

    .line 135
    .line 136
    invoke-direct {p3, p0, p4}, Lcom/auraudio/music/ui/fragment/P0$c$b;-><init>(Lcom/auraudio/music/ui/fragment/P0$c;LP6/A;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p4}, LP6/A;->show()V

    .line 143
    .line 144
    .line 145
    return p2
.end method
