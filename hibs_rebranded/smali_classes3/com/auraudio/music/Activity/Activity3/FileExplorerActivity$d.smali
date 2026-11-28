.class public Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->k4()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    if-nez p1, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 10
    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    invoke-static {p1, v2, v3}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->R3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;J)J

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 19
    .line 20
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-static {p1, v2}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->T3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;F)F

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 28
    .line 29
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->V3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;F)F

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 37
    .line 38
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->X3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Z)Z

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 42
    .line 43
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->Z3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Z)Z

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->S3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)F

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    float-to-int p2, p2

    .line 53
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 54
    .line 55
    invoke-static {v2}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->U3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)F

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    float-to-int v2, v2

    .line 60
    invoke-virtual {p1, p2, v2}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->F4(II)I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    const/4 p2, -0x1

    .line 65
    if-ne p1, p2, :cond_0

    .line 66
    .line 67
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 68
    .line 69
    invoke-static {p1, v1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->X3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Z)Z

    .line 70
    .line 71
    .line 72
    return v1

    .line 73
    :cond_0
    return v0

    .line 74
    :cond_1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    const/4 v2, 0x2

    .line 79
    if-ne p1, v2, :cond_2

    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 82
    .line 83
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->W3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 90
    .line 91
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->a4(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Landroid/view/MotionEvent;)Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-eqz p1, :cond_4

    .line 96
    .line 97
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 98
    .line 99
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->Y3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-nez p1, :cond_4

    .line 104
    .line 105
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 106
    .line 107
    invoke-static {p1, v1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->Z3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Z)Z

    .line 108
    .line 109
    .line 110
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 111
    .line 112
    iget-object p1, p1, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 113
    .line 114
    invoke-interface {p1}, Lt5/v;->onLongClickInInvalidPosition()V

    .line 115
    .line 116
    .line 117
    return v1

    .line 118
    :cond_2
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    if-ne p1, v1, :cond_4

    .line 123
    .line 124
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 125
    .line 126
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->W3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    if-eqz p1, :cond_3

    .line 131
    .line 132
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 133
    .line 134
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->a4(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Landroid/view/MotionEvent;)Z

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    if-eqz p1, :cond_3

    .line 139
    .line 140
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 141
    .line 142
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->Y3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;)Z

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    if-nez p1, :cond_3

    .line 147
    .line 148
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 149
    .line 150
    iget-object p1, p1, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->b:Lt5/v;

    .line 151
    .line 152
    invoke-interface {p1}, Lt5/v;->onLongClickInInvalidPosition()V

    .line 153
    .line 154
    .line 155
    return v1

    .line 156
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;

    .line 157
    .line 158
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;->Z3(Lcom/auraudio/music/Activity/Activity3/FileExplorerActivity;Z)Z

    .line 159
    .line 160
    .line 161
    :cond_4
    return v0
.end method
