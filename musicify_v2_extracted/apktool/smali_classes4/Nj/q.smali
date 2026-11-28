.class public final LNj/q;
.super LNj/w0;
.source "MusicApp"

# interfaces
.implements LNj/p;


# instance fields
.field public final e:LNj/x0;


# direct methods
.method public constructor <init>(LNj/x0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LNj/w0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LNj/q;->e:LNj/x0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, LNj/w0;->h()LNj/x0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, LNj/x0;->U(Ljava/lang/Throwable;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final i()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final j(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LNj/w0;->h()LNj/x0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, LNj/q;->e:LNj/x0;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LNj/x0;->P(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method
