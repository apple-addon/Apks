.class public final Lw0/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LI/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/b0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "LV0/l0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:LK/p1;

.field public final synthetic e:LV0/f0;

.field public final synthetic f:J

.field public final synthetic g:F

.field public final synthetic h:F

.field public final synthetic j:LH0/h;


# direct methods
.method public constructor <init>(LO0/i;LI/b0;Lz0/t0;LK/p1;LV0/f0;JFFLH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/q;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/q;->b:LI/b0;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/q;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/q;->d:LK/p1;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/q;->e:LV0/f0;

    .line 13
    .line 14
    iput-wide p6, p0, Lw0/q;->f:J

    .line 15
    .line 16
    iput p8, p0, Lw0/q;->g:F

    .line 17
    .line 18
    iput p9, p0, Lw0/q;->h:F

    .line 19
    .line 20
    iput-object p10, p0, Lw0/q;->j:LH0/h;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v10, p1

    .line 2
    check-cast v10, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p2, p1, 0x3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq p2, v0, :cond_0

    .line 15
    .line 16
    move p2, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p2, 0x0

    .line 19
    :goto_0
    and-int/2addr p1, v1

    .line 20
    invoke-interface {v10, p1, p2}, Lz0/n;->s(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object v1, p0, Lw0/q;->b:LI/b0;

    .line 27
    .line 28
    iget-object v9, p0, Lw0/q;->j:LH0/h;

    .line 29
    .line 30
    const/16 v11, 0x180

    .line 31
    .line 32
    iget-object v0, p0, Lw0/q;->a:LO0/i;

    .line 33
    .line 34
    iget-object v2, p0, Lw0/q;->c:Lz0/t0;

    .line 35
    .line 36
    iget-object v3, p0, Lw0/q;->d:LK/p1;

    .line 37
    .line 38
    iget-object v4, p0, Lw0/q;->e:LV0/f0;

    .line 39
    .line 40
    iget-wide v5, p0, Lw0/q;->f:J

    .line 41
    .line 42
    iget v7, p0, Lw0/q;->g:F

    .line 43
    .line 44
    iget v8, p0, Lw0/q;->h:F

    .line 45
    .line 46
    invoke-static/range {v0 .. v11}, Lw0/j2;->a(LO0/i;LI/b0;Lz0/t0;LK/p1;LV0/f0;JFFLH0/h;Lz0/n;I)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-interface {v10}, Lz0/n;->I()V

    .line 51
    .line 52
    .line 53
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object p0
.end method
