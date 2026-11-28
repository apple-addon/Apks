.class public Lcom/auraudio/music/Activity/FileDirectoryActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/FileDirectoryActivity;->v2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/FileDirectoryActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/FileDirectoryActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$e;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$e;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->x3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/tools/FileExplorer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$e;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->x3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/tools/FileExplorer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$e;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/FileExplorer;->back(Landroid/content/Context;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$e;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 25
    .line 26
    invoke-static {p1}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->x3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/tools/FileExplorer;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance v0, Lcom/auraudio/music/Activity/FileDirectoryActivity$e$a;

    .line 31
    .line 32
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/FileDirectoryActivity$e$a;-><init>(Lcom/auraudio/music/Activity/FileDirectoryActivity$e;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$e;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 39
    .line 40
    invoke-static {p1}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->y3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    const/4 v0, 0x1

    .line 49
    if-le p1, v0, :cond_0

    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$e;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->x3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/tools/FileExplorer;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget-object v1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$e;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 70
    .line 71
    invoke-static {v1}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->y3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Ljava/io/File;

    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_0

    .line 90
    .line 91
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$e;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 92
    .line 93
    iget-object p1, p1, Lcom/auraudio/music/Activity/FileDirectoryActivity;->c:Landroid/widget/ImageView;

    .line 94
    .line 95
    const v0, 0x7f06040c

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 99
    .line 100
    .line 101
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$e;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 102
    .line 103
    iget-object v0, p1, Lcom/auraudio/music/Activity/FileDirectoryActivity;->b:Landroid/widget/TextView;

    .line 104
    .line 105
    invoke-static {p1}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->x3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/tools/FileExplorer;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p1}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    return-void
.end method
