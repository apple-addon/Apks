.class public Lw7/f;
.super Lw7/l;
.source "SourceFile"


# instance fields
.field public e:Ljava/io/File;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/io/File;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Ljava/io/File;->length()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    long-to-int v1, v0

    .line 6
    int-to-long v0, v1

    .line 7
    new-instance v2, Lw7/f$a;

    .line 8
    .line 9
    invoke-direct {v2, p2}, Lw7/f$a;-><init>(Ljava/io/File;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0, p1, v0, v1, v2}, Lw7/l;-><init>(Ljava/lang/String;JLjava/util/List;)V

    .line 13
    .line 14
    .line 15
    iput-object p2, p0, Lw7/f;->e:Ljava/io/File;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public i()Ljava/io/InputStream;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/FileInputStream;

    .line 2
    .line 3
    iget-object v1, p0, Lw7/f;->e:Ljava/io/File;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw7/j;->c()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
