.class public final LH/z;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LH/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LH/r<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LH/r;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH/r<",
            "Ljava/lang/Object;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH/z;->a:LH/r;

    .line 2
    .line 3
    iput-object p2, p0, LH/z;->b:Loi/l;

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
    .locals 11

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, LH/z;->a:LH/r;

    .line 8
    .line 9
    iget-object v1, v0, LH/r;->e:LF/K;

    .line 10
    .line 11
    iget-object v2, v0, LH/r;->a:LI/C0;

    .line 12
    .line 13
    iget-object v2, v2, LI/C0;->d:Lz0/C0;

    .line 14
    .line 15
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lz0/D1;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, LO1/l;

    .line 32
    .line 33
    iget-wide v1, v1, LO1/l;->a:J

    .line 34
    .line 35
    :goto_0
    move-wide v6, v1

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    const-wide/16 v1, 0x0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :goto_1
    int-to-long v1, p1

    .line 41
    const/16 p1, 0x20

    .line 42
    .line 43
    shl-long v3, v1, p1

    .line 44
    .line 45
    const-wide v9, 0xffffffffL

    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    and-long/2addr v1, v9

    .line 51
    or-long v4, v3, v1

    .line 52
    .line 53
    iget-object v3, v0, LH/r;->b:LO0/c;

    .line 54
    .line 55
    sget-object v8, LO1/n;->Ltr:LO1/n;

    .line 56
    .line 57
    invoke-interface/range {v3 .. v8}, LO0/c;->a(JJLO1/n;)J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    and-long/2addr v0, v9

    .line 62
    long-to-int p1, v0

    .line 63
    neg-int p1, p1

    .line 64
    and-long v0, v6, v9

    .line 65
    .line 66
    long-to-int v0, v0

    .line 67
    add-int/2addr p1, v0

    .line 68
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iget-object p0, p0, LH/z;->b:Loi/l;

    .line 73
    .line 74
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    check-cast p0, Ljava/lang/Integer;

    .line 79
    .line 80
    return-object p0
.end method
