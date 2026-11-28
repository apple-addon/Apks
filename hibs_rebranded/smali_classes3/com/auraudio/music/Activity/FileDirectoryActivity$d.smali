.class public Lcom/auraudio/music/Activity/FileDirectoryActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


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
    iput-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$d;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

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
    .locals 0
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
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$d;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->v3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/io/File;

    .line 12
    .line 13
    iget-object p2, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$d;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 14
    .line 15
    invoke-static {p2}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->x3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/tools/FileExplorer;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    iget-object p2, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$d;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 22
    .line 23
    iget-object p2, p2, Lcom/auraudio/music/Activity/FileDirectoryActivity;->b:Landroid/widget/TextView;

    .line 24
    .line 25
    new-instance p3, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    iget-object p4, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$d;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 31
    .line 32
    invoke-static {p4}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->x3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/tools/FileExplorer;

    .line 33
    .line 34
    .line 35
    move-result-object p4

    .line 36
    invoke-virtual {p4}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p4

    .line 40
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p4, "/"

    .line 44
    .line 45
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p4

    .line 52
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p3

    .line 59
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 60
    .line 61
    .line 62
    :cond_0
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    if-eqz p2, :cond_1

    .line 67
    .line 68
    iget-object p2, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$d;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 69
    .line 70
    invoke-static {p2}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->x3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/tools/FileExplorer;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-virtual {p2, p1}, Lcom/auraudio/music/tools/FileExplorer;->gotoDir(Ljava/io/File;)Z

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$d;->a:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 78
    .line 79
    invoke-static {p1}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->x3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/tools/FileExplorer;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    new-instance p2, Lcom/auraudio/music/Activity/FileDirectoryActivity$d$a;

    .line 84
    .line 85
    invoke-direct {p2, p0}, Lcom/auraudio/music/Activity/FileDirectoryActivity$d$a;-><init>(Lcom/auraudio/music/Activity/FileDirectoryActivity$d;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 89
    .line 90
    .line 91
    :cond_1
    return-void
.end method
