.class public final synthetic LA3/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/media/AudioManager$OnAudioFocusChangeListener;


# instance fields
.field public final synthetic a:LA3/g;


# direct methods
.method public synthetic constructor <init>(LA3/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA3/d;->a:LA3/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAudioFocusChange(I)V
    .locals 3

    .line 1
    iget-object p0, p0, LA3/d;->a:LA3/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    const/4 v1, -0x3

    .line 8
    const/4 v2, -0x2

    .line 9
    if-eq p1, v1, :cond_2

    .line 10
    .line 11
    if-eq p1, v2, :cond_2

    .line 12
    .line 13
    const/4 v1, -0x1

    .line 14
    if-eq p1, v1, :cond_1

    .line 15
    .line 16
    if-eq p1, v0, :cond_0

    .line 17
    .line 18
    const-string p0, "Unknown focus change type: "

    .line 19
    .line 20
    invoke-static {p1, p0}, LA3/f;->f(ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const/4 p1, 0x2

    .line 25
    invoke-virtual {p0, p1}, LA3/g;->c(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, LA3/g;->b(I)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    invoke-virtual {p0, v1}, LA3/g;->b(I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, LA3/g;->a()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, LA3/g;->c(I)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    const/4 v1, 0x0

    .line 43
    if-eq p1, v2, :cond_5

    .line 44
    .line 45
    iget-object p1, p0, LA3/g;->d:Lz3/f;

    .line 46
    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    iget p1, p1, Lz3/f;->a:I

    .line 50
    .line 51
    if-ne p1, v0, :cond_3

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    move v0, v1

    .line 55
    :goto_0
    if-eqz v0, :cond_4

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_4
    const/4 p1, 0x4

    .line 59
    invoke-virtual {p0, p1}, LA3/g;->c(I)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_5
    :goto_1
    invoke-virtual {p0, v1}, LA3/g;->b(I)V

    .line 64
    .line 65
    .line 66
    const/4 p1, 0x3

    .line 67
    invoke-virtual {p0, p1}, LA3/g;->c(I)V

    .line 68
    .line 69
    .line 70
    return-void
.end method
