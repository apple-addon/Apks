.class public final Lv4/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/n;


# instance fields
.field public final a:LZ3/H;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LZ3/H;

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    const-string v2, "image/png"

    .line 8
    .line 9
    const v3, 0x8950

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v3, v1, v2}, LZ3/H;-><init>(IILjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lv4/a;->a:LZ3/H;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(LZ3/p;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lv4/a;->a:LZ3/H;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LZ3/H;->a(LZ3/p;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(LZ3/o;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lv4/a;->a:LZ3/H;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LZ3/H;->b(LZ3/o;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final c(LZ3/o;LZ3/E;)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lv4/a;->a:LZ3/H;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LZ3/H;->c(LZ3/o;LZ3/E;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method

.method public final seek(JJ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lv4/a;->a:LZ3/H;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LZ3/H;->seek(JJ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
