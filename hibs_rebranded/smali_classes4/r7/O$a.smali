.class public Lr7/O$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr7/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/O;


# direct methods
.method public constructor <init>(Lr7/O;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/O$a;->a:Lr7/O;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lr7/O$a;->a:Lr7/O;

    .line 2
    .line 3
    iget-object v1, v0, Lr7/O;->i:Ljava/nio/channels/FileChannel;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    new-instance v1, Ljava/io/FileInputStream;

    .line 8
    .line 9
    iget-object v2, p0, Lr7/O$a;->a:Lr7/O;

    .line 10
    .line 11
    iget-object v2, v2, Lr7/O;->e:Ljava/io/File;

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iput-object v1, v0, Lr7/O;->i:Ljava/nio/channels/FileChannel;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    iget-object v0, p0, Lr7/O$a;->a:Lr7/O;

    .line 26
    .line 27
    iget-object v0, v0, Lr7/O;->h:Lr7/G;

    .line 28
    .line 29
    invoke-virtual {v0}, Lr7/G;->x()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lr7/O$a;->a:Lr7/O;

    .line 36
    .line 37
    iget-object v1, v0, Lr7/O;->h:Lr7/G;

    .line 38
    .line 39
    invoke-static {v0, v1}, Lr7/b0;->a(Lr7/I;Lr7/G;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lr7/O$a;->a:Lr7/O;

    .line 43
    .line 44
    iget-object v0, v0, Lr7/O;->h:Lr7/G;

    .line 45
    .line 46
    invoke-virtual {v0}, Lr7/G;->x()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_1

    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    const/16 v0, 0x2000

    .line 54
    .line 55
    invoke-static {v0}, Lr7/G;->y(I)Ljava/nio/ByteBuffer;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v1, p0, Lr7/O$a;->a:Lr7/O;

    .line 60
    .line 61
    iget-object v1, v1, Lr7/O;->i:Ljava/nio/channels/FileChannel;

    .line 62
    .line 63
    invoke-virtual {v1, v0}, Ljava/nio/channels/FileChannel;->read(Ljava/nio/ByteBuffer;)I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    const/4 v2, -0x1

    .line 68
    if-ne v2, v1, :cond_2

    .line 69
    .line 70
    iget-object v0, p0, Lr7/O$a;->a:Lr7/O;

    .line 71
    .line 72
    const/4 v1, 0x0

    .line 73
    invoke-virtual {v0, v1}, Lr7/O;->N(Ljava/lang/Exception;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_2
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, Lr7/O$a;->a:Lr7/O;

    .line 81
    .line 82
    iget-object v1, v1, Lr7/O;->h:Lr7/G;

    .line 83
    .line 84
    invoke-virtual {v1, v0}, Lr7/G;->a(Ljava/nio/ByteBuffer;)Lr7/G;

    .line 85
    .line 86
    .line 87
    iget-object v0, p0, Lr7/O$a;->a:Lr7/O;

    .line 88
    .line 89
    iget-object v1, v0, Lr7/O;->h:Lr7/G;

    .line 90
    .line 91
    invoke-static {v0, v1}, Lr7/b0;->a(Lr7/I;Lr7/G;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lr7/O$a;->a:Lr7/O;

    .line 95
    .line 96
    iget-object v0, v0, Lr7/O;->h:Lr7/G;

    .line 97
    .line 98
    invoke-virtual {v0}, Lr7/G;->P()I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-nez v0, :cond_3

    .line 103
    .line 104
    iget-object v0, p0, Lr7/O$a;->a:Lr7/O;

    .line 105
    .line 106
    invoke-virtual {v0}, Lr7/O;->isPaused()Z

    .line 107
    .line 108
    .line 109
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 110
    if-eqz v0, :cond_1

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :goto_1
    iget-object v1, p0, Lr7/O$a;->a:Lr7/O;

    .line 114
    .line 115
    invoke-virtual {v1, v0}, Lr7/O;->N(Ljava/lang/Exception;)V

    .line 116
    .line 117
    .line 118
    :cond_3
    :goto_2
    return-void
.end method
