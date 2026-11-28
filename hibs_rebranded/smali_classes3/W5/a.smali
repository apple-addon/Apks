.class public LW5/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LW5/b;
.implements LT5/b;


# instance fields
.field public a:LT5/a;

.field public b:LY5/a;

.field public final c:Landroid/widget/ProgressBar;


# direct methods
.method public constructor <init>(LY5/a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LT5/a;

    .line 5
    .line 6
    invoke-direct {v0}, LT5/a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LW5/a;->a:LT5/a;

    .line 10
    .line 11
    iput-object p1, p0, LW5/a;->b:LY5/a;

    .line 12
    .line 13
    invoke-interface {p1}, LY5/a;->getProgress()Landroid/widget/ProgressBar;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, LW5/a;->c:Landroid/widget/ProgressBar;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 2

    .line 1
    iget-object v0, p0, LW5/a;->b:LY5/a;

    .line 2
    .line 3
    invoke-interface {v0}, LY5/a;->d()LT5/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, p1, p2, p3, p4}, LT5/b;->a(JJ)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LW5/a;->c:Landroid/widget/ProgressBar;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    long-to-int v1, p3

    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, LW5/a;->c:Landroid/widget/ProgressBar;

    .line 21
    .line 22
    long-to-int v1, p1

    .line 23
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 24
    .line 25
    .line 26
    :cond_1
    cmp-long v0, p1, p3

    .line 27
    .line 28
    if-ltz v0, :cond_2

    .line 29
    .line 30
    iget-object p1, p0, LW5/a;->b:LY5/a;

    .line 31
    .line 32
    invoke-interface {p1}, LY5/a;->e()V

    .line 33
    .line 34
    .line 35
    :cond_2
    return-void
.end method

.method public b(Ljava/io/File;Ljava/lang/String;Lokhttp3/MediaType;)Lokhttp3/MultipartBody$Part;
    .locals 1

    .line 1
    iget-object v0, p0, LW5/a;->a:LT5/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p3, p2, p0}, LT5/a;->a(Ljava/io/File;Lokhttp3/MediaType;Ljava/lang/String;LT5/b;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LW5/a;->a:LT5/a;

    .line 7
    .line 8
    invoke-virtual {p1}, LT5/a;->b()Lokhttp3/MultipartBody$Part;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method
