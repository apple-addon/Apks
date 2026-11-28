.class public LX5/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX5/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX5/c$b;
    }
.end annotation


# static fields
.field public static i:LX5/c;


# instance fields
.field public a:Landroid/widget/ProgressBar;

.field public b:Landroid/app/AlertDialog;

.field public c:Z

.field public d:Landroid/content/Context;

.field public e:LX5/d;

.field public f:Ljava/lang/String;

.field public g:LX5/b;

.field public h:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, LX5/c;->c:Z

    return-void
.end method

.method public synthetic constructor <init>(LX5/c$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LX5/c;-><init>()V

    return-void
.end method

.method public static g()LX5/c;
    .locals 1

    .line 1
    sget-object v0, LX5/c;->i:LX5/c;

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

.method public static h(Landroid/content/Context;Ljava/lang/String;LX5/d;)LX5/c;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/16 v1, 0x2f

    .line 12
    .line 13
    if-ne v0, v1, :cond_2

    .line 14
    .line 15
    sget-object v0, LX5/c;->i:LX5/c;

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    const-class v0, LX5/c;

    .line 20
    .line 21
    monitor-enter v0

    .line 22
    :try_start_0
    sget-object v1, LX5/c;->i:LX5/c;

    .line 23
    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    sget-object v1, LX5/c$b;->a:LX5/c;

    .line 27
    .line 28
    sput-object v1, LX5/c;->i:LX5/c;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception p0

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    :goto_0
    monitor-exit v0

    .line 34
    goto :goto_2

    .line 35
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    throw p0

    .line 37
    :cond_1
    :goto_2
    sget-object v0, LX5/c;->i:LX5/c;

    .line 38
    .line 39
    invoke-virtual {v0, p2}, LX5/c;->j(LX5/d;)V

    .line 40
    .line 41
    .line 42
    sget-object p2, LX5/c;->i:LX5/c;

    .line 43
    .line 44
    invoke-virtual {p2, p1}, LX5/c;->l(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sget-object p1, LX5/c;->i:LX5/c;

    .line 48
    .line 49
    invoke-virtual {p1, p0}, LX5/c;->k(Landroid/content/Context;)V

    .line 50
    .line 51
    .line 52
    sget-object p0, LX5/c;->i:LX5/c;

    .line 53
    .line 54
    return-object p0

    .line 55
    :cond_2
    new-instance p0, LZ5/a;

    .line 56
    .line 57
    const/4 p1, -0x1

    .line 58
    const-string p2, "\u8def\u5f84\u5fc5\u987b\u4ee5/\u7ed3\u5c3e"

    .line 59
    .line 60
    invoke-direct {p0, p1, p2}, LZ5/a;-><init>(ILjava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LX5/c;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public b(Z)LX5/c;
    .locals 3

    .line 1
    new-instance v0, LU5/b;

    .line 2
    .line 3
    iget-object v1, p0, LX5/c;->d:Landroid/content/Context;

    .line 4
    .line 5
    sget-object v2, LX5/c;->i:LX5/c;

    .line 6
    .line 7
    iget-object v2, v2, LX5/c;->f:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2, p0}, LU5/b;-><init>(ZLandroid/content/Context;Ljava/lang/String;LX5/a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, LU5/b;->getData()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public c()V
    .locals 0

    .line 1
    return-void
.end method

.method public d(Lretrofit2/Retrofit;)V
    .locals 1

    .line 1
    iget-object v0, p0, LX5/c;->e:LX5/d;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LX5/d;->a(Lretrofit2/Retrofit;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e()V
    .locals 1

    .line 1
    iget-object v0, p0, LX5/c;->b:Landroid/app/AlertDialog;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LX5/c;->b:Landroid/app/AlertDialog;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public f()Landroid/app/AlertDialog;
    .locals 1

    .line 1
    iget-object v0, p0, LX5/c;->b:Landroid/app/AlertDialog;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LX5/c;->h:Z

    .line 2
    .line 3
    return-void
.end method

.method public final j(LX5/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX5/c;->e:LX5/d;

    .line 2
    .line 3
    return-void
.end method

.method public final k(Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX5/c;->d:Landroid/content/Context;

    .line 2
    .line 3
    return-void
.end method

.method public final l(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX5/c;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public m()LX5/c;
    .locals 4

    .line 1
    new-instance v0, LU5/b;

    .line 2
    .line 3
    iget-object v1, p0, LX5/c;->d:Landroid/content/Context;

    .line 4
    .line 5
    sget-object v2, LX5/c;->i:LX5/c;

    .line 6
    .line 7
    iget-object v2, v2, LX5/c;->f:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v0, v3, v1, v2, p0}, LU5/b;-><init>(ZLandroid/content/Context;Ljava/lang/String;LX5/a;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, LU5/b;->getData()V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public n(J)LX5/c;
    .locals 4

    .line 1
    new-instance v0, LU5/b;

    .line 2
    .line 3
    iget-object v1, p0, LX5/c;->d:Landroid/content/Context;

    .line 4
    .line 5
    sget-object v2, LX5/c;->i:LX5/c;

    .line 6
    .line 7
    iget-object v2, v2, LX5/c;->f:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v0, v3, v1, v2, p0}, LU5/b;-><init>(ZLandroid/content/Context;Ljava/lang/String;LX5/a;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, LU5/b;->b(J)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, LU5/b;->getData()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method
