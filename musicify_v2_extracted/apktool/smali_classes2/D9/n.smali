.class public final LD9/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ls8/j$b;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LD9/n;->a:Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, LD9/n;->a:Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->h:Ljava/lang/String;

    .line 5
    .line 6
    iget v2, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->j:I

    .line 7
    .line 8
    iget-boolean v3, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->i:Z

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    invoke-static {v1, v2, v3, v4}, LF9/o;->k(Ljava/lang/String;IZLcom/apple/android/music/model/BaseContentItem;)LM6/d;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    :try_start_0
    iget-boolean v5, p0, LD9/e;->a:Z

    .line 16
    .line 17
    if-nez v5, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, v4, v0}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->p(LM6/d;Z)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catch_0
    move-exception v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-static {v2}, LF9/o;->u(I)Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-eqz v5, :cond_1

    .line 30
    .line 31
    invoke-static {v2, v1, v3}, LF9/o;->d(ILjava/lang/String;Z)Lzh/m;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v2, LD9/j;

    .line 36
    .line 37
    invoke-direct {v2, p0, v4}, LD9/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance v3, LD9/k;

    .line 41
    .line 42
    invoke-direct {v3, p0, v0}, LD9/k;-><init>(Ljava/lang/Object;I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v2, v3}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->a()V

    .line 50
    .line 51
    .line 52
    new-instance v1, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    const-string v2, "RemoveOfflineAvailableMLAction2 There was an exception while trying to clear the item downloaded state  of an entity with type "

    .line 55
    .line 56
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object v2, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 60
    .line 61
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v3, " and exception is "

    .line 69
    .line 70
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {p0, v2, v0}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->q(Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :cond_1
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    iget-object p0, p0, LD9/n;->a:Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
