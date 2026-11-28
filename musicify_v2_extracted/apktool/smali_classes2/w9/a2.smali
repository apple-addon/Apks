.class public final Lw9/a2;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic b:I


# instance fields
.field public final a:Lw9/Q;


# direct methods
.method public constructor <init>(Lw9/Q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw9/a2;->a:Lw9/Q;

    .line 5
    .line 6
    return-void
.end method

.method public static a(Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Llb/a;->f()Lmb/a;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Llb/a;->a()LCk/b0;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object v1, v1, LCk/b0;->a:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v1, Landroid/content/Context;

    .line 33
    .line 34
    check-cast p0, Lmb/b;

    .line 35
    .line 36
    invoke-virtual {p0, v1}, Lmb/b;->e(Landroid/content/Context;)Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-eqz p0, :cond_1

    .line 41
    .line 42
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiSharedPreferences$SV_MediaApi_release()Ls9/c;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-eqz p0, :cond_0

    .line 49
    .line 50
    invoke-interface {p0}, Ls9/c;->a()Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    const/4 p0, 0x0

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {p0}, Llb/a;->f()Lmb/a;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1}, Llb/a;->a()LCk/b0;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iget-object v1, v1, LCk/b0;->a:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v1, Landroid/content/Context;

    .line 76
    .line 77
    check-cast p0, Lmb/b;

    .line 78
    .line 79
    invoke-virtual {p0, v1}, Lmb/b;->g(Landroid/content/Context;)Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    sget-object v1, Lw9/Y1;->a:Lw9/Y1;

    .line 88
    .line 89
    invoke-virtual {v0, v1, p0}, LNj/l;->d(Loi/l;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 97
    .line 98
    return-object p0
.end method
