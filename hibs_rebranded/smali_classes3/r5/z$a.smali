.class public Lr5/z$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr5/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr5/z;


# direct methods
.method public constructor <init>(Lr5/z;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr5/z$a;->a:Lr5/z;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 2

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_4

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    if-eq v0, v1, :cond_3

    .line 8
    .line 9
    const/4 p1, 0x4

    .line 10
    if-eq v0, p1, :cond_2

    .line 11
    .line 12
    const/4 p1, 0x6

    .line 13
    if-eq v0, p1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, Lr5/z$a;->a:Lr5/z;

    .line 17
    .line 18
    iget-object p1, p1, Lr5/z;->w:Landroid/app/Dialog;

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    iget-object p1, p0, Lr5/z$a;->a:Lr5/z;

    .line 29
    .line 30
    iget-object p1, p1, Lr5/z;->w:Landroid/app/Dialog;

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 33
    .line 34
    .line 35
    :cond_1
    iget-object p1, p0, Lr5/z$a;->a:Lr5/z;

    .line 36
    .line 37
    invoke-static {p1}, Lr5/z;->u(Lr5/z;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lr5/z$a;->a:Lr5/z;

    .line 41
    .line 42
    invoke-static {p1}, Lr5/z;->v(Lr5/z;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {p1, v0}, Lr5/z;->x(Lr5/z;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    iget-object p1, p0, Lr5/z$a;->a:Lr5/z;

    .line 51
    .line 52
    invoke-static {p1}, Lr5/z;->s(Lr5/z;)Lr5/f;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_5

    .line 57
    .line 58
    iget-object p1, p0, Lr5/z$a;->a:Lr5/z;

    .line 59
    .line 60
    invoke-static {p1}, Lr5/z;->s(Lr5/z;)Lr5/f;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const/4 v0, 0x0

    .line 65
    invoke-virtual {p1, v0}, Lr5/f;->p(Z)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    iget-object v0, p0, Lr5/z$a;->a:Lr5/z;

    .line 70
    .line 71
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p1, Ljava/lang/String;

    .line 74
    .line 75
    invoke-static {v0, p1}, Lr5/z;->r(Lr5/z;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iget-object p1, p0, Lr5/z$a;->a:Lr5/z;

    .line 79
    .line 80
    const/4 v0, 0x0

    .line 81
    invoke-static {p1, v0}, Lr5/z;->t(Lr5/z;Lr5/f;)Lr5/f;

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    iget-object v0, p0, Lr5/z$a;->a:Lr5/z;

    .line 86
    .line 87
    iget v1, p1, Landroid/os/Message;->arg1:I

    .line 88
    .line 89
    invoke-static {v0, v1}, Lr5/z;->f(Lr5/z;I)I

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lr5/z$a;->a:Lr5/z;

    .line 93
    .line 94
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast p1, Ljava/lang/String;

    .line 97
    .line 98
    invoke-static {v0, p1}, Lr5/z;->h(Lr5/z;Ljava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Lr5/z$a;->a:Lr5/z;

    .line 102
    .line 103
    invoke-static {p1}, Lr5/z;->q(Lr5/z;)V

    .line 104
    .line 105
    .line 106
    :cond_5
    :goto_0
    const/4 p1, 0x1

    .line 107
    return p1
.end method
