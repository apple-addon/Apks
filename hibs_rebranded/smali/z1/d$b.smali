.class public final Lz1/d$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz1/d;-><init>(Ly1/n;Ly1/u;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAliyunpanQRCodeAuthTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AliyunpanQRCodeAuthTask.kt\ncom/alicloud/databox/opensdk/auth/AliyunpanQRCodeAuthTask$loopFetchAuth$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n1#2:87\n*E\n"
.end annotation


# instance fields
.field public final synthetic a:Lz1/d;


# direct methods
.method public constructor <init>(Lz1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz1/d$b;->a:Lz1/d;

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
    .locals 8

    .line 1
    const-wide/16 v0, 0x5dc

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lokhttp3/Request$Builder;

    .line 7
    .line 8
    invoke-direct {v0}, Lokhttp3/Request$Builder;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lz1/d$b;->a:Lz1/d;

    .line 12
    .line 13
    invoke-static {v1}, Lz1/d;->e(Lz1/d;)Ly1/u;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v3, "oauth/qrcode/"

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget-object v3, p0, Lz1/d$b;->a:Lz1/d;

    .line 28
    .line 29
    invoke-static {v3}, Lz1/d;->d(Lz1/d;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v3, "/status"

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-interface {v1, v2}, Ly1/u;->a(Ljava/lang/String;)Lokhttp3/HttpUrl;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Lokhttp3/Request$Builder;->url(Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v1, p0, Lz1/d$b;->a:Lz1/d;

    .line 58
    .line 59
    invoke-static {v1}, Lz1/d;->b(Lz1/d;)Ly1/n;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v1, v0}, Ly1/n;->O(Lokhttp3/Request;)Ly1/z;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Ly1/z;->b()Ly1/z$a;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Ly1/z$a;->a()Lorg/json/JSONObject;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-string v1, "status"

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const-string v2, "authCode"

    .line 82
    .line 83
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-static {}, Lz1/a;->values()[Lz1/a;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    array-length v3, v2

    .line 92
    const/4 v4, 0x0

    .line 93
    :goto_0
    const/4 v5, 0x0

    .line 94
    if-ge v4, v3, :cond_1

    .line 95
    .line 96
    aget-object v6, v2, v4

    .line 97
    .line 98
    invoke-virtual {v6}, Lz1/a;->b()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    invoke-static {v7, v1}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    if-eqz v7, :cond_0

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_1
    move-object v6, v5

    .line 113
    :goto_1
    if-nez v6, :cond_2

    .line 114
    .line 115
    sget-object v6, Lz1/a;->b:Lz1/a;

    .line 116
    .line 117
    :cond_2
    iget-object v1, p0, Lz1/d$b;->a:Lz1/d;

    .line 118
    .line 119
    invoke-static {v1, v6}, Lz1/d;->f(Lz1/d;Lz1/a;)V

    .line 120
    .line 121
    .line 122
    sget-object v1, Lz1/a;->d:Lz1/a;

    .line 123
    .line 124
    if-ne v1, v6, :cond_3

    .line 125
    .line 126
    iget-object v1, p0, Lz1/d$b;->a:Lz1/d;

    .line 127
    .line 128
    invoke-static {v1}, Lz1/d;->b(Lz1/d;)Ly1/n;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {v1, v0, v5}, Ly1/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    iget-object v0, p0, Lz1/d$b;->a:Lz1/d;

    .line 136
    .line 137
    invoke-static {v0}, Lz1/d;->c(Lz1/d;)Ljava/util/concurrent/ExecutorService;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :cond_3
    sget-object v0, Lz1/a;->e:Lz1/a;

    .line 146
    .line 147
    if-ne v0, v6, :cond_4

    .line 148
    .line 149
    iget-object v0, p0, Lz1/d$b;->a:Lz1/d;

    .line 150
    .line 151
    invoke-static {v0}, Lz1/d;->c(Lz1/d;)Ljava/util/concurrent/ExecutorService;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :cond_4
    iget-object v0, p0, Lz1/d$b;->a:Lz1/d;

    .line 160
    .line 161
    invoke-static {v0}, Lz1/d;->c(Lz1/d;)Ljava/util/concurrent/ExecutorService;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-interface {v0, p0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 166
    .line 167
    .line 168
    return-void
.end method
