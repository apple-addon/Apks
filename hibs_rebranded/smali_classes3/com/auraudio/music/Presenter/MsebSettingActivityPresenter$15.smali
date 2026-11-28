.class Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showRangeChangeDialog()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

.field final synthetic val$dialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->val$dialog:LP6/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a06e7

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Landroid/widget/CheckBox;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Landroid/widget/CheckBox;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1, v3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 31
    .line 32
    invoke-static {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$800(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Landroid/widget/CheckBox;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1, v3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 40
    .line 41
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 42
    .line 43
    invoke-interface {p1, v2}, Lt5/G$a;->L(I)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    const v1, 0x7f0a06e8

    .line 52
    .line 53
    .line 54
    if-ne v0, v1, :cond_1

    .line 55
    .line 56
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Landroid/widget/CheckBox;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1, v3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 66
    .line 67
    invoke-static {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Landroid/widget/CheckBox;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 75
    .line 76
    invoke-static {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$800(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Landroid/widget/CheckBox;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1, v3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 84
    .line 85
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 86
    .line 87
    const/4 v0, 0x2

    .line 88
    invoke-interface {p1, v0}, Lt5/G$a;->L(I)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    const v0, 0x7f0a06e6

    .line 97
    .line 98
    .line 99
    if-ne p1, v0, :cond_2

    .line 100
    .line 101
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 102
    .line 103
    invoke-static {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Landroid/widget/CheckBox;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1, v3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 108
    .line 109
    .line 110
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 111
    .line 112
    invoke-static {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Landroid/widget/CheckBox;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1, v3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 117
    .line 118
    .line 119
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 120
    .line 121
    invoke-static {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$800(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Landroid/widget/CheckBox;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 126
    .line 127
    .line 128
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 129
    .line 130
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 131
    .line 132
    const/4 v0, 0x3

    .line 133
    invoke-interface {p1, v0}, Lt5/G$a;->L(I)V

    .line 134
    .line 135
    .line 136
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 137
    .line 138
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 139
    .line 140
    invoke-interface {p1}, Lt5/G$a;->C()V

    .line 141
    .line 142
    .line 143
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$15;->val$dialog:LP6/A;

    .line 144
    .line 145
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 146
    .line 147
    .line 148
    return-void
.end method
