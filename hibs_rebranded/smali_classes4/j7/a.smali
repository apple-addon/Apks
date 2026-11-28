.class public final Lj7/a;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lj7/a$a;
    }
.end annotation


# static fields
.field public static final d:Ljava/lang/String; = "a"


# instance fields
.field public final a:Lk7/k;

.field public final b:Lj7/d;

.field public c:Lj7/a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lk7/k;Ljava/util/Vector;Ljava/lang/String;Lcom/auraudio/xqrcode/view/ViewfinderView;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk7/k;",
            "Ljava/util/Vector<",
            "Lcom/google/zxing/BarcodeFormat;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/auraudio/xqrcode/view/ViewfinderView;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lj7/a;->a:Lk7/k;

    .line 5
    .line 6
    new-instance v0, Lj7/d;

    .line 7
    .line 8
    new-instance v1, Lm7/a;

    .line 9
    .line 10
    invoke-direct {v1, p4}, Lm7/a;-><init>(Lcom/auraudio/xqrcode/view/ViewfinderView;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, p1, p2, p3, v1}, Lj7/d;-><init>(Lk7/k;Ljava/util/Vector;Ljava/lang/String;Lcom/google/zxing/ResultPointCallback;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lj7/a;->b:Lj7/d;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 19
    .line 20
    .line 21
    sget-object p1, Lj7/a$a;->b:Lj7/a$a;

    .line 22
    .line 23
    iput-object p1, p0, Lj7/a;->c:Lj7/a$a;

    .line 24
    .line 25
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Li7/d;->r()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lj7/a;->b()V

    .line 33
    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    sget-object v0, Lj7/a$a;->c:Lj7/a$a;

    .line 2
    .line 3
    iput-object v0, p0, Lj7/a;->c:Lj7/a$a;

    .line 4
    .line 5
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Li7/d;->s()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lj7/a;->b:Lj7/d;

    .line 13
    .line 14
    invoke-virtual {v0}, Lj7/d;->b()Landroid/os/Handler;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget v1, Lcom/auraudio/xqrcode/R$id;->quit:I

    .line 19
    .line 20
    invoke-static {v0, v1}, Landroid/os/Message;->obtain(Landroid/os/Handler;I)Landroid/os/Message;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 25
    .line 26
    .line 27
    :try_start_0
    iget-object v0, p0, Lj7/a;->b:Lj7/d;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Thread;->join()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    :catch_0
    sget v0, Lcom/auraudio/xqrcode/R$id;->decode_succeeded:I

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 35
    .line 36
    .line 37
    sget v0, Lcom/auraudio/xqrcode/R$id;->decode_failed:I

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lj7/a;->c:Lj7/a$a;

    .line 2
    .line 3
    sget-object v1, Lj7/a$a;->b:Lj7/a$a;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lj7/a$a;->a:Lj7/a$a;

    .line 8
    .line 9
    iput-object v0, p0, Lj7/a;->c:Lj7/a$a;

    .line 10
    .line 11
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lj7/a;->b:Lj7/d;

    .line 16
    .line 17
    invoke-virtual {v1}, Lj7/d;->b()Landroid/os/Handler;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sget v2, Lcom/auraudio/xqrcode/R$id;->decode:I

    .line 22
    .line 23
    invoke-virtual {v0, v1, v2}, Li7/d;->p(Landroid/os/Handler;I)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget v1, Lcom/auraudio/xqrcode/R$id;->auto_focus:I

    .line 31
    .line 32
    invoke-virtual {v0, p0, v1}, Li7/d;->o(Landroid/os/Handler;I)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lj7/a;->a:Lk7/k;

    .line 36
    .line 37
    invoke-interface {v0}, Lk7/k;->V()V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    sget v1, Lcom/auraudio/xqrcode/R$id;->auto_focus:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lj7/a;->c:Lj7/a$a;

    .line 8
    .line 9
    sget-object v0, Lj7/a$a;->a:Lj7/a$a;

    .line 10
    .line 11
    if-ne p1, v0, :cond_6

    .line 12
    .line 13
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1, p0, v1}, Li7/d;->o(Landroid/os/Handler;I)V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_1

    .line 21
    .line 22
    :cond_0
    sget v1, Lcom/auraudio/xqrcode/R$id;->restart_preview:I

    .line 23
    .line 24
    if-ne v0, v1, :cond_1

    .line 25
    .line 26
    sget-object p1, Lj7/a;->d:Ljava/lang/String;

    .line 27
    .line 28
    const-string v0, "Got restart preview message"

    .line 29
    .line 30
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lj7/a;->b()V

    .line 34
    .line 35
    .line 36
    goto/16 :goto_1

    .line 37
    .line 38
    :cond_1
    sget v1, Lcom/auraudio/xqrcode/R$id;->decode_succeeded:I

    .line 39
    .line 40
    if-ne v0, v1, :cond_3

    .line 41
    .line 42
    sget-object v0, Lj7/a;->d:Ljava/lang/String;

    .line 43
    .line 44
    const-string v1, "Got decode succeeded message"

    .line 45
    .line 46
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    sget-object v0, Lj7/a$a;->b:Lj7/a$a;

    .line 50
    .line 51
    iput-object v0, p0, Lj7/a;->c:Lj7/a$a;

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-nez v0, :cond_2

    .line 58
    .line 59
    const/4 v0, 0x0

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    iget-object v0, p0, Lj7/a;->b:Lj7/d;

    .line 62
    .line 63
    invoke-virtual {v0}, Lj7/d;->a()Landroid/graphics/Bitmap;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    :goto_0
    iget-object v1, p0, Lj7/a;->a:Lk7/k;

    .line 68
    .line 69
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p1, Lcom/google/zxing/Result;

    .line 72
    .line 73
    invoke-interface {v1, p1, v0}, Lk7/k;->L0(Lcom/google/zxing/Result;Landroid/graphics/Bitmap;)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    sget v1, Lcom/auraudio/xqrcode/R$id;->decode_failed:I

    .line 78
    .line 79
    if-ne v0, v1, :cond_4

    .line 80
    .line 81
    sget-object p1, Lj7/a$a;->a:Lj7/a$a;

    .line 82
    .line 83
    iput-object p1, p0, Lj7/a;->c:Lj7/a$a;

    .line 84
    .line 85
    invoke-static {}, Li7/d;->c()Li7/d;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iget-object v0, p0, Lj7/a;->b:Lj7/d;

    .line 90
    .line 91
    invoke-virtual {v0}, Lj7/d;->b()Landroid/os/Handler;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    sget v1, Lcom/auraudio/xqrcode/R$id;->decode:I

    .line 96
    .line 97
    invoke-virtual {p1, v0, v1}, Li7/d;->p(Landroid/os/Handler;I)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_4
    sget v1, Lcom/auraudio/xqrcode/R$id;->return_scan_result:I

    .line 102
    .line 103
    if-ne v0, v1, :cond_5

    .line 104
    .line 105
    sget-object v0, Lj7/a;->d:Ljava/lang/String;

    .line 106
    .line 107
    const-string v1, "Got return scan result message"

    .line 108
    .line 109
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 110
    .line 111
    .line 112
    iget-object v0, p0, Lj7/a;->a:Lk7/k;

    .line 113
    .line 114
    invoke-interface {v0}, Lk7/k;->t()Landroid/app/Activity;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast p1, Landroid/content/Intent;

    .line 121
    .line 122
    const/4 v1, -0x1

    .line 123
    invoke-virtual {v0, v1, p1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, Lj7/a;->a:Lk7/k;

    .line 127
    .line 128
    invoke-interface {p1}, Lk7/k;->t()Landroid/app/Activity;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_5
    sget v1, Lcom/auraudio/xqrcode/R$id;->launch_product_query:I

    .line 137
    .line 138
    if-ne v0, v1, :cond_6

    .line 139
    .line 140
    sget-object v0, Lj7/a;->d:Ljava/lang/String;

    .line 141
    .line 142
    const-string v1, "Got product query message"

    .line 143
    .line 144
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 145
    .line 146
    .line 147
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast p1, Ljava/lang/String;

    .line 150
    .line 151
    new-instance v0, Landroid/content/Intent;

    .line 152
    .line 153
    const-string v1, "android.intent.action.VIEW"

    .line 154
    .line 155
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 160
    .line 161
    .line 162
    const/high16 p1, 0x80000

    .line 163
    .line 164
    invoke-virtual {v0, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 165
    .line 166
    .line 167
    iget-object p1, p0, Lj7/a;->a:Lk7/k;

    .line 168
    .line 169
    invoke-interface {p1}, Lk7/k;->t()Landroid/app/Activity;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 174
    .line 175
    .line 176
    :cond_6
    :goto_1
    return-void
.end method
