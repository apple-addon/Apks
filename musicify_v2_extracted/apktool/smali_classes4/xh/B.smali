.class public final Lxh/B;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:LH0/h;

.field public final synthetic e:LO1/c;

.field public final synthetic f:I


# direct methods
.method public constructor <init>(LO0/i;JJLH0/h;LO1/c;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxh/B;->a:LO0/i;

    .line 2
    .line 3
    iput-wide p2, p0, Lxh/B;->b:J

    .line 4
    .line 5
    iput-wide p4, p0, Lxh/B;->c:J

    .line 6
    .line 7
    iput-object p6, p0, Lxh/B;->d:LH0/h;

    .line 8
    .line 9
    iput-object p7, p0, Lxh/B;->e:LO1/c;

    .line 10
    .line 11
    iput p8, p0, Lxh/B;->f:I

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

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
    and-int/lit8 p1, p1, 0xb

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v10}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v10}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    new-instance p1, Lxh/A;

    .line 27
    .line 28
    iget-object p2, p0, Lxh/B;->d:LH0/h;

    .line 29
    .line 30
    iget-object v0, p0, Lxh/B;->e:LO1/c;

    .line 31
    .line 32
    iget v1, p0, Lxh/B;->f:I

    .line 33
    .line 34
    invoke-direct {p1, p2, v0, v1}, Lxh/A;-><init>(LH0/h;LO1/c;I)V

    .line 35
    .line 36
    .line 37
    const p2, 0x4f09f2e

    .line 38
    .line 39
    .line 40
    invoke-static {v10, p2, p1}, LH0/i;->b(Lz0/n;ILkotlin/jvm/internal/n;)LH0/h;

    .line 41
    .line 42
    .line 43
    move-result-object v9

    .line 44
    const/high16 v11, 0xc00000

    .line 45
    .line 46
    const/16 v12, 0x72

    .line 47
    .line 48
    iget-object v0, p0, Lxh/B;->a:LO0/i;

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    iget-wide v2, p0, Lxh/B;->b:J

    .line 52
    .line 53
    iget-wide v4, p0, Lxh/B;->c:J

    .line 54
    .line 55
    const/4 v6, 0x0

    .line 56
    const/4 v7, 0x0

    .line 57
    const/4 v8, 0x0

    .line 58
    invoke-static/range {v0 .. v12}, Lw0/m5;->a(LO0/i;LV0/f0;JJFFLK/M;Loi/p;Lz0/n;II)V

    .line 59
    .line 60
    .line 61
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0
.end method
