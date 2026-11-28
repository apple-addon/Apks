.class public Ls5/c;
.super Ljava/io/InputStream;
.source "SourceFile"


# instance fields
.field public final a:Ljava/io/InputStream;

.field public final b:Ls5/a;

.field public c:J

.field public d:J


# direct methods
.method public constructor <init>(Ljava/io/InputStream;Ls5/a;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls5/c;->a:Ljava/io/InputStream;

    .line 5
    .line 6
    iput-object p2, p0, Ls5/c;->b:Ls5/a;

    .line 7
    .line 8
    iput-wide p3, p0, Ls5/c;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ls5/c;->a:Ljava/io/InputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public read()I
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ls5/c;->a:Ljava/io/InputStream;

    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    move-result v0

    .line 2
    iget-wide v4, p0, Ls5/c;->c:J

    const-wide/16 v1, 0x0

    cmp-long v3, v4, v1

    if-gez v3, :cond_0

    .line 3
    iget-object v6, p0, Ls5/c;->b:Ls5/a;

    const-wide/16 v9, -0x1

    const/high16 v11, -0x40800000    # -1.0f

    const-wide/16 v7, -0x1

    invoke-interface/range {v6 .. v11}, Ls5/a;->a(JJF)V

    return v0

    :cond_0
    if-ltz v0, :cond_1

    .line 4
    iget-wide v1, p0, Ls5/c;->d:J

    const-wide/16 v6, 0x1

    add-long v2, v1, v6

    iput-wide v2, p0, Ls5/c;->d:J

    .line 5
    iget-object v1, p0, Ls5/c;->b:Ls5/a;

    long-to-float v6, v2

    const/high16 v7, 0x3f800000    # 1.0f

    mul-float v6, v6, v7

    long-to-float v7, v4

    div-float/2addr v6, v7

    invoke-interface/range {v1 .. v6}, Ls5/a;->a(JJF)V

    :cond_1
    return v0
.end method

.method public read([BII)I
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 6
    iget-object v0, p0, Ls5/c;->a:Ljava/io/InputStream;

    invoke-virtual {v0, p1, p2, p3}, Ljava/io/InputStream;->read([BII)I

    move-result p1

    .line 7
    iget-wide v3, p0, Ls5/c;->c:J

    const-wide/16 p2, 0x0

    cmp-long v0, v3, p2

    if-gez v0, :cond_0

    .line 8
    iget-object v5, p0, Ls5/c;->b:Ls5/a;

    const-wide/16 v8, -0x1

    const/high16 v10, -0x40800000    # -1.0f

    const-wide/16 v6, -0x1

    invoke-interface/range {v5 .. v10}, Ls5/a;->a(JJF)V

    return p1

    :cond_0
    if-ltz p1, :cond_1

    .line 9
    iget-wide p2, p0, Ls5/c;->d:J

    int-to-long v0, p1

    add-long v1, p2, v0

    iput-wide v1, p0, Ls5/c;->d:J

    .line 10
    iget-object v0, p0, Ls5/c;->b:Ls5/a;

    long-to-float p2, v1

    const/high16 p3, 0x3f800000    # 1.0f

    mul-float p2, p2, p3

    long-to-float p3, v3

    div-float v5, p2, p3

    invoke-interface/range {v0 .. v5}, Ls5/a;->a(JJF)V

    :cond_1
    return p1
.end method
