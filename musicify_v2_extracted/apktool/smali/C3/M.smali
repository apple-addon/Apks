.class public final synthetic LC3/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:LC3/O;


# direct methods
.method public synthetic constructor <init>(LC3/O;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC3/M;->a:LC3/O;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 2

    .line 1
    iget-object p0, p0, LC3/M;->a:LC3/O;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget p1, p1, Landroid/os/Message;->what:I

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    if-eq p1, v0, :cond_3

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    if-eq p1, v1, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x3

    .line 15
    if-eq p1, v1, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x4

    .line 18
    if-eq p1, v1, :cond_0

    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    return p0

    .line 22
    :cond_0
    iget-object p0, p0, LC3/O;->j:LC3/O$e;

    .line 23
    .line 24
    invoke-virtual {p0}, LC3/O$e;->a()V

    .line 25
    .line 26
    .line 27
    return v0

    .line 28
    :cond_1
    iget-object p0, p0, LC3/O;->i:LC3/O$d;

    .line 29
    .line 30
    invoke-virtual {p0}, LC3/O$d;->a()V

    .line 31
    .line 32
    .line 33
    return v0

    .line 34
    :cond_2
    iget-object p0, p0, LC3/O;->h:LC3/O$c;

    .line 35
    .line 36
    invoke-virtual {p0}, LC3/O$c;->a()V

    .line 37
    .line 38
    .line 39
    return v0

    .line 40
    :cond_3
    iget-object p0, p0, LC3/O;->g:LC3/O$b;

    .line 41
    .line 42
    invoke-virtual {p0}, LC3/O$b;->a()V

    .line 43
    .line 44
    .line 45
    return v0
.end method
