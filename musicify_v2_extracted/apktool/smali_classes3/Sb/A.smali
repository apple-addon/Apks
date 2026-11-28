.class public final LSb/A;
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
.field public final synthetic a:Z

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p2, p0, LSb/A;->a:Z

    .line 5
    .line 6
    iput-object p1, p0, LSb/A;->b:Loi/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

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
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v4}, Lz0/n;->j()Z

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
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    const p1, 0x786e8795

    .line 27
    .line 28
    .line 29
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, LSb/A;->b:Loi/a;

    .line 33
    .line 34
    invoke-interface {v4, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-nez p2, :cond_2

    .line 43
    .line 44
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 45
    .line 46
    if-ne v0, p2, :cond_3

    .line 47
    .line 48
    :cond_2
    new-instance v0, LSb/z;

    .line 49
    .line 50
    const/4 p2, 0x0

    .line 51
    invoke-direct {v0, p2, p1}, LSb/z;-><init>(ILoi/a;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {v4, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_3
    move-object v3, v0

    .line 58
    check-cast v3, Loi/a;

    .line 59
    .line 60
    invoke-interface {v4}, Lz0/n;->J()V

    .line 61
    .line 62
    .line 63
    const-wide/16 v1, 0x0

    .line 64
    .line 65
    const/4 v5, 0x0

    .line 66
    iget-boolean v0, p0, LSb/A;->a:Z

    .line 67
    .line 68
    invoke-static/range {v0 .. v5}, LSb/E;->b(ZJLoi/a;Lz0/n;I)V

    .line 69
    .line 70
    .line 71
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0
.end method
