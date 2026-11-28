.class public final synthetic Lcom/apple/android/music/profiles/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/profiles/E;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/profiles/E;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/profiles/E;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/profiles/E;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/profiles/E;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LU/L;

    .line 9
    .line 10
    invoke-virtual {v0}, LU/L;->d()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v1, Lw0/n1;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct {v1, v0, v2}, Lw0/n1;-><init>(LU/L;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x3

    .line 25
    iget-object p0, p0, Lcom/apple/android/music/profiles/E;->c:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p0, LNj/G;

    .line 28
    .line 29
    invoke-static {p0, v2, v2, v1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :pswitch_0
    iget-object v0, p0, Lcom/apple/android/music/profiles/E;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Landroid/content/Context;

    .line 41
    .line 42
    iget-object p0, p0, Lcom/apple/android/music/profiles/E;->c:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {v0, p0}, LJc/a;->d(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :pswitch_1
    new-instance v0, Lj3/e$a;

    .line 52
    .line 53
    iget-object v1, p0, Lcom/apple/android/music/profiles/E;->c:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v1, Landroidx/glance/session/SessionWorker$d$a;

    .line 56
    .line 57
    const/4 v2, 0x0

    .line 58
    invoke-direct {v0, v1, v2}, Lj3/e$a;-><init>(Landroidx/glance/session/SessionWorker$d$a;Lkotlin/coroutines/Continuation;)V

    .line 59
    .line 60
    .line 61
    const/4 v1, 0x3

    .line 62
    iget-object p0, p0, Lcom/apple/android/music/profiles/E;->b:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p0, LNj/G;

    .line 65
    .line 66
    invoke-static {p0, v2, v2, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 67
    .line 68
    .line 69
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0

    .line 72
    :pswitch_2
    iget-object v0, p0, Lcom/apple/android/music/profiles/E;->b:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, Lcom/apple/android/music/profiles/W;

    .line 75
    .line 76
    check-cast v0, Lcom/apple/android/music/profiles/W$d;

    .line 77
    .line 78
    iget-object v0, v0, Lcom/apple/android/music/profiles/W$d;->a:Ljava/lang/String;

    .line 79
    .line 80
    const-string v1, "Profile ID mismatch: entity.id="

    .line 81
    .line 82
    const-string v2, ", expected="

    .line 83
    .line 84
    invoke-static {v1, v0, v2}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    iget-object p0, p0, Lcom/apple/android/music/profiles/E;->c:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast p0, Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0

    .line 100
    nop

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
