.class public abstract LD9/e;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Z

.field public final b:Landroid/content/Context;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LD9/e;->a:Z

    .line 6
    .line 7
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, LD9/e;->b:Landroid/content/Context;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LD9/e;->f()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, LP9/d;

    .line 8
    .line 9
    invoke-virtual {p0}, LD9/e;->i()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    invoke-direct {v1, p0, v0}, LP9/d;-><init>(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LD9/e;->g()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v1, p0, LD9/e;->a:Z

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance v1, LP9/d;

    .line 12
    .line 13
    invoke-virtual {p0}, LD9/e;->j()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-direct {v1, p0, v0}, LP9/d;-><init>(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v1}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public c()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LD9/e;->h()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v1, p0, LD9/e;->a:Z

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance v1, LP9/d;

    .line 12
    .line 13
    invoke-virtual {p0}, LD9/e;->k()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-direct {v1, p0, v0}, LP9/d;-><init>(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v1}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public d()V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, LD9/e;->b()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LD9/d;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LD9/d;-><init>(LD9/e;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, LD9/e;->e(LDh/e;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catch_0
    invoke-virtual {p0}, LD9/e;->a()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public abstract e(LDh/e;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LDh/e<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract f()Ljava/lang/Object;
.end method

.method public g()Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public abstract h()Ljava/lang/Object;
.end method

.method public abstract i()I
.end method

.method public j()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public abstract k()I
.end method
