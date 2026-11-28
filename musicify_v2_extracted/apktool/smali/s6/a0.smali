.class public final Ls6/a0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ls6/n;

.field public final c:Ls6/T;

.field public final d:Ls6/Z;

.field public final e:Ls6/Z;

.field public f:Z

.field public g:Lcom/google/android/gms/internal/play_billing/H;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ls6/n;Ls6/T;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget v0, Lcom/google/android/gms/internal/play_billing/H;->c:I

    .line 5
    .line 6
    sget-object v0, Lcom/google/android/gms/internal/play_billing/P;->k:Lcom/google/android/gms/internal/play_billing/P;

    .line 7
    .line 8
    iput-object v0, p0, Ls6/a0;->g:Lcom/google/android/gms/internal/play_billing/H;

    .line 9
    .line 10
    iput-object p1, p0, Ls6/a0;->a:Landroid/content/Context;

    .line 11
    .line 12
    iput-object p2, p0, Ls6/a0;->b:Ls6/n;

    .line 13
    .line 14
    iput-object p3, p0, Ls6/a0;->c:Ls6/T;

    .line 15
    .line 16
    new-instance p1, Ls6/Z;

    .line 17
    .line 18
    const/4 p2, 0x1

    .line 19
    invoke-direct {p1, p0, p2}, Ls6/Z;-><init>(Ls6/a0;Z)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Ls6/a0;->d:Ls6/Z;

    .line 23
    .line 24
    new-instance p1, Ls6/Z;

    .line 25
    .line 26
    const/4 p2, 0x0

    .line 27
    invoke-direct {p1, p0, p2}, Ls6/Z;-><init>(Ls6/a0;Z)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Ls6/a0;->e:Ls6/Z;

    .line 31
    .line 32
    return-void
.end method
