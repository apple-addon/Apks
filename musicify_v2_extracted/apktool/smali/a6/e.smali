.class public final La6/e;
.super Lwk/m;
.source "MusicApp"


# instance fields
.field public final b:La6/d;

.field public c:Z


# direct methods
.method public constructor <init>(Lwk/G;La6/d;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lwk/m;-><init>(Lwk/G;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, La6/e;->b:La6/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a0(Lwk/f;J)V
    .locals 1

    .line 1
    iget-boolean v0, p0, La6/e;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, p2, p3}, Lwk/f;->C(J)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    :try_start_0
    invoke-super {p0, p1, p2, p3}, Lwk/m;->a0(Lwk/f;J)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catch_0
    move-exception p1

    .line 14
    const/4 p2, 0x1

    .line 15
    iput-boolean p2, p0, La6/e;->c:Z

    .line 16
    .line 17
    iget-object p0, p0, La6/e;->b:La6/d;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, La6/d;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final close()V
    .locals 2

    .line 1
    :try_start_0
    invoke-super {p0}, Lwk/m;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    move-exception v0

    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, p0, La6/e;->c:Z

    .line 8
    .line 9
    iget-object p0, p0, La6/e;->b:La6/d;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, La6/d;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final flush()V
    .locals 2

    .line 1
    :try_start_0
    invoke-super {p0}, Lwk/m;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    move-exception v0

    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, p0, La6/e;->c:Z

    .line 8
    .line 9
    iget-object p0, p0, La6/e;->b:La6/d;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, La6/d;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method
