.class public final synthetic Lm0/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/E;

.field public final synthetic b:Lm0/q;

.field public final synthetic c:Lkotlin/jvm/internal/E;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm0/l;->a:Lkotlin/jvm/internal/E;

    .line 5
    .line 6
    iput-object p3, p0, Lm0/l;->b:Lm0/q;

    .line 7
    .line 8
    iput-object p2, p0, Lm0/l;->c:Lkotlin/jvm/internal/E;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LU0/c;

    .line 2
    .line 3
    iget-object p1, p0, Lm0/l;->b:Lm0/q;

    .line 4
    .line 5
    invoke-virtual {p1}, Lm0/q;->k()LU0/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, LU0/d;->c()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-static {v0, v1}, Lp0/S;->a(J)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iget-object v2, p0, Lm0/l;->a:Lkotlin/jvm/internal/E;

    .line 18
    .line 19
    iput-wide v0, v2, Lkotlin/jvm/internal/E;->a:J

    .line 20
    .line 21
    iget-object p0, p0, Lm0/l;->c:Lkotlin/jvm/internal/E;

    .line 22
    .line 23
    const-wide/16 v0, 0x0

    .line 24
    .line 25
    iput-wide v0, p0, Lkotlin/jvm/internal/E;->a:J

    .line 26
    .line 27
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 28
    .line 29
    iget-object v3, p1, Lm0/q;->l:Lz0/C0;

    .line 30
    .line 31
    invoke-virtual {v3, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Lm0/q;->q()Lm1/A;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-eqz p0, :cond_0

    .line 39
    .line 40
    invoke-interface {p0, v0, v1}, Lm1/A;->p(J)J

    .line 41
    .line 42
    .line 43
    move-result-wide v0

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    :goto_0
    new-instance p0, LU0/c;

    .line 51
    .line 52
    invoke-direct {p0, v0, v1}, LU0/c;-><init>(J)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p1, Lm0/q;->o:Lz0/C0;

    .line 56
    .line 57
    invoke-virtual {v0, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sget-object p0, Lb0/F0;->Cursor:Lb0/F0;

    .line 61
    .line 62
    iget-wide v0, v2, Lkotlin/jvm/internal/E;->a:J

    .line 63
    .line 64
    invoke-virtual {p1, p0, v0, v1}, Lm0/q;->z(Lb0/F0;J)V

    .line 65
    .line 66
    .line 67
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0
.end method
