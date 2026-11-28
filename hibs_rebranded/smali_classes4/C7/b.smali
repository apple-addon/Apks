.class public LC7/b;
.super LC7/e;
.source "SourceFile"


# instance fields
.field public h:Ljava/io/File;


# direct methods
.method public constructor <init>(Lr7/y;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LC7/e;-><init>(Lr7/y;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LC7/b;->h:Ljava/io/File;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public d()Ljava/io/OutputStream;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, LC7/e;->d()Ljava/io/OutputStream;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LC7/b;->h:Ljava/io/File;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 14
    .line 15
    .line 16
    new-instance v0, Ljava/io/FileOutputStream;

    .line 17
    .line 18
    iget-object v1, p0, LC7/b;->h:Ljava/io/File;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, LC7/e;->f(Ljava/io/OutputStream;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-object v0
.end method
