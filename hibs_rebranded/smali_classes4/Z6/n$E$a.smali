.class public LZ6/n$E$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n$E;->onSuccess()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ6/n$E;


# direct methods
.method public constructor <init>(LZ6/n$E;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n$E$a;->a:LZ6/n$E;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LZ6/n$E$a;->a:LZ6/n$E;

    .line 2
    .line 3
    iget-object v0, v0, LZ6/n$E;->c:LZ6/n;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v0, v1}, LZ6/n;->A(LZ6/n;Z)Z

    .line 7
    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v1, "###authorization() \u8bbe\u5907\u6388\u6743\u5931\u8d25:"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "UsbHidDeviceManager"

    .line 27
    .line 28
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LZ6/n$E$a;->a:LZ6/n$E;

    .line 32
    .line 33
    iget-object v0, v0, LZ6/n$E;->b:LZ6/d;

    .line 34
    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    invoke-interface {v0, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public onSuccess([B)V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###authorization() \u83b7\u53d6\u8bbe\u5907\u7b7e\u540d\u6210\u529f:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Lcom/hiby/music/sdk/util/ByteUtil;->bytes2HexStr([B)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "UsbHidDeviceManager"

    .line 23
    .line 24
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, LZ6/n$E$a;->a:LZ6/n$E;

    .line 28
    .line 29
    iget-object v0, v0, LZ6/n$E;->c:LZ6/n;

    .line 30
    .line 31
    const/4 v2, 0x6

    .line 32
    const/16 v3, 0x36

    .line 33
    .line 34
    invoke-static {p1, v2, v3}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-static {v0, v2}, LZ6/n;->y(LZ6/n;[B)[B

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, LZ6/n$E$a;->a:LZ6/n$E;

    .line 42
    .line 43
    iget-object v0, v0, LZ6/n$E;->c:LZ6/n;

    .line 44
    .line 45
    invoke-static {v0}, LZ6/n;->z(LZ6/n;)[B

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget-object v2, p0, LZ6/n$E$a;->a:LZ6/n$E;

    .line 50
    .line 51
    iget-object v2, v2, LZ6/n$E;->c:LZ6/n;

    .line 52
    .line 53
    invoke-static {v2}, LZ6/n;->x(LZ6/n;)[B

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    iget-object v3, p0, LZ6/n$E$a;->a:LZ6/n$E;

    .line 58
    .line 59
    iget-object v3, v3, LZ6/n$E;->a:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v3}, Lcom/hiby/music/sdk/util/ByteUtil;->hexStr2bytes(Ljava/lang/String;)[B

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-static {v0, v2, v3}, LZ6/b;->d([B[B[B)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_0

    .line 70
    .line 71
    const-string v0, "###authorization() \u9a8c\u8bc1\u7b7e\u540d\u6210\u529f"

    .line 72
    .line 73
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, LZ6/n$E$a;->a:LZ6/n$E;

    .line 77
    .line 78
    iget-object v0, v0, LZ6/n$E;->c:LZ6/n;

    .line 79
    .line 80
    const/4 v1, 0x1

    .line 81
    invoke-static {v0, v1}, LZ6/n;->A(LZ6/n;Z)Z

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, LZ6/n$E$a;->a:LZ6/n$E;

    .line 85
    .line 86
    iget-object v0, v0, LZ6/n$E;->b:LZ6/d;

    .line 87
    .line 88
    if-eqz v0, :cond_1

    .line 89
    .line 90
    invoke-interface {v0, p1}, LZ6/d;->onSuccess([B)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_0
    iget-object p1, p0, LZ6/n$E$a;->a:LZ6/n$E;

    .line 95
    .line 96
    iget-object p1, p1, LZ6/n$E;->c:LZ6/n;

    .line 97
    .line 98
    const/4 v0, 0x0

    .line 99
    invoke-static {p1, v0}, LZ6/n;->A(LZ6/n;Z)Z

    .line 100
    .line 101
    .line 102
    const-string p1, "###authorization() \u9a8c\u8bc1\u7b7e\u540d\u5931\u8d25"

    .line 103
    .line 104
    invoke-static {v1, p1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, LZ6/n$E$a;->a:LZ6/n$E;

    .line 108
    .line 109
    iget-object p1, p1, LZ6/n$E;->b:LZ6/d;

    .line 110
    .line 111
    if-eqz p1, :cond_1

    .line 112
    .line 113
    const-string v0, "ECC signature verification failed"

    .line 114
    .line 115
    invoke-interface {p1, v0}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :cond_1
    :goto_0
    return-void
.end method
