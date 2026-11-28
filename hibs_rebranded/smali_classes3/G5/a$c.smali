.class public LG5/a$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG5/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LG5/a;


# direct methods
.method public constructor <init>(LG5/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG5/a$c;->a:LG5/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 2

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_3

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_2

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq p1, v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x5

    .line 13
    if-eq p1, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, LG5/a$c;->a:LG5/a;

    .line 17
    .line 18
    invoke-static {p1}, LG5/a;->a(LG5/a;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_4

    .line 23
    .line 24
    iget-object p1, p0, LG5/a$c;->a:LG5/a;

    .line 25
    .line 26
    invoke-static {p1}, LG5/a;->j(LG5/a;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_4

    .line 31
    .line 32
    iget-object p1, p0, LG5/a$c;->a:LG5/a;

    .line 33
    .line 34
    invoke-static {p1}, LG5/a;->j(LG5/a;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {p1, v1}, LG5/a;->l(LG5/a;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object p1, p0, LG5/a$c;->a:LG5/a;

    .line 43
    .line 44
    invoke-static {p1}, LG5/a;->i(LG5/a;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    iget-object p1, p0, LG5/a$c;->a:LG5/a;

    .line 49
    .line 50
    invoke-static {p1}, LG5/a;->h(LG5/a;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    iget-object p1, p0, LG5/a$c;->a:LG5/a;

    .line 55
    .line 56
    invoke-static {p1}, LG5/a;->a(LG5/a;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_4

    .line 61
    .line 62
    iget-object p1, p0, LG5/a$c;->a:LG5/a;

    .line 63
    .line 64
    invoke-static {p1}, LG5/a;->b(LG5/a;)V

    .line 65
    .line 66
    .line 67
    :cond_4
    :goto_0
    return v0
.end method
