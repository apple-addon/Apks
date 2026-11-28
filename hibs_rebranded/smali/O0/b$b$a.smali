.class public LO0/b$b$a;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO0/b$b;->g(LO0/b$d;)Landroid/os/AsyncTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Landroid/graphics/Bitmap;",
        "Ljava/lang/Void;",
        "LO0/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LO0/b$d;

.field public final synthetic b:LO0/b$b;


# direct methods
.method public constructor <init>(LO0/b$b;LO0/b$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO0/b$b$a;->b:LO0/b$b;

    .line 2
    .line 3
    iput-object p2, p0, LO0/b$b$a;->a:LO0/b$d;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public varargs a([Landroid/graphics/Bitmap;)LO0/b;
    .locals 2
    .annotation build Lf/Q;
    .end annotation

    .line 1
    :try_start_0
    iget-object p1, p0, LO0/b$b$a;->b:LO0/b$b;

    .line 2
    .line 3
    invoke-virtual {p1}, LO0/b$b;->f()LO0/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object p1

    .line 8
    :catch_0
    move-exception p1

    .line 9
    const-string v0, "Palette"

    .line 10
    .line 11
    const-string v1, "Exception thrown during async generate"

    .line 12
    .line 13
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    return-object p1
.end method

.method public b(LO0/b;)V
    .locals 1
    .param p1    # LO0/b;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LO0/b$b$a;->a:LO0/b$d;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LO0/b$d;->onGenerated(LO0/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation build Lf/Q;
    .end annotation

    .line 1
    check-cast p1, [Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LO0/b$b$a;->a([Landroid/graphics/Bitmap;)LO0/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    check-cast p1, LO0/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LO0/b$b$a;->b(LO0/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
