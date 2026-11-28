.class public LF4/b$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF4/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF4/b$a;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LF4/b$a;


# direct methods
.method public constructor <init>(LF4/b$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF4/b$a$a;->a:LF4/b$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LF4/a;)V
    .locals 4

    .line 1
    iget-object v0, p0, LF4/b$a$a;->a:LF4/b$a;

    .line 2
    .line 3
    iget-object v1, v0, LF4/b$a;->e:LF4/b;

    .line 4
    .line 5
    iget-object v2, v0, LF4/b$a;->a:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v0, v0, LF4/b$a;->b:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v1, v2, v0, p1}, LF4/b;->a(LF4/b;Ljava/lang/String;Ljava/lang/String;LF4/a;)LF4/g;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, LF4/f;

    .line 14
    .line 15
    invoke-direct {v0}, LF4/f;-><init>()V

    .line 16
    .line 17
    .line 18
    :try_start_0
    iget-object v1, p0, LF4/b$a$a;->a:LF4/b$a;

    .line 19
    .line 20
    iget-object v1, v1, LF4/b$a;->c:Ljava/io/File;

    .line 21
    .line 22
    invoke-virtual {v0, p1, v1}, LF4/f;->c(LF4/g;Ljava/io/File;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, LF4/b$a$a;->a:LF4/b$a;

    .line 26
    .line 27
    iget-object v1, v1, LF4/b$a;->e:LF4/b;

    .line 28
    .line 29
    invoke-static {v1}, LF4/b;->b(LF4/b;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "EmailSendHelper"

    .line 33
    .line 34
    const-string v2, "startToSend success!"

    .line 35
    .line 36
    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception v1

    .line 41
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    :try_start_1
    iget-object v2, p0, LF4/b$a$a;->a:LF4/b$a;

    .line 45
    .line 46
    iget-object v3, v2, LF4/b$a;->e:LF4/b;

    .line 47
    .line 48
    iget-object v2, v2, LF4/b$a;->d:Ljava/io/File;

    .line 49
    .line 50
    invoke-static {v3, p1, v0, v2}, LF4/b;->c(LF4/b;LF4/g;LF4/f;Ljava/io/File;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, LF4/b$a$a;->a:LF4/b$a;

    .line 54
    .line 55
    iget-object p1, p1, LF4/b$a;->e:LF4/b;

    .line 56
    .line 57
    invoke-static {p1}, LF4/b;->b(LF4/b;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :catchall_1
    move-exception p1

    .line 62
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, LF4/b$a$a;->a:LF4/b$a;

    .line 66
    .line 67
    iget-object p1, p1, LF4/b$a;->e:LF4/b;

    .line 68
    .line 69
    invoke-static {p1, v1}, LF4/b;->d(LF4/b;Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    :goto_0
    return-void
.end method

.method public b(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LF4/b$a$a;->a:LF4/b$a;

    .line 2
    .line 3
    iget-object v0, v0, LF4/b$a;->e:LF4/b;

    .line 4
    .line 5
    invoke-static {v0, p1}, LF4/b;->d(LF4/b;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
