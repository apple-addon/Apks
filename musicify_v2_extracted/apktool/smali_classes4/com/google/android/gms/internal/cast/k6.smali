.class public final Lcom/google/android/gms/internal/cast/k6;
.super Lce/m;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/google/android/gms/internal/cast/G6;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/cast/G6;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/k6;->a:Lcom/google/android/gms/internal/cast/G6;

    .line 2
    .line 3
    invoke-direct {p0}, Lce/m;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onTransferFailed(II)V
    .locals 1

    .line 1
    new-instance p1, Lcom/google/android/gms/internal/cast/l0;

    .line 2
    .line 3
    const/16 v0, 0xb

    .line 4
    .line 5
    invoke-direct {p1, v0}, Lcom/google/android/gms/internal/cast/l0;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    iput-object p2, p1, Lcom/google/android/gms/internal/cast/l0;->a:Ljava/lang/Integer;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/k6;->a:Lcom/google/android/gms/internal/cast/G6;

    .line 15
    .line 16
    iget-object p2, p0, Lcom/google/android/gms/internal/cast/G6;->b:Lcom/google/android/gms/internal/cast/F;

    .line 17
    .line 18
    iget p2, p2, Lcom/google/android/gms/internal/cast/F;->g:I

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    if-ne p2, v0, :cond_0

    .line 22
    .line 23
    const/4 p2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p2, 0x0

    .line 26
    :goto_0
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    iput-object p2, p1, Lcom/google/android/gms/internal/cast/l0;->b:Ljava/lang/Boolean;

    .line 31
    .line 32
    new-instance p2, Lcom/google/android/gms/internal/cast/m0;

    .line 33
    .line 34
    invoke-direct {p2, p1}, Lcom/google/android/gms/internal/cast/m0;-><init>(Lcom/google/android/gms/internal/cast/l0;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/cast/G6;->a(Lcom/google/android/gms/internal/cast/m0;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final onTransferred(ILbe/q;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onTransferring(I)V
    .locals 3

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/cast/l0;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/cast/l0;-><init>(I)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/k6;->a:Lcom/google/android/gms/internal/cast/G6;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/G6;->b:Lcom/google/android/gms/internal/cast/F;

    .line 11
    .line 12
    iget v1, v1, Lcom/google/android/gms/internal/cast/F;->g:I

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iput-object v1, v0, Lcom/google/android/gms/internal/cast/l0;->b:Ljava/lang/Boolean;

    .line 25
    .line 26
    new-instance v1, Lcom/google/android/gms/internal/cast/m0;

    .line 27
    .line 28
    invoke-direct {v1, v0}, Lcom/google/android/gms/internal/cast/m0;-><init>(Lcom/google/android/gms/internal/cast/l0;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/cast/G6;->a(Lcom/google/android/gms/internal/cast/m0;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/G6;->b()Lcom/google/android/gms/internal/cast/b;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    new-instance v0, Lcom/google/android/gms/internal/cast/x;

    .line 39
    .line 40
    invoke-direct {v0, p1}, Lcom/google/android/gms/internal/cast/x;-><init>(I)V

    .line 41
    .line 42
    .line 43
    new-instance p1, Lcom/google/android/gms/internal/cast/C;

    .line 44
    .line 45
    invoke-direct {p1, v0}, Lcom/google/android/gms/internal/cast/C;-><init>(Lcom/google/android/gms/internal/cast/x;)V

    .line 46
    .line 47
    .line 48
    iget-wide v0, p0, Lcom/google/android/gms/internal/cast/b;->h:J

    .line 49
    .line 50
    iput-wide v0, p1, Lcom/google/android/gms/internal/cast/C;->c:J

    .line 51
    .line 52
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/b;->c:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    return-void
.end method
