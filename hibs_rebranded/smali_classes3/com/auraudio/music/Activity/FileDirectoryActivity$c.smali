.class public Lcom/auraudio/music/Activity/FileDirectoryActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/SortCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/FileDirectoryActivity;->v2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/io/File;

.field public final synthetic b:Lcom/auraudio/music/Activity/FileDirectoryActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/FileDirectoryActivity;Ljava/io/File;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$c;->b:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$c;->a:Ljava/io/File;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public UpdateDate(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$c;->b:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->w3(Lcom/auraudio/music/Activity/FileDirectoryActivity;Ljava/util/List;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$c;->b:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->u3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/ui/adapters/FileFilterAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$c;->b:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->v3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/FileFilterAdapter;->setdata(Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$c;->b:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 22
    .line 23
    iget-object v0, p1, Lcom/auraudio/music/Activity/FileDirectoryActivity;->b:Landroid/widget/TextView;

    .line 24
    .line 25
    invoke-static {p1}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->x3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/tools/FileExplorer;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$c;->b:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 37
    .line 38
    iget-object v0, p1, Lcom/auraudio/music/Activity/FileDirectoryActivity;->a:Landroid/widget/ListView;

    .line 39
    .line 40
    invoke-static {p1}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->u3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/ui/adapters/FileFilterAdapter;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v0, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$c;->b:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 48
    .line 49
    invoke-static {p1}, Lcom/auraudio/music/Activity/FileDirectoryActivity;->x3(Lcom/auraudio/music/Activity/FileDirectoryActivity;)Lcom/auraudio/music/tools/FileExplorer;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iget-object v0, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$c;->a:Ljava/io/File;

    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_0

    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$c;->b:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 78
    .line 79
    iget-object p1, p1, Lcom/auraudio/music/Activity/FileDirectoryActivity;->c:Landroid/widget/ImageView;

    .line 80
    .line 81
    const v0, 0x7f06040c

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/FileDirectoryActivity$c;->b:Lcom/auraudio/music/Activity/FileDirectoryActivity;

    .line 89
    .line 90
    iget-object p1, p1, Lcom/auraudio/music/Activity/FileDirectoryActivity;->c:Landroid/widget/ImageView;

    .line 91
    .line 92
    const v0, 0x7f0801d3

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 96
    .line 97
    .line 98
    :goto_0
    return-void
.end method
