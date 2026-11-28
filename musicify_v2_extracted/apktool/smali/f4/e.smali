.class public final Lf4/e;
.super Lf4/d;
.source "MusicApp"


# instance fields
.field public final b:LC3/K;

.field public final c:LC3/K;

.field public d:I

.field public e:Z

.field public f:Z

.field public g:I


# direct methods
.method public constructor <init>(LZ3/M;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lf4/d;-><init>(LZ3/M;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, LC3/K;

    .line 5
    .line 6
    sget-object v0, LD3/g;->a:[B

    .line 7
    .line 8
    invoke-direct {p1, v0}, LC3/K;-><init>([B)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lf4/e;->b:LC3/K;

    .line 12
    .line 13
    new-instance p1, LC3/K;

    .line 14
    .line 15
    const/4 v0, 0x4

    .line 16
    invoke-direct {p1, v0}, LC3/K;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lf4/e;->c:LC3/K;

    .line 20
    .line 21
    return-void
.end method
