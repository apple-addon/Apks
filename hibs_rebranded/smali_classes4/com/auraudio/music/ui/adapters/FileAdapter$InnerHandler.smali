.class Lcom/auraudio/music/ui/adapters/FileAdapter$InnerHandler;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/FileAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "InnerHandler"
.end annotation


# instance fields
.field private fileAdapterWeakReference:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/auraudio/music/ui/adapters/FileAdapter;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lcom/auraudio/music/ui/adapters/FileAdapter;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 3
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$InnerHandler;->fileAdapterWeakReference:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/ui/adapters/FileAdapter;Lcom/auraudio/music/ui/adapters/FileAdapter$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter$InnerHandler;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter;)V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter$InnerHandler;->fileAdapterWeakReference:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$1700(Lcom/auraudio/music/ui/adapters/FileAdapter;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$500(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const v2, 0x7f130634

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-static {p1, v1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$500(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$1700(Lcom/auraudio/music/ui/adapters/FileAdapter;)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    const/4 v3, 0x1

    .line 57
    new-array v3, v3, [Ljava/lang/Object;

    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    aput-object v2, v3, v4

    .line 61
    .line 62
    const v2, 0x7f130696

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v2, v3}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-static {p1, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    :goto_0
    iget-object p1, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 73
    .line 74
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 75
    .line 76
    .line 77
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->access$700(Lcom/auraudio/music/ui/adapters/FileAdapter;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    const-string v1, "\u6dfb\u52a0\u64ad\u653e\u5217\u8868\u540e\uff0c\u6210\u529f\u6e05\u9664\u9009\u62e9\u6570\u636e\uff01"

    .line 82
    .line 83
    invoke-static {p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->cancelSelect()V

    .line 87
    .line 88
    .line 89
    return-void
.end method
