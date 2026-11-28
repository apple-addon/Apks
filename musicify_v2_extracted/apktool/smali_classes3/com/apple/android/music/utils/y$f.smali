.class public final Lcom/apple/android/music/utils/y$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/utils/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "f"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/utils/y;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/utils/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/y$f;->a:Lcom/apple/android/music/utils/y;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/utils/y$f;->a:Lcom/apple/android/music/utils/y;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/utils/y;->d:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LFe/a;

    .line 9
    .line 10
    sget-object v4, Lke/a$d;->G:Lke/a$d$c;

    .line 11
    .line 12
    sget-object v5, Lke/f$a;->c:Lke/f$a;

    .line 13
    .line 14
    sget-object v3, LYd/a;->l:Lke/a;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct/range {v0 .. v5}, Lke/f;-><init>(Landroid/content/Context;Landroid/app/Activity;Lke/a;Lke/a$d;Lke/f$a;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Lk8/V;

    .line 25
    .line 26
    invoke-direct {v2, v0}, Lk8/V;-><init>(LFe/a;)V

    .line 27
    .line 28
    .line 29
    iput-object v2, v1, Lle/p$a;->a:Lle/n;

    .line 30
    .line 31
    sget-object v2, LFe/b;->a:Lje/d;

    .line 32
    .line 33
    filled-new-array {v2}, [Lje/d;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    iput-object v2, v1, Lle/p$a;->c:[Lje/d;

    .line 38
    .line 39
    const/16 v2, 0x61f

    .line 40
    .line 41
    iput v2, v1, Lle/p$a;->d:I

    .line 42
    .line 43
    invoke-virtual {v1}, Lle/p$a;->a()Lle/P;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const/4 v2, 0x1

    .line 48
    invoke-virtual {v0, v2, v1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-string v1, "startSmsRetriever(...)"

    .line 53
    .line 54
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    new-instance v1, LK/y0;

    .line 58
    .line 59
    const/4 v2, 0x4

    .line 60
    invoke-direct {v1, v2}, LK/y0;-><init>(I)V

    .line 61
    .line 62
    .line 63
    new-instance v2, LI3/z;

    .line 64
    .line 65
    invoke-direct {v2, v1}, LI3/z;-><init>(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v2}, LVe/F;->f(LVe/g;)LVe/F;

    .line 69
    .line 70
    .line 71
    new-instance v1, LJ4/R2;

    .line 72
    .line 73
    invoke-direct {v1, p0}, LJ4/R2;-><init>(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    sget-object v2, LVe/m;->a:LVe/E;

    .line 77
    .line 78
    invoke-virtual {v0, v2, v1}, LVe/F;->e(Ljava/util/concurrent/Executor;LVe/f;)LVe/F;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :catch_0
    iget-object p0, p0, Lcom/apple/android/music/utils/y;->c:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 83
    .line 84
    if-eqz p0, :cond_0

    .line 85
    .line 86
    const/4 v0, 0x0

    .line 87
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/WebViewModel$b$b;->b(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :cond_0
    return-void
.end method
