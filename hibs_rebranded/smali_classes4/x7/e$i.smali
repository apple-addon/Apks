.class public Lx7/e$i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:[Ljava/io/File;

.field public c:[Ljava/io/FileOutputStream;

.field public d:Z

.field public final synthetic e:Lx7/e;


# direct methods
.method public constructor <init>(Lx7/e;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx7/e$i;->e:Lx7/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lx7/e$i;->a:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {p1}, Lx7/e;->j(Lx7/e;)LD7/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 p2, 0x2

    .line 13
    invoke-virtual {p1, p2}, LD7/e;->m(I)[Ljava/io/File;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lx7/e$i;->b:[Ljava/io/File;

    .line 18
    .line 19
    new-array p1, p2, [Ljava/io/FileOutputStream;

    .line 20
    .line 21
    iput-object p1, p0, Lx7/e$i;->c:[Ljava/io/FileOutputStream;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/e$i;->c:[Ljava/io/FileOutputStream;

    .line 2
    .line 3
    invoke-static {v0}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lx7/e$i;->b:[Ljava/io/File;

    .line 7
    .line 8
    invoke-static {v0}, LD7/e;->q([Ljava/io/File;)V

    .line 9
    .line 10
    .line 11
    iget-boolean v0, p0, Lx7/e$i;->d:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lx7/e$i;->e:Lx7/e;

    .line 17
    .line 18
    invoke-static {v0}, Lx7/e;->l(Lx7/e;)I

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Lx7/e$i;->d:Z

    .line 23
    .line 24
    return-void
.end method

.method public b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lx7/e$i;->c:[Ljava/io/FileOutputStream;

    .line 2
    .line 3
    invoke-static {v0}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lx7/e$i;->d:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lx7/e$i;->e:Lx7/e;

    .line 12
    .line 13
    invoke-static {v0}, Lx7/e;->j(Lx7/e;)LD7/e;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lx7/e$i;->a:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v2, p0, Lx7/e$i;->b:[Ljava/io/File;

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, LD7/e;->b(Ljava/lang/String;[Ljava/io/File;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lx7/e$i;->e:Lx7/e;

    .line 25
    .line 26
    invoke-static {v0}, Lx7/e;->k(Lx7/e;)I

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    iput-boolean v0, p0, Lx7/e$i;->d:Z

    .line 31
    .line 32
    return-void
.end method

.method public c(I)Ljava/io/FileOutputStream;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx7/e$i;->c:[Ljava/io/FileOutputStream;

    .line 2
    .line 3
    aget-object v1, v0, p1

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    new-instance v1, Ljava/io/FileOutputStream;

    .line 8
    .line 9
    iget-object v2, p0, Lx7/e$i;->b:[Ljava/io/File;

    .line 10
    .line 11
    aget-object v2, v2, p1

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 14
    .line 15
    .line 16
    aput-object v1, v0, p1

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lx7/e$i;->c:[Ljava/io/FileOutputStream;

    .line 19
    .line 20
    aget-object p1, v0, p1

    .line 21
    .line 22
    return-object p1
.end method
