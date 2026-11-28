.class Lcom/hiby/music/sdk/net/smb/JcifsNgTool$1;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->initSearchTask(Lcom/hiby/music/sdk/net/smb/JcifsNgTool$SearchCallback;)Landroid/os/AsyncTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/sdk/net/smb/JcifsNgTool;

.field final synthetic val$callback:Lcom/hiby/music/sdk/net/smb/JcifsNgTool$SearchCallback;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/net/smb/JcifsNgTool;Lcom/hiby/music/sdk/net/smb/JcifsNgTool$SearchCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgTool$1;->this$0:Lcom/hiby/music/sdk/net/smb/JcifsNgTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgTool$1;->val$callback:Lcom/hiby/music/sdk/net/smb/JcifsNgTool$SearchCallback;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    :try_start_0
    invoke-static {}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool;->getSearchCIFSContext()Ldb/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, LLb/P;

    .line 6
    .line 7
    const-string v1, "smb://"

    .line 8
    .line 9
    invoke-interface {p1}, Ldb/d;->k()Ldb/d;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {v0, v1, p1}, LLb/P;-><init>(Ljava/lang/String;Ldb/d;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, LLb/P;->c1()[LLb/P;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    array-length v0, p1

    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x0

    .line 23
    :goto_0
    if-ge v2, v0, :cond_2

    .line 24
    .line 25
    aget-object v3, p1, v2

    .line 26
    .line 27
    invoke-virtual {v3}, LLb/P;->c1()[LLb/P;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    array-length v5, v4

    .line 32
    const/4 v6, 0x0

    .line 33
    :goto_1
    if-ge v6, v5, :cond_1

    .line 34
    .line 35
    aget-object v7, v4, v6
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/net/MalformedURLException; {:try_start_0 .. :try_end_0} :catch_1

    .line 36
    .line 37
    if-nez v7, :cond_0

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_0
    :try_start_1
    invoke-virtual {v7}, LLb/P;->X1()Ldb/G;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    invoke-interface {v8}, Ldb/G;->c()Ldb/b;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    invoke-interface {v8}, Ldb/b;->f()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    invoke-virtual {v7}, LLb/P;->X1()Ldb/G;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    invoke-interface {v7}, Ldb/G;->c()Ldb/b;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    invoke-interface {v7}, Ldb/b;->e()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    iget-object v9, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgTool$1;->val$callback:Lcom/hiby/music/sdk/net/smb/JcifsNgTool$SearchCallback;

    .line 65
    .line 66
    invoke-virtual {v3}, LLb/P;->getName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v10

    .line 70
    invoke-interface {v9, v10, v8, v7}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool$SearchCallback;->onServerSearch(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :catch_0
    move-exception v7

    .line 75
    :try_start_2
    invoke-static {v7}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_2
    .catch Ldb/e; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/net/MalformedURLException; {:try_start_2 .. :try_end_2} :catch_1

    .line 76
    .line 77
    .line 78
    :goto_2
    add-int/lit8 v6, v6, 0x1

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :catch_1
    move-exception p1

    .line 82
    goto :goto_3

    .line 83
    :catch_2
    move-exception p1

    .line 84
    goto :goto_4

    .line 85
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :goto_3
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    goto :goto_5

    .line 92
    :goto_4
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    :cond_2
    :goto_5
    const/4 p1, 0x0

    .line 96
    return-object p1
.end method

.method public onCancelled()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/os/AsyncTask;->onCancelled()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgTool$1;->val$callback:Lcom/hiby/music/sdk/net/smb/JcifsNgTool$SearchCallback;

    .line 5
    .line 6
    invoke-interface {v0}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool$SearchCallback;->onCompleted()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/os/AsyncTask;->onPostExecute(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgTool$1;->val$callback:Lcom/hiby/music/sdk/net/smb/JcifsNgTool$SearchCallback;

    .line 5
    .line 6
    invoke-interface {p1}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool$SearchCallback;->onCompleted()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onPreExecute()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/os/AsyncTask;->onPreExecute()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/hiby/music/sdk/net/smb/JcifsNgTool$1;->val$callback:Lcom/hiby/music/sdk/net/smb/JcifsNgTool$SearchCallback;

    .line 5
    .line 6
    invoke-interface {v0}, Lcom/hiby/music/sdk/net/smb/JcifsNgTool$SearchCallback;->onStart()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
