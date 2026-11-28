.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->onEvent(Lcom/auraudio/music/smartplayer/event/PayResultEvent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LP6/A;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 9
    .line 10
    const v2, 0x7f140154

    .line 11
    .line 12
    .line 13
    const/16 v3, 0x60

    .line 14
    .line 15
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 25
    .line 26
    const v4, 0x7f1306da

    .line 27
    .line 28
    .line 29
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    new-instance v2, Landroid/widget/TextView;

    .line 37
    .line 38
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 39
    .line 40
    invoke-direct {v2, v3}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 41
    .line 42
    .line 43
    const v3, 0x7f130220

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(I)V

    .line 47
    .line 48
    .line 49
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;->a:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity;

    .line 50
    .line 51
    const/high16 v4, 0x41200000    # 10.0f

    .line 52
    .line 53
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    invoke-virtual {v2, v3, v3, v3, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 61
    .line 62
    .line 63
    const/high16 v1, 0x41700000    # 15.0f

    .line 64
    .line 65
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 66
    .line 67
    .line 68
    const v1, -0x777778

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v2}, LP6/A;->p(Landroid/view/View;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, LP6/A;->show()V

    .line 78
    .line 79
    .line 80
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 81
    .line 82
    const v2, 0x7f130159

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 86
    .line 87
    .line 88
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 89
    .line 90
    const v2, 0x7f13015a

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 94
    .line 95
    .line 96
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 97
    .line 98
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b$a;

    .line 99
    .line 100
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 107
    .line 108
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b$b;

    .line 109
    .line 110
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderDetailsMallActivity$b;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 114
    .line 115
    .line 116
    return-void
.end method
