.class public LC7/c$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC7/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LC7/c;


# direct methods
.method public constructor <init>(LC7/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC7/c$b;->a:LC7/c;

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
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, LC7/c$b;->a:LC7/c;

    .line 2
    .line 3
    iget-object v0, v0, LC7/c;->f:Lr7/G;

    .line 4
    .line 5
    invoke-virtual {v0}, Lr7/G;->x()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LC7/c$b;->a:LC7/c;

    .line 12
    .line 13
    invoke-virtual {v0}, LC7/c;->getServer()Lr7/y;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, LC7/c$b$a;

    .line 18
    .line 19
    invoke-direct {v1, p0}, LC7/c$b$a;-><init>(LC7/c$b;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lr7/y;->h0(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, LC7/c$b;->a:LC7/c;

    .line 26
    .line 27
    iget-object v0, v0, LC7/c;->f:Lr7/G;

    .line 28
    .line 29
    invoke-virtual {v0}, Lr7/G;->x()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    return-void

    .line 36
    :catch_0
    move-exception v0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v0, p0, LC7/c$b;->a:LC7/c;

    .line 39
    .line 40
    iget v0, v0, LC7/c;->e:I

    .line 41
    .line 42
    const/16 v1, 0x1000

    .line 43
    .line 44
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const/high16 v1, 0x40000

    .line 49
    .line 50
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    invoke-static {v0}, Lr7/G;->y(I)Ljava/nio/ByteBuffer;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget-object v1, p0, LC7/c$b;->a:LC7/c;

    .line 59
    .line 60
    iget-object v1, v1, LC7/c;->b:Ljava/io/InputStream;

    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v1, v2}, Ljava/io/InputStream;->read([B)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    const/4 v2, -0x1

    .line 71
    if-ne v2, v1, :cond_1

    .line 72
    .line 73
    iget-object v0, p0, LC7/c$b;->a:LC7/c;

    .line 74
    .line 75
    const/4 v1, 0x0

    .line 76
    invoke-static {v0, v1}, LC7/c;->e(LC7/c;Ljava/lang/Exception;)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_1
    iget-object v2, p0, LC7/c$b;->a:LC7/c;

    .line 81
    .line 82
    mul-int/lit8 v3, v1, 0x2

    .line 83
    .line 84
    iput v3, v2, LC7/c;->e:I

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 87
    .line 88
    .line 89
    iget-object v1, p0, LC7/c$b;->a:LC7/c;

    .line 90
    .line 91
    iget-object v1, v1, LC7/c;->f:Lr7/G;

    .line 92
    .line 93
    invoke-virtual {v1, v0}, Lr7/G;->a(Ljava/nio/ByteBuffer;)Lr7/G;

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, LC7/c$b;->a:LC7/c;

    .line 97
    .line 98
    invoke-virtual {v0}, LC7/c;->getServer()Lr7/y;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    new-instance v1, LC7/c$b$b;

    .line 103
    .line 104
    invoke-direct {v1, p0}, LC7/c$b$b;-><init>(LC7/c$b;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v1}, Lr7/y;->h0(Ljava/lang/Runnable;)V

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, LC7/c$b;->a:LC7/c;

    .line 111
    .line 112
    iget-object v0, v0, LC7/c;->f:Lr7/G;

    .line 113
    .line 114
    invoke-virtual {v0}, Lr7/G;->P()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-nez v0, :cond_2

    .line 119
    .line 120
    iget-object v0, p0, LC7/c$b;->a:LC7/c;

    .line 121
    .line 122
    invoke-virtual {v0}, LC7/c;->isPaused()Z

    .line 123
    .line 124
    .line 125
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 126
    if-eqz v0, :cond_0

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :goto_0
    iget-object v1, p0, LC7/c$b;->a:LC7/c;

    .line 130
    .line 131
    invoke-static {v1, v0}, LC7/c;->e(LC7/c;Ljava/lang/Exception;)V

    .line 132
    .line 133
    .line 134
    :cond_2
    :goto_1
    return-void
.end method
