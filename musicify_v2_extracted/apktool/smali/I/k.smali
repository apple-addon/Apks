.class public final LI/k;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "V:",
        "LI/s;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LI/S0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/S0<",
            "TT;TV;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final c:J

.field public final d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lz0/C0;

.field public f:LI/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TV;"
        }
    .end annotation
.end field

.field public g:J

.field public h:J

.field public final i:Lz0/C0;


# direct methods
.method public constructor <init>(Ljava/lang/Object;LI/S0;LI/s;JLjava/lang/Object;JLoi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LI/k;->a:LI/S0;

    .line 5
    .line 6
    iput-object p6, p0, LI/k;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iput-wide p7, p0, LI/k;->c:J

    .line 9
    .line 10
    iput-object p9, p0, LI/k;->d:Loi/a;

    .line 11
    .line 12
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, LI/k;->e:Lz0/C0;

    .line 17
    .line 18
    invoke-static {p3}, LGj/r;->e(LI/s;)LI/s;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, LI/k;->f:LI/s;

    .line 23
    .line 24
    iput-wide p4, p0, LI/k;->g:J

    .line 25
    .line 26
    const-wide/high16 p1, -0x8000000000000000L

    .line 27
    .line 28
    iput-wide p1, p0, LI/k;->h:J

    .line 29
    .line 30
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, LI/k;->i:Lz0/C0;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    iget-object v1, p0, LI/k;->i:Lz0/C0;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LI/k;->d:Loi/a;

    .line 9
    .line 10
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method
