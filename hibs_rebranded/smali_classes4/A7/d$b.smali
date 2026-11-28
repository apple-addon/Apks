.class public LA7/d$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr7/T$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA7/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LA7/d;


# direct methods
.method public constructor <init>(LA7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/d$b;->a:LA7/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, LA7/d$b;->a:LA7/d;

    .line 2
    .line 3
    invoke-static {v0}, LA7/d;->O(LA7/d;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LA7/d$b;->a:LA7/d;

    .line 10
    .line 11
    invoke-static {v0, p1}, LA7/d;->P(LA7/d;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, LA7/d$b;->a:LA7/d;

    .line 15
    .line 16
    invoke-static {p1}, LA7/d;->O(LA7/d;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v0, "HTTP/"

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    iget-object p1, p0, LA7/d$b;->a:LA7/d;

    .line 29
    .line 30
    invoke-virtual {p1}, LA7/d;->X()V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, LA7/d$b;->a:LA7/d;

    .line 34
    .line 35
    iget-object p1, p1, LA7/d;->j:Lr7/A;

    .line 36
    .line 37
    new-instance v0, Ls7/d$a;

    .line 38
    .line 39
    invoke-direct {v0}, Ls7/d$a;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v0}, Lr7/I;->m(Ls7/d;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, LA7/d$b;->a:LA7/d;

    .line 46
    .line 47
    new-instance v0, Ljava/io/IOException;

    .line 48
    .line 49
    const-string v1, "data/header received was not not http"

    .line 50
    .line 51
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-static {p1, v0}, LA7/d;->Q(LA7/d;Ljava/lang/Exception;)V

    .line 55
    .line 56
    .line 57
    :cond_0
    return-void

    .line 58
    :cond_1
    const-string v0, "\r"

    .line 59
    .line 60
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_2

    .line 65
    .line 66
    iget-object v0, p0, LA7/d$b;->a:LA7/d;

    .line 67
    .line 68
    invoke-static {v0}, LA7/d;->R(LA7/d;)Lv7/B;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0, p1}, Lv7/B;->f(Ljava/lang/String;)Lv7/B;

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_2
    iget-object p1, p0, LA7/d$b;->a:LA7/d;

    .line 77
    .line 78
    iget-object v0, p1, LA7/d;->j:Lr7/A;

    .line 79
    .line 80
    sget-object v1, Lv7/I;->c:Lv7/I;

    .line 81
    .line 82
    invoke-static {p1}, LA7/d;->R(LA7/d;)Lv7/B;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    const/4 v2, 0x1

    .line 87
    invoke-static {v0, v1, p1, v2}, Lv7/E;->c(Lr7/I;Lv7/I;Lv7/B;Z)Lr7/I;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    iget-object v0, p0, LA7/d$b;->a:LA7/d;

    .line 92
    .line 93
    invoke-static {v0}, LA7/d;->R(LA7/d;)Lv7/B;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v0, v1}, LA7/d;->V(Lv7/B;)Lw7/a;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    iput-object v1, v0, LA7/d;->o:Lw7/a;

    .line 102
    .line 103
    iget-object v0, p0, LA7/d$b;->a:LA7/d;

    .line 104
    .line 105
    iget-object v1, v0, LA7/d;->o:Lw7/a;

    .line 106
    .line 107
    if-nez v1, :cond_3

    .line 108
    .line 109
    invoke-static {v0}, LA7/d;->S(LA7/d;)Ls7/a;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    iget-object v2, p0, LA7/d$b;->a:LA7/d;

    .line 114
    .line 115
    invoke-static {v2}, LA7/d;->R(LA7/d;)Lv7/B;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-static {p1, v1, v2}, Lv7/E;->b(Lr7/I;Ls7/a;Lv7/B;)Lw7/a;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    iput-object v1, v0, LA7/d;->o:Lw7/a;

    .line 124
    .line 125
    iget-object v0, p0, LA7/d$b;->a:LA7/d;

    .line 126
    .line 127
    iget-object v1, v0, LA7/d;->o:Lw7/a;

    .line 128
    .line 129
    if-nez v1, :cond_3

    .line 130
    .line 131
    invoke-static {v0}, LA7/d;->R(LA7/d;)Lv7/B;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-virtual {v0, v1}, LA7/d;->Y(Lv7/B;)Lw7/a;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    iput-object v1, v0, LA7/d;->o:Lw7/a;

    .line 140
    .line 141
    iget-object v0, p0, LA7/d$b;->a:LA7/d;

    .line 142
    .line 143
    iget-object v1, v0, LA7/d;->o:Lw7/a;

    .line 144
    .line 145
    if-nez v1, :cond_3

    .line 146
    .line 147
    new-instance v1, LA7/A;

    .line 148
    .line 149
    invoke-static {v0}, LA7/d;->R(LA7/d;)Lv7/B;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    const-string v3, "Content-Type"

    .line 154
    .line 155
    invoke-virtual {v2, v3}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-direct {v1, v2}, LA7/A;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    iput-object v1, v0, LA7/d;->o:Lw7/a;

    .line 163
    .line 164
    :cond_3
    iget-object v0, p0, LA7/d$b;->a:LA7/d;

    .line 165
    .line 166
    iget-object v1, v0, LA7/d;->o:Lw7/a;

    .line 167
    .line 168
    invoke-static {v0}, LA7/d;->S(LA7/d;)Ls7/a;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-interface {v1, p1, v0}, Lw7/a;->s(Lr7/I;Ls7/a;)V

    .line 173
    .line 174
    .line 175
    iget-object p1, p0, LA7/d$b;->a:LA7/d;

    .line 176
    .line 177
    invoke-virtual {p1}, LA7/d;->W()V

    .line 178
    .line 179
    .line 180
    return-void
.end method
