.class public final La6/f$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements La6/a$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = La6/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:La6/b$c;


# direct methods
.method public constructor <init>(La6/b$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La6/f$b;->a:La6/b$c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 0

    .line 1
    iget-object p0, p0, La6/f$b;->a:La6/b$c;

    .line 2
    .line 3
    invoke-virtual {p0}, La6/b$c;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getData()Lwk/z;
    .locals 1

    .line 1
    iget-object p0, p0, La6/f$b;->a:La6/b$c;

    .line 2
    .line 3
    iget-boolean v0, p0, La6/b$c;->b:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, La6/b$c;->a:La6/b$b;

    .line 8
    .line 9
    iget-object p0, p0, La6/b$b;->c:Ljava/util/ArrayList;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lwk/z;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string v0, "snapshot is closed"

    .line 22
    .line 23
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0
.end method

.method public final getMetadata()Lwk/z;
    .locals 1

    .line 1
    iget-object p0, p0, La6/f$b;->a:La6/b$c;

    .line 2
    .line 3
    iget-boolean v0, p0, La6/b$c;->b:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, La6/b$c;->a:La6/b$b;

    .line 8
    .line 9
    iget-object p0, p0, La6/b$b;->c:Ljava/util/ArrayList;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lwk/z;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string v0, "snapshot is closed"

    .line 22
    .line 23
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0
.end method

.method public final r0()La6/f$a;
    .locals 1

    .line 1
    iget-object p0, p0, La6/f$b;->a:La6/b$c;

    .line 2
    .line 3
    iget-object v0, p0, La6/b$c;->c:La6/b;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    invoke-virtual {p0}, La6/b$c;->close()V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, La6/b$c;->a:La6/b$b;

    .line 10
    .line 11
    iget-object p0, p0, La6/b$b;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, La6/b;->b(Ljava/lang/String;)La6/b$a;

    .line 14
    .line 15
    .line 16
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    monitor-exit v0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    new-instance v0, La6/f$a;

    .line 21
    .line 22
    invoke-direct {v0, p0}, La6/f$a;-><init>(La6/b$a;)V

    .line 23
    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return-object p0

    .line 28
    :catchall_0
    move-exception p0

    .line 29
    monitor-exit v0

    .line 30
    throw p0
.end method
