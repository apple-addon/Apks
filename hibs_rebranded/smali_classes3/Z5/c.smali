.class public abstract LZ5/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lorg/reactivestreams/Subscriber;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lorg/reactivestreams/Subscriber<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final c:I = 0x190

.field public static final d:I = 0x193

.field public static final e:I = 0x194

.field public static final f:I = 0x198

.field public static final g:I = 0x1f4

.field public static final h:I = -0x3e7

.field public static final i:Ljava/lang/String; = "\u7f51\u7edc\u9519\u8bef"

.field public static final j:Ljava/lang/String; = "\u7f51\u7edc\u8fde\u63a5\u4e0d\u53ef\u7528\uff0c\u8bf7\u68c0\u67e5\u6216\u7a0d\u540e\u91cd\u8bd5"

.field public static final k:Ljava/lang/String; = "Ops\uff0c\u597d\u50cf\u51fa\u9519\u4e86~"

.field public static final l:Ljava/lang/String; = "\u7f51\u7edc\u8bf7\u6c42\u8d85\u65f6"

.field public static final m:Ljava/lang/String; = "\u670d\u52a1\u5668\u9519\u8bef"

.field public static final n:Ljava/lang/String; = "\u8bbf\u95ee\u7684\u5730\u5740\u4e0d\u5b58\u5728"

.field public static final o:Ljava/lang/String; = "\u670d\u52a1\u5668\u62d2\u7edd\u8bf7\u6c42"

.field public static final p:Ljava/lang/String; = "\u8bf7\u6c42\u53c2\u6570\u9519\u8bef"

.field public static final q:Ljava/lang/String; = "\u8bf7\u6c42\u7ed3\u679c\u4e3a\u7a7a"


# instance fields
.field public a:Lo7/c;

.field public b:Lorg/reactivestreams/Subscription;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, LZ5/c;->b:Lorg/reactivestreams/Subscription;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lorg/reactivestreams/Subscription;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public abstract b(Ljava/lang/String;I)V
.end method

.method public c()V
    .locals 1

    .line 1
    invoke-static {}, LX5/c;->g()LX5/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LX5/c;->f()Landroid/app/AlertDialog;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public abstract d(Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation
.end method

.method public final e(Ljava/lang/Throwable;)V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    move-object v1, p1

    .line 3
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    move-object v8, v1

    .line 14
    move-object v1, p1

    .line 15
    move-object p1, v8

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    instance-of p1, v1, LZ5/a;

    .line 18
    .line 19
    if-eqz p1, :cond_4

    .line 20
    .line 21
    check-cast v1, LZ5/a;

    .line 22
    .line 23
    invoke-virtual {v1}, LZ5/a;->b()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v1}, LZ5/a;->a()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    :cond_1
    sget-object p1, Ljava/util/Locale;->CHINA:Ljava/util/Locale;

    .line 40
    .line 41
    invoke-virtual {v1}, LZ5/a;->a()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    new-array v3, v0, [Ljava/lang/Object;

    .line 50
    .line 51
    const/4 v4, 0x0

    .line 52
    aput-object v1, v3, v4

    .line 53
    .line 54
    const-string v1, "\u51fa\u9519\u4e86\uff01\u9519\u8bef\u4ee3\u7801\uff1a%d"

    .line 55
    .line 56
    invoke-static {p1, v1, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    :cond_2
    if-eq v2, v0, :cond_3

    .line 61
    .line 62
    invoke-virtual {p0, p1, v2}, LZ5/c;->b(Ljava/lang/String;I)V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_1

    .line 66
    .line 67
    :cond_3
    const-string p1, "\u8bf7\u6c42\u7ed3\u679c\u4e3a\u7a7a"

    .line 68
    .line 69
    const/16 v0, -0x3e7

    .line 70
    .line 71
    invoke-virtual {p0, p1, v0}, LZ5/c;->b(Ljava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    goto/16 :goto_1

    .line 75
    .line 76
    :cond_4
    instance-of p1, v1, Lo7/c;

    .line 77
    .line 78
    const-string v0, "\u670d\u52a1\u5668\u9519\u8bef"

    .line 79
    .line 80
    const-string v2, "\u7f51\u7edc\u8bf7\u6c42\u8d85\u65f6"

    .line 81
    .line 82
    const/4 v3, -0x1

    .line 83
    const-string v4, "\u7f51\u7edc\u9519\u8bef"

    .line 84
    .line 85
    const/16 v5, 0x194

    .line 86
    .line 87
    if-eqz p1, :cond_a

    .line 88
    .line 89
    check-cast v1, Lo7/c;

    .line 90
    .line 91
    invoke-virtual {v1}, Lo7/c;->a()I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    const/16 v1, 0x193

    .line 96
    .line 97
    const/16 v6, 0x1f4

    .line 98
    .line 99
    const/16 v7, 0x190

    .line 100
    .line 101
    if-eq p1, v7, :cond_6

    .line 102
    .line 103
    const/16 v7, 0x198

    .line 104
    .line 105
    if-eq p1, v7, :cond_5

    .line 106
    .line 107
    if-eq p1, v6, :cond_9

    .line 108
    .line 109
    if-eq p1, v1, :cond_7

    .line 110
    .line 111
    if-eq p1, v5, :cond_8

    .line 112
    .line 113
    invoke-virtual {p0, v4, v3}, LZ5/c;->b(Ljava/lang/String;I)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_5
    invoke-virtual {p0, v2, v7}, LZ5/c;->b(Ljava/lang/String;I)V

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_6
    const-string p1, "\u8bf7\u6c42\u53c2\u6570\u9519\u8bef"

    .line 122
    .line 123
    invoke-virtual {p0, p1, v7}, LZ5/c;->b(Ljava/lang/String;I)V

    .line 124
    .line 125
    .line 126
    :cond_7
    const-string p1, "\u670d\u52a1\u5668\u62d2\u7edd\u8bf7\u6c42"

    .line 127
    .line 128
    invoke-virtual {p0, p1, v1}, LZ5/c;->b(Ljava/lang/String;I)V

    .line 129
    .line 130
    .line 131
    :cond_8
    const-string p1, "\u8bbf\u95ee\u7684\u5730\u5740\u4e0d\u5b58\u5728"

    .line 132
    .line 133
    invoke-virtual {p0, p1, v5}, LZ5/c;->b(Ljava/lang/String;I)V

    .line 134
    .line 135
    .line 136
    :cond_9
    invoke-virtual {p0, v0, v6}, LZ5/c;->b(Ljava/lang/String;I)V

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_a
    instance-of p1, v1, Ljava/net/SocketTimeoutException;

    .line 141
    .line 142
    if-eqz p1, :cond_b

    .line 143
    .line 144
    invoke-virtual {p0, v2, v3}, LZ5/c;->b(Ljava/lang/String;I)V

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_b
    instance-of p1, v1, Ljava/net/ConnectException;

    .line 149
    .line 150
    if-eqz p1, :cond_c

    .line 151
    .line 152
    const/4 p1, -0x2

    .line 153
    invoke-virtual {p0, v4, p1}, LZ5/c;->b(Ljava/lang/String;I)V

    .line 154
    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_c
    instance-of p1, v1, Ljava/net/UnknownHostException;

    .line 158
    .line 159
    if-eqz p1, :cond_d

    .line 160
    .line 161
    const-string p1, "\u7f51\u7edc\u8fde\u63a5\u4e0d\u53ef\u7528\uff0c\u8bf7\u68c0\u67e5\u6216\u7a0d\u540e\u91cd\u8bd5"

    .line 162
    .line 163
    invoke-virtual {p0, p1, v5}, LZ5/c;->b(Ljava/lang/String;I)V

    .line 164
    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_d
    instance-of p1, v1, Ljava/net/SocketException;

    .line 168
    .line 169
    if-eqz p1, :cond_e

    .line 170
    .line 171
    const/4 p1, -0x4

    .line 172
    invoke-virtual {p0, v0, p1}, LZ5/c;->b(Ljava/lang/String;I)V

    .line 173
    .line 174
    .line 175
    goto :goto_1

    .line 176
    :cond_e
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    if-eqz p1, :cond_f

    .line 181
    .line 182
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    const/4 v0, -0x5

    .line 187
    invoke-virtual {p0, p1, v0}, LZ5/c;->b(Ljava/lang/String;I)V

    .line 188
    .line 189
    .line 190
    :cond_f
    :goto_1
    return-void
.end method

.method public onComplete()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LZ5/c;->c()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ5/c;->e(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LZ5/c;->c()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LZ5/c;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/Subscription;)V
    .locals 2

    .line 1
    iput-object p1, p0, LZ5/c;->b:Lorg/reactivestreams/Subscription;

    .line 2
    .line 3
    const-wide v0, 0x7fffffffffffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/Subscription;->request(J)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
