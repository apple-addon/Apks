.class public Lcom/auraudio/music/ui/fragment/O0$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "g"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/O0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/O0;Lcom/auraudio/music/ui/fragment/O0$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/O0$g;-><init>(Lcom/auraudio/music/ui/fragment/O0;)V

    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 2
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
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->W1(Lcom/auraudio/music/ui/fragment/O0;)Landroid/widget/ImageView;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    sput-boolean p2, Lcom/auraudio/music/ui/fragment/O0;->H:Z

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/O0;->d:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 16
    .line 17
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Ljava/io/File;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    .line 26
    .line 27
    .line 28
    move-result p3

    .line 29
    if-eqz p3, :cond_0

    .line 30
    .line 31
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 32
    .line 33
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/O0;->X1(Lcom/auraudio/music/ui/fragment/O0;)Landroid/widget/TextView;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p4

    .line 41
    invoke-virtual {p3, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 45
    .line 46
    invoke-static {p3, p1}, Lcom/auraudio/music/ui/fragment/O0;->Z1(Lcom/auraudio/music/ui/fragment/O0;Ljava/io/File;)V

    .line 47
    .line 48
    .line 49
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 50
    .line 51
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/O0;->X1(Lcom/auraudio/music/ui/fragment/O0;)Landroid/widget/TextView;

    .line 52
    .line 53
    .line 54
    move-result-object p3

    .line 55
    invoke-virtual {p3}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    invoke-interface {p3}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    sput-object p3, Lcom/auraudio/music/ui/fragment/O0;->L:Ljava/lang/String;

    .line 64
    .line 65
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 66
    .line 67
    iget-object p3, p3, Lcom/auraudio/music/ui/fragment/O0;->b:Landroid/widget/ListView;

    .line 68
    .line 69
    invoke-virtual {p3}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 70
    .line 71
    .line 72
    move-result p3

    .line 73
    sput p3, Lcom/auraudio/music/ui/fragment/O0;->D:I

    .line 74
    .line 75
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 76
    .line 77
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/O0;->a2(Lcom/auraudio/music/ui/fragment/O0;)Ljava/util/HashMap;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p4

    .line 85
    new-instance p5, Lcom/auraudio/music/ui/fragment/O0$i;

    .line 86
    .line 87
    sget v0, Lcom/auraudio/music/ui/fragment/O0;->D:I

    .line 88
    .line 89
    sget v1, Lcom/auraudio/music/ui/fragment/O0;->E:I

    .line 90
    .line 91
    invoke-direct {p5, v0, v1}, Lcom/auraudio/music/ui/fragment/O0$i;-><init>(II)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p3, p4, p5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 98
    .line 99
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/O0;->S1(Lcom/auraudio/music/ui/fragment/O0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 100
    .line 101
    .line 102
    move-result-object p3

    .line 103
    invoke-virtual {p3, p1}, Lcom/auraudio/music/tools/FileExplorer;->gotoDir(Ljava/io/File;)Z

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 107
    .line 108
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->s1(Lcom/auraudio/music/ui/fragment/O0;)Landroid/widget/ProgressBar;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 113
    .line 114
    .line 115
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 116
    .line 117
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->S1(Lcom/auraudio/music/ui/fragment/O0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    new-instance p2, Lcom/auraudio/music/ui/fragment/O0$g$a;

    .line 122
    .line 123
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/fragment/O0$g$a;-><init>(Lcom/auraudio/music/ui/fragment/O0$g;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 127
    .line 128
    .line 129
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 130
    .line 131
    iget-object p2, p1, Lcom/auraudio/music/ui/fragment/O0;->j:Ljava/util/List;

    .line 132
    .line 133
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/fragment/O0;->w1(Lcom/auraudio/music/ui/fragment/O0;Ljava/util/List;)Ljava/util/List;

    .line 134
    .line 135
    .line 136
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$g;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 137
    .line 138
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->S1(Lcom/auraudio/music/ui/fragment/O0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/fragment/O0;->V1(Lcom/auraudio/music/ui/fragment/O0;Lcom/auraudio/music/tools/FileExplorer;)Lcom/auraudio/music/tools/FileExplorer;

    .line 143
    .line 144
    .line 145
    return-void
.end method
