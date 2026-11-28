.class public Lcom/auraudio/music/ui/fragment/N0$i$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/N0$i;->onScanState(Ljava/lang/String;IZZII)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:Z

.field public final synthetic d:Lcom/auraudio/music/ui/fragment/N0$i;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/N0$i;Ljava/lang/String;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->b:I

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->c:Z

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->U1(Lcom/auraudio/music/ui/fragment/N0;)LP6/A;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->U1(Lcom/auraudio/music/ui/fragment/N0;)LP6/A;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->A1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/widget/TextView;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->a:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 39
    .line 40
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 41
    .line 42
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->B1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/widget/TextView;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    new-instance v1, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v2, ""

    .line 52
    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget v2, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->b:I

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 69
    .line 70
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 71
    .line 72
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->C1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/widget/TextView;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 77
    .line 78
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 79
    .line 80
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/N0;->S1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/app/Activity;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    const v2, 0x7f1301b9

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->c:Z

    .line 99
    .line 100
    if-nez v0, :cond_3

    .line 101
    .line 102
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 103
    .line 104
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 105
    .line 106
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->E1(Lcom/auraudio/music/ui/fragment/N0;)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-nez v0, :cond_3

    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 113
    .line 114
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 115
    .line 116
    const/4 v1, 0x1

    .line 117
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/fragment/N0;->F1(Lcom/auraudio/music/ui/fragment/N0;Z)Z

    .line 118
    .line 119
    .line 120
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 121
    .line 122
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 123
    .line 124
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->G1(Lcom/auraudio/music/ui/fragment/N0;)Ljava/util/Timer;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    .line 129
    .line 130
    .line 131
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 132
    .line 133
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 134
    .line 135
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->S1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/app/Activity;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    if-nez v0, :cond_1

    .line 140
    .line 141
    return-void

    .line 142
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 143
    .line 144
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 145
    .line 146
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->U1(Lcom/auraudio/music/ui/fragment/N0;)LP6/A;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    if-eqz v0, :cond_2

    .line 151
    .line 152
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 153
    .line 154
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 155
    .line 156
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->U1(Lcom/auraudio/music/ui/fragment/N0;)LP6/A;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 161
    .line 162
    .line 163
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 164
    .line 165
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 166
    .line 167
    iget v1, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->b:I

    .line 168
    .line 169
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/fragment/N0;->m2(I)V

    .line 170
    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_3
    iget-boolean v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->c:Z

    .line 174
    .line 175
    if-nez v0, :cond_4

    .line 176
    .line 177
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 178
    .line 179
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 180
    .line 181
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->E1(Lcom/auraudio/music/ui/fragment/N0;)Z

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    if-eqz v0, :cond_4

    .line 186
    .line 187
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 188
    .line 189
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 190
    .line 191
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->G1(Lcom/auraudio/music/ui/fragment/N0;)Ljava/util/Timer;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    .line 196
    .line 197
    .line 198
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 199
    .line 200
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 201
    .line 202
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->U1(Lcom/auraudio/music/ui/fragment/N0;)LP6/A;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    if-eqz v0, :cond_5

    .line 207
    .line 208
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 209
    .line 210
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 211
    .line 212
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->U1(Lcom/auraudio/music/ui/fragment/N0;)LP6/A;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 217
    .line 218
    .line 219
    goto :goto_0

    .line 220
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 221
    .line 222
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 223
    .line 224
    new-instance v1, Lcom/auraudio/music/ui/fragment/N0$o;

    .line 225
    .line 226
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 227
    .line 228
    iget-object v2, v2, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 229
    .line 230
    invoke-direct {v1, v2}, Lcom/auraudio/music/ui/fragment/N0$o;-><init>(Lcom/auraudio/music/ui/fragment/N0;)V

    .line 231
    .line 232
    .line 233
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/fragment/N0;->M1(Lcom/auraudio/music/ui/fragment/N0;Ljava/util/TimerTask;)Ljava/util/TimerTask;

    .line 234
    .line 235
    .line 236
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 237
    .line 238
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 239
    .line 240
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->G1(Lcom/auraudio/music/ui/fragment/N0;)Ljava/util/Timer;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0$i$a;->d:Lcom/auraudio/music/ui/fragment/N0$i;

    .line 245
    .line 246
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 247
    .line 248
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/N0;->H1(Lcom/auraudio/music/ui/fragment/N0;)Ljava/util/TimerTask;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    const-wide/16 v2, 0x64

    .line 253
    .line 254
    invoke-virtual {v0, v1, v2, v3}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 255
    .line 256
    .line 257
    :cond_5
    :goto_0
    return-void
.end method
