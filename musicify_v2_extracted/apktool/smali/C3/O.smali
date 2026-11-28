.class public final LC3/O;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC3/O$a;,
        LC3/O$b;,
        LC3/O$c;,
        LC3/O$d;,
        LC3/O$e;
    }
.end annotation


# instance fields
.field public final a:Landroidx/media3/exoplayer/c;

.field public final b:LC3/N;

.field public final c:LC3/O$a;

.field public final d:LC3/Q;

.field public final e:Lz3/M$b;

.field public final f:LC3/t;

.field public final g:LC3/O$b;

.field public final h:LC3/O$c;

.field public final i:LC3/O$d;

.field public final j:LC3/O$e;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/c;LC3/O$a;LC3/Q;IIII)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC3/O;->a:Landroidx/media3/exoplayer/c;

    .line 5
    .line 6
    iput-object p2, p0, LC3/O;->c:LC3/O$a;

    .line 7
    .line 8
    iput-object p3, p0, LC3/O;->d:LC3/Q;

    .line 9
    .line 10
    new-instance p2, Lz3/M$b;

    .line 11
    .line 12
    invoke-direct {p2}, Lz3/M$b;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p2, p0, LC3/O;->e:Lz3/M$b;

    .line 16
    .line 17
    new-instance p2, LC3/M;

    .line 18
    .line 19
    invoke-direct {p2, p0}, LC3/M;-><init>(LC3/O;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p1, Landroidx/media3/exoplayer/c;->t:Landroid/os/Looper;

    .line 23
    .line 24
    invoke-virtual {p3, v0, p2}, LC3/Q;->createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)LC3/S;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    iput-object p2, p0, LC3/O;->f:LC3/t;

    .line 29
    .line 30
    new-instance p2, LC3/O$b;

    .line 31
    .line 32
    invoke-direct {p2, p0, p4}, LC3/O$b;-><init>(LC3/O;I)V

    .line 33
    .line 34
    .line 35
    iput-object p2, p0, LC3/O;->g:LC3/O$b;

    .line 36
    .line 37
    new-instance p2, LC3/O$c;

    .line 38
    .line 39
    invoke-direct {p2, p0, p5}, LC3/O$c;-><init>(LC3/O;I)V

    .line 40
    .line 41
    .line 42
    iput-object p2, p0, LC3/O;->h:LC3/O$c;

    .line 43
    .line 44
    new-instance p2, LC3/O$d;

    .line 45
    .line 46
    invoke-direct {p2, p0, p6}, LC3/O$d;-><init>(LC3/O;I)V

    .line 47
    .line 48
    .line 49
    iput-object p2, p0, LC3/O;->i:LC3/O$d;

    .line 50
    .line 51
    new-instance p2, LC3/O$e;

    .line 52
    .line 53
    invoke-direct {p2, p0, p7}, LC3/O$e;-><init>(LC3/O;I)V

    .line 54
    .line 55
    .line 56
    iput-object p2, p0, LC3/O;->j:LC3/O$e;

    .line 57
    .line 58
    new-instance p2, LC3/N;

    .line 59
    .line 60
    invoke-direct {p2, p0}, LC3/N;-><init>(LC3/O;)V

    .line 61
    .line 62
    .line 63
    iput-object p2, p0, LC3/O;->b:LC3/N;

    .line 64
    .line 65
    iget-object p0, p1, Landroidx/media3/exoplayer/c;->m:LC3/w;

    .line 66
    .line 67
    invoke-virtual {p0, p2}, LC3/w;->a(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method
