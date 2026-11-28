.class public final LH/r$c$a;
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
        "Lm1/y0$a;",
        "Lkotlin/Unit;",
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

.field public final synthetic b:Lm1/y0;

.field public final synthetic c:J


# direct methods
.method public constructor <init>(LH/r$c;Lm1/y0;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH/r$c<",
            "TS;>;",
            "Lm1/y0;",
            "J)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH/r$c$a;->a:LH/r$c;

    .line 2
    .line 3
    iput-object p2, p0, LH/r$c$a;->b:Lm1/y0;

    .line 4
    .line 5
    iput-wide p3, p0, LH/r$c$a;->c:J

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Lm1/y0$a;

    .line 2
    .line 3
    iget-object v0, p0, LH/r$c$a;->a:LH/r$c;

    .line 4
    .line 5
    iget-object v0, v0, LH/r$c;->Q:LH/r;

    .line 6
    .line 7
    iget-object v1, v0, LH/r;->b:LO0/c;

    .line 8
    .line 9
    iget-object v0, p0, LH/r$c$a;->b:Lm1/y0;

    .line 10
    .line 11
    iget v2, v0, Lm1/y0;->a:I

    .line 12
    .line 13
    iget v3, v0, Lm1/y0;->b:I

    .line 14
    .line 15
    int-to-long v4, v2

    .line 16
    const/16 v2, 0x20

    .line 17
    .line 18
    shl-long/2addr v4, v2

    .line 19
    int-to-long v2, v3

    .line 20
    const-wide v6, 0xffffffffL

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    and-long/2addr v2, v6

    .line 26
    or-long/2addr v2, v4

    .line 27
    iget-wide v4, p0, LH/r$c$a;->c:J

    .line 28
    .line 29
    sget-object v6, LO1/n;->Ltr:LO1/n;

    .line 30
    .line 31
    invoke-interface/range {v1 .. v6}, LO0/c;->a(JJLO1/n;)J

    .line 32
    .line 33
    .line 34
    move-result-wide v1

    .line 35
    invoke-static {p1, v0, v1, v2}, Lm1/y0$a;->j(Lm1/y0$a;Lm1/y0;J)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
