.class public Ll5/k0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp4/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll5/k0;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:[I

.field public final synthetic b:Ll5/k0;


# direct methods
.method public constructor <init>(Ll5/k0;[I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ll5/k0$b;->b:Ll5/k0;

    .line 2
    .line 3
    iput-object p2, p0, Ll5/k0$b;->a:[I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object p1, p0, Ll5/k0$b;->a:[I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    aget v1, p1, v0

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    add-int/2addr v1, v2

    .line 8
    aput v1, p1, v0

    .line 9
    .line 10
    const/4 p1, 0x5

    .line 11
    if-lt v1, p1, :cond_1

    .line 12
    .line 13
    iget-object p1, p0, Ll5/k0$b;->b:Ll5/k0;

    .line 14
    .line 15
    iget-object p1, p1, Ll5/k0;->a:Ll5/s0$a;

    .line 16
    .line 17
    invoke-interface {p1, v0}, Ll5/s0$a;->a(Z)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Ll5/k0$b;->b:Ll5/k0;

    .line 21
    .line 22
    invoke-static {p1}, Ll5/k0;->B(Ll5/k0;)Lk5/x;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    iget-object p1, p0, Ll5/k0$b;->b:Ll5/k0;

    .line 33
    .line 34
    invoke-static {p1}, Ll5/k0;->B(Ll5/k0;)Lk5/x;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    const/16 v1, 0x8

    .line 47
    .line 48
    if-ne p1, v1, :cond_0

    .line 49
    .line 50
    iget-object p1, p0, Ll5/k0$b;->b:Ll5/k0;

    .line 51
    .line 52
    invoke-static {p1}, Ll5/k0;->C(Ll5/k0;)Lk5/C;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-eqz p1, :cond_0

    .line 61
    .line 62
    iget-object p1, p0, Ll5/k0$b;->b:Ll5/k0;

    .line 63
    .line 64
    invoke-static {p1}, Ll5/k0;->C(Ll5/k0;)Lk5/C;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-ne p1, v1, :cond_0

    .line 77
    .line 78
    iget-object p1, p0, Ll5/k0$b;->b:Ll5/k0;

    .line 79
    .line 80
    invoke-static {p1}, Ll5/k0;->D(Ll5/k0;)Lk5/H;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-eqz p1, :cond_0

    .line 89
    .line 90
    iget-object p1, p0, Ll5/k0$b;->b:Ll5/k0;

    .line 91
    .line 92
    invoke-static {p1}, Ll5/k0;->D(Ll5/k0;)Lk5/H;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-ne p1, v1, :cond_0

    .line 105
    .line 106
    iget-object p1, p0, Ll5/k0$b;->b:Ll5/k0;

    .line 107
    .line 108
    invoke-static {p1}, Ll5/k0;->E(Ll5/k0;)Lk5/j;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    if-eqz p1, :cond_0

    .line 117
    .line 118
    iget-object p1, p0, Ll5/k0$b;->b:Ll5/k0;

    .line 119
    .line 120
    invoke-static {p1}, Ll5/k0;->E(Ll5/k0;)Lk5/j;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    if-ne p1, v1, :cond_0

    .line 133
    .line 134
    iget-object p1, p0, Ll5/k0$b;->b:Ll5/k0;

    .line 135
    .line 136
    invoke-static {p1}, Ll5/k0;->F(Ll5/k0;)Lk5/f;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    if-eqz p1, :cond_0

    .line 145
    .line 146
    iget-object p1, p0, Ll5/k0$b;->b:Ll5/k0;

    .line 147
    .line 148
    invoke-static {p1}, Ll5/k0;->F(Ll5/k0;)Lk5/f;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    if-ne p1, v1, :cond_0

    .line 161
    .line 162
    const/4 v0, 0x1

    .line 163
    :cond_0
    iget-object p1, p0, Ll5/k0$b;->b:Ll5/k0;

    .line 164
    .line 165
    iget-object p1, p1, Ll5/k0;->a:Ll5/s0$a;

    .line 166
    .line 167
    invoke-interface {p1, v0}, Ll5/s0$a;->B(Z)V

    .line 168
    .line 169
    .line 170
    :cond_1
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Ll5/k0$b;->a:[I

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    aget v0, p1, p2

    .line 5
    .line 6
    add-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    aput v0, p1, p2

    .line 9
    .line 10
    const/4 p1, 0x5

    .line 11
    if-lt v0, p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Ll5/k0$b;->b:Ll5/k0;

    .line 14
    .line 15
    iget-object p1, p1, Ll5/k0;->a:Ll5/s0$a;

    .line 16
    .line 17
    invoke-interface {p1, p2}, Ll5/s0$a;->a(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/k0$b;->b:Ll5/k0;

    .line 2
    .line 3
    iget-object v0, v0, Ll5/k0;->a:Ll5/s0$a;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {v0, v1}, Ll5/s0$a;->a(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
