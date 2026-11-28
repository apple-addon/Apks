.class public final Lw0/I3;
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
.field public final synthetic a:I

.field public final synthetic b:LH0/h;

.field public final synthetic c:LH0/h;

.field public final synthetic d:LH0/h;

.field public final synthetic e:LH0/h;

.field public final synthetic f:Lx0/i0;

.field public final synthetic g:LH0/h;


# direct methods
.method public constructor <init>(ILH0/h;LH0/h;LH0/h;LH0/h;Lx0/i0;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lw0/I3;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lw0/I3;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/I3;->c:LH0/h;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/I3;->d:LH0/h;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/I3;->e:LH0/h;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/I3;->f:Lx0/i0;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/I3;->g:LH0/h;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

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
    invoke-interface {v7, p1, p2}, Lz0/n;->s(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object v2, p0, Lw0/I3;->c:LH0/h;

    .line 27
    .line 28
    iget-object v4, p0, Lw0/I3;->e:LH0/h;

    .line 29
    .line 30
    iget-object v5, p0, Lw0/I3;->f:Lx0/i0;

    .line 31
    .line 32
    iget v0, p0, Lw0/I3;->a:I

    .line 33
    .line 34
    iget-object v1, p0, Lw0/I3;->b:LH0/h;

    .line 35
    .line 36
    iget-object v3, p0, Lw0/I3;->d:LH0/h;

    .line 37
    .line 38
    iget-object v6, p0, Lw0/I3;->g:LH0/h;

    .line 39
    .line 40
    const/4 v8, 0x0

    .line 41
    invoke-static/range {v0 .. v8}, Lw0/P3;->b(ILH0/h;LH0/h;LH0/h;LH0/h;LS/t1;LH0/h;Lz0/n;I)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    invoke-interface {v7}, Lz0/n;->I()V

    .line 46
    .line 47
    .line 48
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0
.end method
