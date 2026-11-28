.class public final LH/r$c$c;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/r$c;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "TS;",
        "LO1/l;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LH/r$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH/r$c<",
            "TS;>;"
        }
    .end annotation
.end field

.field public final synthetic b:J


# direct methods
.method public constructor <init>(LH/r$c;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH/r$c<",
            "TS;>;J)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH/r$c$c;->a:LH/r$c;

    .line 2
    .line 3
    iput-wide p2, p0, LH/r$c$c;->b:J

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, LH/r$c$c;->a:LH/r$c;

    .line 2
    .line 3
    iget-object v1, v0, LH/r$c;->Q:LH/r;

    .line 4
    .line 5
    invoke-virtual {v1}, LH/r;->e()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget-wide v1, v0, LH/r$c;->T:J

    .line 16
    .line 17
    sget-wide v3, LH/c;->a:J

    .line 18
    .line 19
    invoke-static {v1, v2, v3, v4}, LO1/l;->b(JJ)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-wide p0, p0, LH/r$c$c;->b:J

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-wide p0, v0, LH/r$c;->T:J

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object p0, v0, LH/r$c;->Q:LH/r;

    .line 32
    .line 33
    iget-object p0, p0, LH/r;->e:LF/K;

    .line 34
    .line 35
    invoke-virtual {p0, p1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Lz0/D1;

    .line 40
    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, LO1/l;

    .line 48
    .line 49
    iget-wide p0, p0, LO1/l;->a:J

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const-wide/16 p0, 0x0

    .line 53
    .line 54
    :goto_0
    new-instance v0, LO1/l;

    .line 55
    .line 56
    invoke-direct {v0, p0, p1}, LO1/l;-><init>(J)V

    .line 57
    .line 58
    .line 59
    return-object v0
.end method
