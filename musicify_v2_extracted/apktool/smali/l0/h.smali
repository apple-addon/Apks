.class public final synthetic Ll0/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lk0/e$a;


# instance fields
.field public final synthetic a:Ll0/p;


# direct methods
.method public synthetic constructor <init>(Ll0/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/h;->a:Ll0/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lk0/b;Lk0/b;Z)V
    .locals 10

    .line 1
    iget-wide v0, p1, Lk0/b;->d:J

    .line 2
    .line 3
    iget-wide v2, p2, Lk0/b;->d:J

    .line 4
    .line 5
    iget-object p0, p0, Ll0/h;->a:Ll0/p;

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Ll0/p;->a()Landroid/view/inputmethod/InputMethodManager;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p0, p0, Ll0/p;->a:Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {p1, p0}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-static {v0, v1, v2, v3}, Lz1/W;->c(JJ)Z

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    iget-object p2, p2, Lk0/b;->e:Lz1/W;

    .line 24
    .line 25
    if-eqz p3, :cond_2

    .line 26
    .line 27
    iget-object p1, p1, Lk0/b;->e:Lz1/W;

    .line 28
    .line 29
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-void

    .line 37
    :cond_2
    :goto_0
    invoke-static {v2, v3}, Lz1/W;->g(J)I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    invoke-static {v2, v3}, Lz1/W;->f(J)I

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    const/4 p1, -0x1

    .line 46
    if-eqz p2, :cond_3

    .line 47
    .line 48
    iget-wide v0, p2, Lz1/W;->a:J

    .line 49
    .line 50
    invoke-static {v0, v1}, Lz1/W;->g(J)I

    .line 51
    .line 52
    .line 53
    move-result p3

    .line 54
    move v8, p3

    .line 55
    goto :goto_1

    .line 56
    :cond_3
    move v8, p1

    .line 57
    :goto_1
    if-eqz p2, :cond_4

    .line 58
    .line 59
    iget-wide p1, p2, Lz1/W;->a:J

    .line 60
    .line 61
    invoke-static {p1, p2}, Lz1/W;->f(J)I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    :cond_4
    move v9, p1

    .line 66
    invoke-virtual {p0}, Ll0/p;->a()Landroid/view/inputmethod/InputMethodManager;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    iget-object v5, p0, Ll0/p;->a:Landroid/view/View;

    .line 71
    .line 72
    invoke-virtual/range {v4 .. v9}, Landroid/view/inputmethod/InputMethodManager;->updateSelection(Landroid/view/View;IIII)V

    .line 73
    .line 74
    .line 75
    return-void
.end method
