.class public Lv7/D$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr7/T$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/D;->e(Lv7/g$c;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public a:Lv7/B;

.field public b:Ljava/lang/String;

.field public final synthetic c:Lv7/g$c;

.field public final synthetic d:Lv7/D;


# direct methods
.method public constructor <init>(Lv7/D;Lv7/g$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/D$b;->d:Lv7/D;

    .line 2
    .line 3
    iput-object p2, p0, Lv7/D$b;->c:Lv7/g$c;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance p1, Lv7/B;

    .line 9
    .line 10
    invoke-direct {p1}, Lv7/B;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lv7/D$b;->a:Lv7/B;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 6

    .line 1
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lv7/D$b;->b:Ljava/lang/String;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lv7/D$b;->b:Ljava/lang/String;

    .line 10
    .line 11
    goto/16 :goto_3

    .line 12
    .line 13
    :catch_0
    move-exception p1

    .line 14
    goto/16 :goto_2

    .line 15
    .line 16
    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lv7/D$b;->a:Lv7/B;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Lv7/B;->f(Ljava/lang/String;)Lv7/B;

    .line 25
    .line 26
    .line 27
    goto/16 :goto_3

    .line 28
    .line 29
    :cond_1
    iget-object p1, p0, Lv7/D$b;->b:Ljava/lang/String;

    .line 30
    .line 31
    const-string v0, " "

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    array-length v0, p1

    .line 39
    const/4 v2, 0x2

    .line 40
    if-lt v0, v2, :cond_6

    .line 41
    .line 42
    iget-object v0, p0, Lv7/D$b;->c:Lv7/g$c;

    .line 43
    .line 44
    iget-object v0, v0, Lv7/g$c;->g:Lv7/g$i;

    .line 45
    .line 46
    iget-object v3, p0, Lv7/D$b;->a:Lv7/B;

    .line 47
    .line 48
    invoke-interface {v0, v3}, Lv7/g$i;->z(Lv7/B;)Lv7/g$i;

    .line 49
    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    aget-object v3, p1, v0

    .line 53
    .line 54
    iget-object v4, p0, Lv7/D$b;->c:Lv7/g$c;

    .line 55
    .line 56
    iget-object v4, v4, Lv7/g$c;->g:Lv7/g$i;

    .line 57
    .line 58
    invoke-interface {v4, v3}, Lv7/g$i;->e(Ljava/lang/String;)Lv7/g$i;

    .line 59
    .line 60
    .line 61
    iget-object v4, p0, Lv7/D$b;->c:Lv7/g$c;

    .line 62
    .line 63
    iget-object v4, v4, Lv7/g$c;->g:Lv7/g$i;

    .line 64
    .line 65
    const/4 v5, 0x1

    .line 66
    aget-object v5, p1, v5

    .line 67
    .line 68
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    invoke-interface {v4, v5}, Lv7/g$i;->code(I)Lv7/g$i;

    .line 73
    .line 74
    .line 75
    iget-object v4, p0, Lv7/D$b;->c:Lv7/g$c;

    .line 76
    .line 77
    iget-object v4, v4, Lv7/g$c;->g:Lv7/g$i;

    .line 78
    .line 79
    array-length v5, p1

    .line 80
    if-ne v5, v1, :cond_2

    .line 81
    .line 82
    aget-object p1, p1, v2

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    const-string p1, ""

    .line 86
    .line 87
    :goto_0
    invoke-interface {v4, p1}, Lv7/g$i;->t(Ljava/lang/String;)Lv7/g$i;

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, Lv7/D$b;->c:Lv7/g$c;

    .line 91
    .line 92
    iget-object p1, p1, Lv7/g$c;->i:Ls7/a;

    .line 93
    .line 94
    const/4 v1, 0x0

    .line 95
    invoke-interface {p1, v1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lv7/D$b;->c:Lv7/g$c;

    .line 99
    .line 100
    iget-object p1, p1, Lv7/g$c;->g:Lv7/g$i;

    .line 101
    .line 102
    invoke-interface {p1}, Lv7/g$i;->socket()Lr7/A;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    if-nez p1, :cond_3

    .line 107
    .line 108
    return-void

    .line 109
    :cond_3
    iget-object v2, p0, Lv7/D$b;->c:Lv7/g$c;

    .line 110
    .line 111
    iget-object v2, v2, Lv7/g$e;->b:Lv7/m;

    .line 112
    .line 113
    invoke-virtual {v2}, Lv7/m;->u()Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-nez v2, :cond_4

    .line 118
    .line 119
    invoke-interface {p1}, Lr7/A;->getServer()Lr7/y;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-static {p1, v1}, Lv7/E$a;->P(Lr7/y;Ljava/lang/Exception;)Lv7/E$a;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    goto :goto_1

    .line 128
    :cond_4
    iget-object v2, p0, Lv7/D$b;->c:Lv7/g$c;

    .line 129
    .line 130
    iget-object v2, v2, Lv7/g$c;->g:Lv7/g$i;

    .line 131
    .line 132
    invoke-interface {v2}, Lv7/g$i;->code()I

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    invoke-static {v2}, Lv7/D;->i(I)Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_5

    .line 141
    .line 142
    invoke-interface {p1}, Lr7/A;->getServer()Lr7/y;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-static {p1, v1}, Lv7/E$a;->P(Lr7/y;Ljava/lang/Exception;)Lv7/E$a;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    goto :goto_1

    .line 151
    :cond_5
    invoke-static {v3}, Lv7/I;->a(Ljava/lang/String;)Lv7/I;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    iget-object v2, p0, Lv7/D$b;->a:Lv7/B;

    .line 156
    .line 157
    invoke-static {p1, v1, v2, v0}, Lv7/E;->c(Lr7/I;Lv7/I;Lv7/B;Z)Lr7/I;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    :goto_1
    iget-object v0, p0, Lv7/D$b;->c:Lv7/g$c;

    .line 162
    .line 163
    iget-object v0, v0, Lv7/g$c;->g:Lv7/g$i;

    .line 164
    .line 165
    invoke-interface {v0, p1}, Lv7/g$i;->r(Lr7/I;)Lv7/g$i;

    .line 166
    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_6
    new-instance p1, Ljava/lang/Exception;

    .line 170
    .line 171
    new-instance v0, Ljava/io/IOException;

    .line 172
    .line 173
    const-string v1, "Not HTTP"

    .line 174
    .line 175
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 179
    .line 180
    .line 181
    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 182
    :goto_2
    iget-object v0, p0, Lv7/D$b;->c:Lv7/g$c;

    .line 183
    .line 184
    iget-object v0, v0, Lv7/g$c;->i:Ls7/a;

    .line 185
    .line 186
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 187
    .line 188
    .line 189
    :goto_3
    return-void
.end method
