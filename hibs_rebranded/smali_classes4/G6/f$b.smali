.class public LG6/f$b;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG6/f;->c(LG6/h;LG6/f$d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Ljava/lang/Void;",
        "Ljava/lang/Void;",
        "Ljava/util/List<",
        "Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LG6/f$d;

.field public final synthetic b:LG6/h;


# direct methods
.method public constructor <init>(LG6/f$d;LG6/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG6/f$b;->a:LG6/f$d;

    .line 2
    .line 3
    iput-object p2, p0, LG6/f$b;->b:LG6/h;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public varargs a([Ljava/lang/Void;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Void;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LG6/f$b;->b:LG6/h;

    .line 2
    .line 3
    invoke-static {p1}, LG6/f;->d(LG6/h;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/RecorderAudioItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG6/f$b;->a:LG6/f$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LG6/f$d;->b(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Void;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG6/f$b;->a([Ljava/lang/Void;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LG6/f$b;->b(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPreExecute()V
    .locals 1

    .line 1
    iget-object v0, p0, LG6/f$b;->a:LG6/f$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LG6/f$d;->a()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
