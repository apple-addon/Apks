.class public final Lcom/google/android/gms/internal/cast/w6;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lcom/google/android/gms/internal/cast/t6;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/cast/t6;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/w6;->a:Lcom/google/android/gms/internal/cast/t6;

    .line 7
    .line 8
    iput-object p0, p1, Lcom/google/android/gms/internal/cast/v6;->c:Lcom/google/android/gms/internal/cast/w6;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/Object;Lcom/google/android/gms/internal/cast/r7;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p2, Lcom/google/android/gms/internal/cast/j6;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/w6;->a:Lcom/google/android/gms/internal/cast/t6;

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    invoke-virtual {v0, p1, v1}, Lcom/google/android/gms/internal/cast/t6;->e(II)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, p3}, Lcom/google/android/gms/internal/cast/j6;->d(Lcom/google/android/gms/internal/cast/r7;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/cast/t6;->p(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p3, p2, p0}, Lcom/google/android/gms/internal/cast/r7;->f(Ljava/lang/Object;Lcom/google/android/gms/internal/cast/w6;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
