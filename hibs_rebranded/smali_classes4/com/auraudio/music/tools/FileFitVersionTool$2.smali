.class Lcom/auraudio/music/tools/FileFitVersionTool$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/FileFitVersionTool;->showChooseDialog(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/FileFitVersionTool;

.field final synthetic val$isFirst:Z


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/FileFitVersionTool;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/FileFitVersionTool$2;->this$0:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/tools/FileFitVersionTool$2;->val$isFirst:Z

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/FileFitVersionTool$2;->this$0:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/FileFitVersionTool;->access$100(Lcom/auraudio/music/tools/FileFitVersionTool;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, LP6/A;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/auraudio/music/tools/FileFitVersionTool$2;->this$0:Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 14
    .line 15
    invoke-static {v2}, Lcom/auraudio/music/tools/FileFitVersionTool;->access$100(Lcom/auraudio/music/tools/FileFitVersionTool;)Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const v3, 0x7f140154

    .line 20
    .line 21
    .line 22
    invoke-direct {v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;I)V

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 27
    .line 28
    .line 29
    const v3, 0x7f0d02d2

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v3}, LP6/A;->o(I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, LP6/A;->s()Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Landroid/widget/TextView;

    .line 40
    .line 41
    iget-object v4, v1, LP6/A;->c:Landroid/widget/TextView;

    .line 42
    .line 43
    iget-object v5, v1, LP6/A;->d:Landroid/widget/TextView;

    .line 44
    .line 45
    iget-object v6, v1, LP6/A;->f:Landroid/widget/TextView;

    .line 46
    .line 47
    const v7, 0x7f1306da

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v7

    .line 54
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 55
    .line 56
    .line 57
    const v6, 0x7f1302e9

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    iget-boolean v7, p0, Lcom/auraudio/music/tools/FileFitVersionTool$2;->val$isFirst:Z

    .line 65
    .line 66
    if-nez v7, :cond_0

    .line 67
    .line 68
    new-instance v7, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    const v8, 0x7f130470

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v8, "\n"

    .line 84
    .line 85
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    :cond_0
    invoke-virtual {v3, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    const v3, 0x7f1305e6

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-virtual {v4, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 106
    .line 107
    .line 108
    new-instance v3, Lcom/auraudio/music/tools/FileFitVersionTool$2$1;

    .line 109
    .line 110
    invoke-direct {v3, p0, v1}, Lcom/auraudio/music/tools/FileFitVersionTool$2$1;-><init>(Lcom/auraudio/music/tools/FileFitVersionTool$2;LP6/A;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v4, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 114
    .line 115
    .line 116
    const v3, 0x7f1300ec

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v5, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 124
    .line 125
    .line 126
    new-instance v0, Lcom/auraudio/music/tools/FileFitVersionTool$2$2;

    .line 127
    .line 128
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/tools/FileFitVersionTool$2$2;-><init>(Lcom/auraudio/music/tools/FileFitVersionTool$2;LP6/A;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v5, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v1}, LP6/A;->show()V

    .line 135
    .line 136
    .line 137
    invoke-static {}, Lcom/auraudio/music/tools/FileFitVersionTool;->getInstance()Lcom/auraudio/music/tools/FileFitVersionTool;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    iput-boolean v2, v0, Lcom/auraudio/music/tools/FileFitVersionTool;->isDialogShowing:Z

    .line 142
    .line 143
    return-void
.end method
