.class public Lcom/auraudio/music/ui/fragment/e1$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/e1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "j"
.end annotation


# instance fields
.field public a:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

.field public b:Z

.field public c:Z

.field public final synthetic d:Lcom/auraudio/music/ui/fragment/e1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/e1;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1$j;->d:Lcom/auraudio/music/ui/fragment/e1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/e1$j;->a:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/auraudio/music/ui/fragment/e1$j;->b:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/auraudio/music/ui/fragment/e1$j;->c:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/ui/fragment/e1$c;->a:[I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e1$j;->a:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_3

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    if-eq v0, v1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$j;->d:Lcom/auraudio/music/ui/fragment/e1;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/e1;->B1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/e1$j;->b:Z

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$j;->d:Lcom/auraudio/music/ui/fragment/e1;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/e1;->B1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem;->getCheckBox()Landroid/widget/CheckBox;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/e1$j;->c:Z

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$j;->d:Lcom/auraudio/music/ui/fragment/e1;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/e1;->A1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/e1$j;->b:Z

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$j;->d:Lcom/auraudio/music/ui/fragment/e1;

    .line 63
    .line 64
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/e1;->A1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem;->getCheckBox()Landroid/widget/CheckBox;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/e1$j;->c:Z

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$j;->d:Lcom/auraudio/music/ui/fragment/e1;

    .line 79
    .line 80
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/e1;->z1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/e1$j;->b:Z

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 87
    .line 88
    .line 89
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$j;->d:Lcom/auraudio/music/ui/fragment/e1;

    .line 90
    .line 91
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/e1;->z1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem;->getCheckBox()Landroid/widget/CheckBox;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/e1$j;->c:Z

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$j;->d:Lcom/auraudio/music/ui/fragment/e1;

    .line 106
    .line 107
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/e1;->y1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/e1$j;->b:Z

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$j;->d:Lcom/auraudio/music/ui/fragment/e1;

    .line 117
    .line 118
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/e1;->y1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/ui/widgets/AdavabcedItem;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/AdavabcedItem;->getCheckBox()Landroid/widget/CheckBox;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    iget-boolean v1, p0, Lcom/auraudio/music/ui/fragment/e1$j;->c:Z

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 129
    .line 130
    .line 131
    :goto_0
    return-void
.end method
