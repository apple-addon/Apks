.class public LU5/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LU5/a;
.implements LR5/c;


# instance fields
.field public a:Ljava/lang/String;

.field public b:LX5/a;

.field public c:LR5/e;

.field public d:Landroid/content/Context;

.field public e:Z


# direct methods
.method public constructor <init>(ZLandroid/content/Context;Ljava/lang/String;LX5/a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LR5/e;

    .line 5
    .line 6
    invoke-direct {v0}, LR5/e;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LU5/b;->c:LR5/e;

    .line 10
    .line 11
    iput-object p2, p0, LU5/b;->d:Landroid/content/Context;

    .line 12
    .line 13
    iput-object p3, p0, LU5/b;->a:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p4, p0, LU5/b;->b:LX5/a;

    .line 16
    .line 17
    iput-boolean p1, p0, LU5/b;->e:Z

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public a(Lretrofit2/Retrofit;)V
    .locals 1

    .line 1
    iget-object v0, p0, LU5/b;->b:LX5/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LX5/a;->d(Lretrofit2/Retrofit;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(J)V
    .locals 1

    .line 1
    iget-object v0, p0, LU5/b;->c:LR5/e;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LR5/e;->e(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getData()V
    .locals 4

    .line 1
    iget-object v0, p0, LU5/b;->b:LX5/a;

    .line 2
    .line 3
    invoke-interface {v0}, LX5/a;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LU5/b;->b:LX5/a;

    .line 10
    .line 11
    invoke-interface {v0}, LX5/a;->c()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, LU5/b;->c:LR5/e;

    .line 15
    .line 16
    iget-boolean v1, p0, LU5/b;->e:Z

    .line 17
    .line 18
    iget-object v2, p0, LU5/b;->d:Landroid/content/Context;

    .line 19
    .line 20
    iget-object v3, p0, LU5/b;->a:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v0, v1, v2, p0, v3}, LR5/e;->a(ZLandroid/content/Context;LR5/c;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
