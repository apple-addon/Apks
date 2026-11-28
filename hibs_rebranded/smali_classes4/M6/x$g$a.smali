.class public LM6/x$g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/x$g;->updataCurrentPlayingMusicMessage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I

.field public final synthetic e:LM6/x$g;


# direct methods
.method public constructor <init>(LM6/x$g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM6/x$g$a;->e:LM6/x$g;

    .line 2
    .line 3
    iput-object p2, p0, LM6/x$g$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LM6/x$g$a;->b:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LM6/x$g$a;->c:Ljava/lang/String;

    .line 8
    .line 9
    iput p5, p0, LM6/x$g$a;->d:I

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Integer;)V
    .locals 1

    .line 1
    iget-object p1, p0, LM6/x$g$a;->e:LM6/x$g;

    .line 2
    .line 3
    invoke-static {p1}, LM6/x$g;->a(LM6/x$g;)Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_4

    .line 8
    .line 9
    iget-object p1, p0, LM6/x$g$a;->e:LM6/x$g;

    .line 10
    .line 11
    invoke-static {p1}, LM6/x$g;->a(LM6/x$g;)Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto/16 :goto_0

    .line 22
    .line 23
    :cond_0
    iget-object p1, p0, LM6/x$g$a;->e:LM6/x$g;

    .line 24
    .line 25
    invoke-static {p1}, LM6/x$g;->a(LM6/x$g;)Ljava/lang/ref/WeakReference;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, LM6/x;

    .line 34
    .line 35
    invoke-static {p1}, LM6/x;->E1(LM6/x;)Landroid/widget/TextView;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    iget-object p1, p0, LM6/x$g$a;->e:LM6/x$g;

    .line 42
    .line 43
    invoke-static {p1}, LM6/x$g;->a(LM6/x$g;)Ljava/lang/ref/WeakReference;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, LM6/x;

    .line 52
    .line 53
    invoke-static {p1}, LM6/x;->E1(LM6/x;)Landroid/widget/TextView;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget-object v0, p0, LM6/x$g$a;->a:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    iget-object p1, p0, LM6/x$g$a;->e:LM6/x$g;

    .line 63
    .line 64
    invoke-static {p1}, LM6/x$g;->a(LM6/x$g;)Ljava/lang/ref/WeakReference;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, LM6/x;

    .line 73
    .line 74
    invoke-static {p1}, LM6/x;->F1(LM6/x;)Landroid/widget/TextView;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-eqz p1, :cond_2

    .line 79
    .line 80
    iget-object p1, p0, LM6/x$g$a;->e:LM6/x$g;

    .line 81
    .line 82
    invoke-static {p1}, LM6/x$g;->a(LM6/x$g;)Ljava/lang/ref/WeakReference;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, LM6/x;

    .line 91
    .line 92
    invoke-static {p1}, LM6/x;->F1(LM6/x;)Landroid/widget/TextView;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    iget-object v0, p0, LM6/x$g$a;->b:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 99
    .line 100
    .line 101
    :cond_2
    iget-object p1, p0, LM6/x$g$a;->e:LM6/x$g;

    .line 102
    .line 103
    invoke-static {p1}, LM6/x$g;->a(LM6/x$g;)Ljava/lang/ref/WeakReference;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p1, LM6/x;

    .line 112
    .line 113
    invoke-static {p1}, LM6/x;->H1(LM6/x;)Landroid/widget/TextView;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    if-eqz p1, :cond_3

    .line 118
    .line 119
    iget-object p1, p0, LM6/x$g$a;->e:LM6/x$g;

    .line 120
    .line 121
    invoke-static {p1}, LM6/x$g;->a(LM6/x$g;)Ljava/lang/ref/WeakReference;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    check-cast p1, LM6/x;

    .line 130
    .line 131
    invoke-static {p1}, LM6/x;->H1(LM6/x;)Landroid/widget/TextView;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    iget-object v0, p0, LM6/x$g$a;->c:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 138
    .line 139
    .line 140
    :cond_3
    iget-object p1, p0, LM6/x$g$a;->e:LM6/x$g;

    .line 141
    .line 142
    invoke-static {p1}, LM6/x$g;->a(LM6/x$g;)Ljava/lang/ref/WeakReference;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    check-cast p1, LM6/x;

    .line 151
    .line 152
    invoke-static {p1}, LM6/x;->M1(LM6/x;)Landroid/widget/TextView;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    if-eqz p1, :cond_4

    .line 157
    .line 158
    iget-object p1, p0, LM6/x$g$a;->e:LM6/x$g;

    .line 159
    .line 160
    invoke-static {p1}, LM6/x$g;->a(LM6/x$g;)Ljava/lang/ref/WeakReference;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    check-cast p1, LM6/x;

    .line 169
    .line 170
    invoke-static {p1}, LM6/x;->M1(LM6/x;)Landroid/widget/TextView;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    iget v0, p0, LM6/x$g$a;->d:I

    .line 175
    .line 176
    invoke-static {v0}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeRoonTime(I)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 181
    .line 182
    .line 183
    :cond_4
    :goto_0
    return-void
.end method

.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/x$g$a;->e:LM6/x$g;

    .line 2
    .line 3
    invoke-static {v0}, LM6/x$g;->b(LM6/x$g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/x$g$a;->e:LM6/x$g;

    .line 2
    .line 3
    invoke-static {p1}, LM6/x$g;->b(LM6/x$g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LM6/x$g$a;->a(Ljava/lang/Integer;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0

    .line 1
    return-void
.end method
