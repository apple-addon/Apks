.class public LZ6/n$y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n;->d1([BIILZ6/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:[B

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:LZ6/d;

.field public final synthetic e:LZ6/n;


# direct methods
.method public constructor <init>(LZ6/n;[BIILZ6/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ6/n$y;->e:LZ6/n;

    .line 2
    .line 3
    iput-object p2, p0, LZ6/n$y;->a:[B

    .line 4
    .line 5
    iput p3, p0, LZ6/n$y;->b:I

    .line 6
    .line 7
    iput p4, p0, LZ6/n$y;->c:I

    .line 8
    .line 9
    iput-object p5, p0, LZ6/n$y;->d:LZ6/d;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget v0, p0, LZ6/n$y;->b:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    const-string p1, "UsbHidDeviceManager"

    .line 7
    .line 8
    const-string v0, "readWithRetry read failed, retrying..."

    .line 9
    .line 10
    invoke-static {p1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, LZ6/n$y;->e:LZ6/n;

    .line 14
    .line 15
    iget-object v0, p0, LZ6/n$y;->a:[B

    .line 16
    .line 17
    iget v1, p0, LZ6/n$y;->c:I

    .line 18
    .line 19
    iget v2, p0, LZ6/n$y;->b:I

    .line 20
    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    iget-object v3, p0, LZ6/n$y;->d:LZ6/d;

    .line 24
    .line 25
    invoke-static {p1, v0, v1, v2, v3}, LZ6/n;->u(LZ6/n;[BIILZ6/d;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, LZ6/n$y;->d:LZ6/d;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v2, "Read failed after 3 retries: "

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-interface {v0, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    :goto_0
    return-void
.end method

.method public onSuccess([B)V
    .locals 4

    .line 1
    iget-object v0, p0, LZ6/n$y;->e:LZ6/n;

    .line 2
    .line 3
    invoke-virtual {v0}, LZ6/n;->P0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    iget-object v0, p0, LZ6/n$y;->e:LZ6/n;

    .line 10
    .line 11
    iget-object v1, p0, LZ6/n$y;->a:[B

    .line 12
    .line 13
    invoke-static {v0, p1, v1}, LZ6/n;->l(LZ6/n;[B[B)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    const-string p1, "Checksum"

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    const-string p1, "length"

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    const-string p1, "reportId"

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_0

    .line 42
    .line 43
    const-string p1, "CMD mismatch"

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    :cond_0
    iget p1, p0, LZ6/n$y;->b:I

    .line 52
    .line 53
    const/4 v1, 0x3

    .line 54
    if-ge p1, v1, :cond_1

    .line 55
    .line 56
    new-instance p1, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    const-string v1, "readWithRetry retrying after validation error... "

    .line 62
    .line 63
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const-string v0, "UsbHidDeviceManager"

    .line 74
    .line 75
    invoke-static {v0, p1}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iget-object p1, p0, LZ6/n$y;->e:LZ6/n;

    .line 79
    .line 80
    iget-object v0, p0, LZ6/n$y;->a:[B

    .line 81
    .line 82
    iget v1, p0, LZ6/n$y;->c:I

    .line 83
    .line 84
    iget v2, p0, LZ6/n$y;->b:I

    .line 85
    .line 86
    add-int/lit8 v2, v2, 0x1

    .line 87
    .line 88
    iget-object v3, p0, LZ6/n$y;->d:LZ6/d;

    .line 89
    .line 90
    invoke-static {p1, v0, v1, v2, v3}, LZ6/n;->u(LZ6/n;[BIILZ6/d;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    iget-object p1, p0, LZ6/n$y;->d:LZ6/d;

    .line 95
    .line 96
    if-eqz p1, :cond_2

    .line 97
    .line 98
    new-instance v1, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 101
    .line 102
    .line 103
    const-string v2, "Response validation failed: "

    .line 104
    .line 105
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-interface {p1, v0}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :cond_2
    :goto_0
    return-void

    .line 119
    :cond_3
    iget-object v0, p0, LZ6/n$y;->d:LZ6/d;

    .line 120
    .line 121
    if-eqz v0, :cond_4

    .line 122
    .line 123
    invoke-static {p1}, LZ6/n;->m([B)[B

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-interface {v0, p1}, LZ6/d;->onSuccess([B)V

    .line 128
    .line 129
    .line 130
    :cond_4
    return-void
.end method
