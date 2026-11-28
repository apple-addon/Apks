.class public LY5/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY5/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LY5/b$a;
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/app/AlertDialog;

.field public c:Landroid/widget/ProgressBar;

.field public final d:LW5/a;

.field public e:Ljava/io/File;

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Z

.field public i:LY5/b$a;

.field public j:LT5/b;


# direct methods
.method public constructor <init>(Landroid/content/Context;ZLjava/io/File;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-boolean p2, p0, LY5/b;->h:Z

    .line 3
    iput-object p3, p0, LY5/b;->e:Ljava/io/File;

    .line 4
    iput-object p4, p0, LY5/b;->f:Ljava/lang/String;

    .line 5
    iput-object p5, p0, LY5/b;->g:Ljava/lang/String;

    .line 6
    iput-object p1, p0, LY5/b;->a:Landroid/content/Context;

    if-eqz p2, :cond_0

    .line 7
    invoke-virtual {p0}, LY5/b;->b()V

    .line 8
    :cond_0
    new-instance p1, LW5/a;

    invoke-direct {p1, p0}, LW5/a;-><init>(LY5/a;)V

    iput-object p1, p0, LY5/b;->d:LW5/a;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;ZLjava/io/File;Ljava/lang/String;Ljava/lang/String;LY5/b$a;)V
    .locals 0

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-boolean p2, p0, LY5/b;->h:Z

    .line 11
    iput-object p3, p0, LY5/b;->e:Ljava/io/File;

    .line 12
    iput-object p4, p0, LY5/b;->f:Ljava/lang/String;

    .line 13
    iput-object p5, p0, LY5/b;->g:Ljava/lang/String;

    .line 14
    iput-object p1, p0, LY5/b;->a:Landroid/content/Context;

    .line 15
    iput-object p6, p0, LY5/b;->i:LY5/b$a;

    if-eqz p2, :cond_0

    .line 16
    invoke-virtual {p0}, LY5/b;->b()V

    .line 17
    :cond_0
    new-instance p1, LW5/a;

    invoke-direct {p1, p0}, LW5/a;-><init>(LY5/a;)V

    iput-object p1, p0, LY5/b;->d:LW5/a;

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LY5/b;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public b()V
    .locals 0

    .line 1
    return-void
.end method

.method public c()Lokhttp3/MultipartBody$Part;
    .locals 4

    .line 1
    iget-object v0, p0, LY5/b;->d:LW5/a;

    .line 2
    .line 3
    iget-object v1, p0, LY5/b;->e:Ljava/io/File;

    .line 4
    .line 5
    iget-object v2, p0, LY5/b;->f:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, LY5/b;->g:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v3}, Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v0, v1, v2, v3}, LW5/a;->b(Ljava/io/File;Ljava/lang/String;Lokhttp3/MediaType;)Lokhttp3/MultipartBody$Part;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public d()LT5/b;
    .locals 1

    .line 1
    iget-object v0, p0, LY5/b;->j:LT5/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    return-object v0
.end method

.method public e()V
    .locals 1

    .line 1
    iget-object v0, p0, LY5/b;->b:Landroid/app/AlertDialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public f(LT5/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY5/b;->j:LT5/b;

    .line 2
    .line 3
    return-void
.end method

.method public getProgress()Landroid/widget/ProgressBar;
    .locals 1

    .line 1
    iget-object v0, p0, LY5/b;->c:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object v0
.end method
