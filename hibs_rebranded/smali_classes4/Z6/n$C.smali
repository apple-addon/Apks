.class public LZ6/n$C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ6/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n;->p0(LZ6/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LZ6/d;

.field public final synthetic b:LZ6/n;


# direct methods
.method public constructor <init>(LZ6/n;LZ6/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ6/n$C;->b:LZ6/n;

    .line 2
    .line 3
    iput-object p2, p0, LZ6/n$C;->a:LZ6/d;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###getDeviceProtocol() \u83b7\u53d6\u8bbe\u5907\u534f\u8bae\u7248\u672c\u5931\u8d25:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "UsbHidDeviceManager"

    .line 19
    .line 20
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LZ6/n$C;->b:LZ6/n;

    .line 24
    .line 25
    const-string v1, "1.0"

    .line 26
    .line 27
    invoke-static {v0, v1}, LZ6/n;->s(LZ6/n;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, LZ6/n$C;->a:LZ6/d;

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-interface {v0, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public onSuccess([B)V
    .locals 5

    .line 1
    const-string v0, "1.0"

    .line 2
    .line 3
    new-instance v1, Ljava/lang/String;

    .line 4
    .line 5
    array-length v2, p1

    .line 6
    const/4 v3, 0x6

    .line 7
    invoke-static {p1, v3, v2}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-direct {v1, v2}, Ljava/lang/String;-><init>([B)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v3, "###getDeviceProtocol() \u83b7\u53d6\u8bbe\u5907\u534f\u8bae\u7248\u672c\u6210\u529f:"

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    const-string v3, "UsbHidDeviceManager"

    .line 32
    .line 33
    invoke-static {v3, v2}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    invoke-static {v1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;)Lcom/alibaba/fastjson/JSONObject;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const-string v2, "5"

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Lcom/alibaba/fastjson/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    iget-object v2, p0, LZ6/n$C;->b:LZ6/n;

    .line 51
    .line 52
    const/high16 v4, 0x40000000    # 2.0f

    .line 53
    .line 54
    cmpl-float v1, v1, v4

    .line 55
    .line 56
    if-ltz v1, :cond_0

    .line 57
    .line 58
    const-string v4, "2.0"

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :catch_0
    move-exception p1

    .line 62
    goto :goto_1

    .line 63
    :cond_0
    move-object v4, v0

    .line 64
    :goto_0
    invoke-static {v2, v4}, LZ6/n;->s(LZ6/n;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    if-ltz v1, :cond_1

    .line 68
    .line 69
    iget-object v1, p0, LZ6/n$C;->b:LZ6/n;

    .line 70
    .line 71
    const/4 v2, 0x1

    .line 72
    invoke-static {v1, v2}, LZ6/n;->q(LZ6/n;Z)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    .line 74
    .line 75
    :cond_1
    iget-object v0, p0, LZ6/n$C;->a:LZ6/d;

    .line 76
    .line 77
    if-eqz v0, :cond_2

    .line 78
    .line 79
    invoke-interface {v0, p1}, LZ6/d;->onSuccess([B)V

    .line 80
    .line 81
    .line 82
    :cond_2
    return-void

    .line 83
    :goto_1
    const-string v1, "parse device version json failed! fallback to V1"

    .line 84
    .line 85
    invoke-static {v3, v1, p1}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, LZ6/n$C;->b:LZ6/n;

    .line 89
    .line 90
    invoke-static {p1, v0}, LZ6/n;->s(LZ6/n;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, LZ6/n$C;->a:LZ6/d;

    .line 94
    .line 95
    if-eqz p1, :cond_3

    .line 96
    .line 97
    const-string v0, "parse device version json failed!"

    .line 98
    .line 99
    invoke-interface {p1, v0}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :cond_3
    return-void
.end method
