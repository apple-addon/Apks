.class public final Lw0/d5;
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
.field public final synthetic a:LH0/h;

.field public final synthetic b:LH0/h;

.field public final synthetic c:LH0/h;

.field public final synthetic d:Lz1/X;

.field public final synthetic e:J

.field public final synthetic f:J


# direct methods
.method public constructor <init>(LH0/h;LH0/h;LH0/h;Lz1/X;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/d5;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/d5;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/d5;->c:LH0/h;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/d5;->d:Lz1/X;

    .line 11
    .line 12
    iput-wide p5, p0, Lw0/d5;->e:J

    .line 13
    .line 14
    iput-wide p7, p0, Lw0/d5;->f:J

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v8, p1

    .line 2
    check-cast v8, Lz0/n;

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
    invoke-interface {v8, p1, p2}, Lz0/n;->s(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    const p1, -0xa1260e1

    .line 27
    .line 28
    .line 29
    invoke-interface {v8, p1}, Lz0/n;->P(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lw0/d5;->b:LH0/h;

    .line 33
    .line 34
    iget-object v3, p0, Lw0/d5;->d:Lz1/X;

    .line 35
    .line 36
    iget-wide v4, p0, Lw0/d5;->e:J

    .line 37
    .line 38
    iget-object v1, p0, Lw0/d5;->a:LH0/h;

    .line 39
    .line 40
    iget-object v2, p0, Lw0/d5;->c:LH0/h;

    .line 41
    .line 42
    iget-wide v6, p0, Lw0/d5;->f:J

    .line 43
    .line 44
    const/4 v9, 0x0

    .line 45
    invoke-static/range {v0 .. v9}, Lw0/i5;->a(LH0/h;LH0/h;LH0/h;Lz1/X;JJLz0/n;I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v8}, Lz0/n;->J()V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-interface {v8}, Lz0/n;->I()V

    .line 53
    .line 54
    .line 55
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0
.end method
