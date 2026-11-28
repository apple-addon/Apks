.class public LP6/V1$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/V1;->n(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/CheckBox;

.field public final synthetic b:LP6/V1;


# direct methods
.method public constructor <init>(LP6/V1;Landroid/widget/CheckBox;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/V1$c;->b:LP6/V1;

    .line 2
    .line 3
    iput-object p2, p0, LP6/V1$c;->a:Landroid/widget/CheckBox;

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
    .locals 5

    .line 1
    iget-object p1, p0, LP6/V1$c;->b:LP6/V1;

    .line 2
    .line 3
    invoke-static {p1}, LP6/V1;->f(LP6/V1;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    xor-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    invoke-static {p1, v0}, LP6/V1;->g(LP6/V1;Z)Z

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LP6/V1$c;->b:LP6/V1;

    .line 13
    .line 14
    invoke-static {p1}, LP6/V1;->f(LP6/V1;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object v0, p0, LP6/V1$c;->a:Landroid/widget/CheckBox;

    .line 25
    .line 26
    const v1, 0x7f0802f7

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget-object v0, p0, LP6/V1$c;->a:Landroid/widget/CheckBox;

    .line 38
    .line 39
    const v1, 0x7f0802f6

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 43
    .line 44
    .line 45
    :goto_0
    iget-object p1, p0, LP6/V1$c;->a:Landroid/widget/CheckBox;

    .line 46
    .line 47
    iget-object v0, p0, LP6/V1$c;->b:LP6/V1;

    .line 48
    .line 49
    invoke-static {v0}, LP6/V1;->f(LP6/V1;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, LP6/V1$c;->b:LP6/V1;

    .line 57
    .line 58
    invoke-static {p1}, LP6/V1;->f(LP6/V1;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    invoke-static {p1}, LE5/r;->r(Z)V

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_2

    .line 74
    .line 75
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iget-object v0, p0, LP6/V1$c;->b:LP6/V1;

    .line 80
    .line 81
    invoke-static {v0}, LP6/V1;->f(LP6/V1;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    const v1, 0x7f1306d7

    .line 86
    .line 87
    .line 88
    const-string v2, ","

    .line 89
    .line 90
    if-eqz v0, :cond_1

    .line 91
    .line 92
    new-instance v0, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 95
    .line 96
    .line 97
    iget-object v3, p0, LP6/V1$c;->b:LP6/V1;

    .line 98
    .line 99
    iget-object v3, v3, LP6/V1;->a:Landroid/content/Context;

    .line 100
    .line 101
    const v4, 0x7f13011a

    .line 102
    .line 103
    .line 104
    :goto_1
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    iget-object v2, p0, LP6/V1$c;->b:LP6/V1;

    .line 115
    .line 116
    iget-object v2, v2, LP6/V1;->a:Landroid/content/Context;

    .line 117
    .line 118
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    goto :goto_2

    .line 130
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 133
    .line 134
    .line 135
    iget-object v3, p0, LP6/V1$c;->b:LP6/V1;

    .line 136
    .line 137
    iget-object v3, v3, LP6/V1;->a:Landroid/content/Context;

    .line 138
    .line 139
    const v4, 0x7f130104

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :goto_2
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    :cond_2
    return-void
.end method
