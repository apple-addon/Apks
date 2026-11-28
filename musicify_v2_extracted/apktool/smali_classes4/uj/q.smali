.class public final Luj/q;
.super Luj/g0;
.source "MusicApp"


# static fields
.field public static final synthetic d:I


# instance fields
.field public final b:Luj/g0;

.field public final c:Luj/g0;


# direct methods
.method public constructor <init>(Luj/g0;Luj/g0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Luj/g0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luj/q;->b:Luj/g0;

    .line 5
    .line 6
    iput-object p2, p0, Luj/q;->c:Luj/g0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    iget-object v0, p0, Luj/q;->b:Luj/g0;

    .line 2
    .line 3
    invoke-virtual {v0}, Luj/g0;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Luj/q;->c:Luj/g0;

    .line 10
    .line 11
    invoke-virtual {p0}, Luj/g0;->a()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 21
    return p0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-object v0, p0, Luj/q;->b:Luj/g0;

    .line 2
    .line 3
    invoke-virtual {v0}, Luj/g0;->b()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Luj/q;->c:Luj/g0;

    .line 10
    .line 11
    invoke-virtual {p0}, Luj/g0;->b()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 21
    return p0
.end method

.method public final c(LFi/g;)LFi/g;
    .locals 1

    .line 1
    const-string v0, "annotations"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Luj/q;->b:Luj/g0;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Luj/g0;->c(LFi/g;)LFi/g;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p0, p0, Luj/q;->c:Luj/g0;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Luj/g0;->c(LFi/g;)LFi/g;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final d(Luj/z;)Luj/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Luj/q;->b:Luj/g0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Luj/g0;->d(Luj/z;)Luj/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Luj/q;->c:Luj/g0;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Luj/g0;->d(Luj/z;)Luj/d0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    return-object v0
.end method

.method public final f(Luj/z;Luj/p0;)Luj/z;
    .locals 1

    .line 1
    const-string v0, "topLevelType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "position"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Luj/q;->b:Luj/g0;

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, Luj/g0;->f(Luj/z;Luj/p0;)Luj/z;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object p0, p0, Luj/q;->c:Luj/g0;

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2}, Luj/g0;->f(Luj/z;Luj/p0;)Luj/z;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
