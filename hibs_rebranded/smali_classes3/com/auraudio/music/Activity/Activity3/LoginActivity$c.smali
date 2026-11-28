.class public Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/LoginActivity;->initFoucsMove()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/16 p2, 0x13

    .line 6
    .line 7
    const/4 p3, 0x1

    .line 8
    if-eq p1, p2, :cond_1

    .line 9
    .line 10
    const/16 p2, 0x14

    .line 11
    .line 12
    if-eq p1, p2, :cond_0

    .line 13
    .line 14
    goto/16 :goto_0

    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->w3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Landroid/widget/ImageButton;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->x3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Landroid/widget/EditText;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->y3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Landroid/widget/ImageButton;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->z3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Landroid/widget/Button;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 53
    .line 54
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->A3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Landroid/widget/ImageView;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->B3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Landroid/widget/ImageView;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 71
    .line 72
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->C3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Landroid/widget/ImageView;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 81
    .line 82
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->w3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Landroid/widget/ImageButton;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 90
    .line 91
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->x3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Landroid/widget/EditText;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 99
    .line 100
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->y3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Landroid/widget/ImageButton;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 108
    .line 109
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->z3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Landroid/widget/Button;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 114
    .line 115
    .line 116
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 117
    .line 118
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->A3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Landroid/widget/ImageView;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 123
    .line 124
    .line 125
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 126
    .line 127
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->B3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Landroid/widget/ImageView;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 132
    .line 133
    .line 134
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 135
    .line 136
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->C3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Landroid/widget/ImageView;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-virtual {p1, p3}, Landroid/view/View;->setFocusable(Z)V

    .line 141
    .line 142
    .line 143
    :goto_0
    const/4 p1, 0x0

    .line 144
    return p1
.end method
