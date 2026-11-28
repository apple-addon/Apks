.class public Lx7/e$b;
.super Lr7/P;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public h:Lx7/e$i;

.field public i:Lr7/G;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lr7/P;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lx7/e$a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lx7/e$b;-><init>()V

    return-void
.end method


# virtual methods
.method public N(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lr7/J;->N(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lx7/e$b;->O()V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public O()V
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/e$b;->h:Lx7/e$i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lx7/e$i;->a()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lx7/e$b;->h:Lx7/e$i;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public P()V
    .locals 1

    .line 1
    iget-object v0, p0, Lx7/e$b;->h:Lx7/e$i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lx7/e$i;->b()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lx7/e$b;->h:Lx7/e$i;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public close()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lx7/e$b;->O()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lr7/P;->close()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public w(Lr7/I;Lr7/G;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lx7/e$b;->i:Lr7/G;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-super {p0, p1, v0}, Lr7/P;->w(Lr7/I;Lr7/G;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lx7/e$b;->i:Lr7/G;

    .line 9
    .line 10
    invoke-virtual {v0}, Lr7/G;->P()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-lez v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lx7/e$b;->i:Lr7/G;

    .line 19
    .line 20
    :cond_1
    new-instance v0, Lr7/G;

    .line 21
    .line 22
    invoke-direct {v0}, Lr7/G;-><init>()V

    .line 23
    .line 24
    .line 25
    :try_start_0
    iget-object v1, p0, Lx7/e$b;->h:Lx7/e$i;

    .line 26
    .line 27
    if-eqz v1, :cond_3

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    invoke-virtual {v1, v2}, Lx7/e$i;->c(I)Ljava/io/FileOutputStream;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    :goto_0
    invoke-virtual {p2}, Lr7/G;->x()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_3

    .line 41
    .line 42
    invoke-virtual {p2}, Lr7/G;->Q()Ljava/nio/ByteBuffer;

    .line 43
    .line 44
    .line 45
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    :try_start_1
    invoke-static {v1, v2}, Lr7/G;->X(Ljava/io/OutputStream;Ljava/nio/ByteBuffer;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 47
    .line 48
    .line 49
    :try_start_2
    invoke-virtual {v0, v2}, Lr7/G;->a(Ljava/nio/ByteBuffer;)Lr7/G;

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto :goto_3

    .line 55
    :catchall_1
    move-exception v1

    .line 56
    invoke-virtual {v0, v2}, Lr7/G;->a(Ljava/nio/ByteBuffer;)Lr7/G;

    .line 57
    .line 58
    .line 59
    throw v1

    .line 60
    :cond_2
    invoke-virtual {p0}, Lx7/e$b;->O()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 61
    .line 62
    .line 63
    :cond_3
    :goto_1
    invoke-virtual {p2, v0}, Lr7/G;->j(Lr7/G;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, p2}, Lr7/G;->j(Lr7/G;)V

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :catch_0
    :try_start_3
    invoke-virtual {p0}, Lx7/e$b;->O()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :goto_2
    invoke-super {p0, p1, p2}, Lr7/P;->w(Lr7/I;Lr7/G;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lx7/e$b;->h:Lx7/e$i;

    .line 78
    .line 79
    if-eqz p1, :cond_4

    .line 80
    .line 81
    invoke-virtual {p2}, Lr7/G;->P()I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-lez p1, :cond_4

    .line 86
    .line 87
    new-instance p1, Lr7/G;

    .line 88
    .line 89
    invoke-direct {p1}, Lr7/G;-><init>()V

    .line 90
    .line 91
    .line 92
    iput-object p1, p0, Lx7/e$b;->i:Lr7/G;

    .line 93
    .line 94
    invoke-virtual {p2, p1}, Lr7/G;->j(Lr7/G;)V

    .line 95
    .line 96
    .line 97
    :cond_4
    return-void

    .line 98
    :goto_3
    invoke-virtual {p2, v0}, Lr7/G;->j(Lr7/G;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, p2}, Lr7/G;->j(Lr7/G;)V

    .line 102
    .line 103
    .line 104
    throw p1
.end method
