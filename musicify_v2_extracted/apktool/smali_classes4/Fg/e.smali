.class public final LFg/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lsg/e;


# instance fields
.field public final a:LFg/d;


# direct methods
.method public constructor <init>(LFg/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LFg/e;->a:LFg/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Ljava/io/File;
    .locals 0

    .line 1
    iget-object p0, p0, LFg/e;->a:LFg/d;

    .line 2
    .line 3
    iget-object p0, p0, LFg/d;->e:Ljava/io/File;

    .line 4
    .line 5
    return-object p0
.end method

.method public final b()Lyg/F$a;
    .locals 0

    .line 1
    iget-object p0, p0, LFg/e;->a:LFg/d;

    .line 2
    .line 3
    iget-object p0, p0, LFg/d;->a:LFg/d$b;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LFg/d$b;->b:Lyg/c;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final c()Ljava/io/File;
    .locals 0

    .line 1
    iget-object p0, p0, LFg/e;->a:LFg/d;

    .line 2
    .line 3
    iget-object p0, p0, LFg/d;->a:LFg/d$b;

    .line 4
    .line 5
    iget-object p0, p0, LFg/d$b;->a:Ljava/io/File;

    .line 6
    .line 7
    return-object p0
.end method

.method public final d()Ljava/io/File;
    .locals 0

    .line 1
    iget-object p0, p0, LFg/e;->a:LFg/d;

    .line 2
    .line 3
    iget-object p0, p0, LFg/d;->b:Ljava/io/File;

    .line 4
    .line 5
    return-object p0
.end method

.method public final e()Ljava/io/File;
    .locals 0

    .line 1
    iget-object p0, p0, LFg/e;->a:LFg/d;

    .line 2
    .line 3
    iget-object p0, p0, LFg/d;->d:Ljava/io/File;

    .line 4
    .line 5
    return-object p0
.end method

.method public final f()Ljava/io/File;
    .locals 0

    .line 1
    iget-object p0, p0, LFg/e;->a:LFg/d;

    .line 2
    .line 3
    iget-object p0, p0, LFg/d;->f:Ljava/io/File;

    .line 4
    .line 5
    return-object p0
.end method

.method public final g()Ljava/io/File;
    .locals 0

    .line 1
    iget-object p0, p0, LFg/e;->a:LFg/d;

    .line 2
    .line 3
    iget-object p0, p0, LFg/d;->c:Ljava/io/File;

    .line 4
    .line 5
    return-object p0
.end method
