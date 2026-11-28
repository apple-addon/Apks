.class public abstract LD9/q;
.super LD9/e;
.source "MusicApp"


# instance fields
.field public c:Z

.field public d:Z

.field public e:Z

.field public f:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LD9/e;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LD9/q;->c:Z

    .line 6
    .line 7
    iput-boolean v0, p0, LD9/q;->d:Z

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, LD9/q;->e:Z

    .line 11
    .line 12
    const/4 v0, -0x1

    .line 13
    iput v0, p0, LD9/q;->f:I

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    invoke-super {p0}, LD9/e;->a()V

    .line 2
    .line 3
    .line 4
    iget-boolean p0, p0, LD9/q;->e:Z

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    new-instance v0, Lcom/apple/android/music/events/SnackBarEvent;

    .line 13
    .line 14
    const v1, 0x7f140a4b

    .line 15
    .line 16
    .line 17
    invoke-direct {v0, v1}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public c()V
    .locals 4

    .line 1
    invoke-super {p0}, LD9/e;->c()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LD9/q;->n()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, LD9/q;->e:Z

    .line 12
    .line 13
    :cond_0
    iget-boolean v0, p0, LD9/q;->e:Z

    .line 14
    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    invoke-virtual {p0}, LD9/q;->m()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, -0x1

    .line 22
    if-ne v0, v1, :cond_1

    .line 23
    .line 24
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Lcom/apple/android/music/events/SnackBarEvent;

    .line 29
    .line 30
    invoke-virtual {p0}, LD9/q;->n()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    invoke-direct {v1, p0}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    new-instance v0, Lcom/apple/android/music/events/SnackBarEvent;

    .line 42
    .line 43
    invoke-virtual {p0}, LD9/q;->n()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-virtual {p0}, LD9/q;->m()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-virtual {p0}, LD9/q;->l()Landroid/view/View$OnClickListener;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(IILandroid/view/View$OnClickListener;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, LD9/q;->o()Lcom/google/android/material/snackbar/Snackbar$a;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    if-eqz p0, :cond_2

    .line 63
    .line 64
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 65
    .line 66
    invoke-direct {v1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iput-object v1, v0, Lcom/apple/android/music/events/SnackBarEvent;->g:Ljava/lang/ref/WeakReference;

    .line 70
    .line 71
    :cond_2
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {p0, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :cond_3
    return-void
.end method

.method public l()Landroid/view/View$OnClickListener;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public m()I
    .locals 1

    .line 1
    instance-of v0, p0, LD9/g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    instance-of v0, p0, LD9/c;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    :cond_0
    iget-boolean p0, p0, LD9/q;->c:Z

    .line 10
    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    const p0, 0x7f140a61

    .line 14
    .line 15
    .line 16
    return p0

    .line 17
    :cond_1
    const/4 p0, -0x1

    .line 18
    return p0
.end method

.method public abstract n()I
.end method

.method public o()Lcom/google/android/material/snackbar/Snackbar$a;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method
