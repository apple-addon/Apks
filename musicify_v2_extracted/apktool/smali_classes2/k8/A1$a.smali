.class public final Lk8/A1$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/A1;->a(Lj8/C;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Lj8/C;


# direct methods
.method public constructor <init>(Lj8/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/A1$a;->a:Lj8/C;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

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
    invoke-interface {v6}, Lz0/n;->j()Z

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
    invoke-interface {v6}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    invoke-static {}, Ls0/c;->a()Lb1/d;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const p1, -0x674b47f9

    .line 31
    .line 32
    .line 33
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 34
    .line 35
    .line 36
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 41
    .line 42
    if-ne p1, p2, :cond_2

    .line 43
    .line 44
    new-instance p1, LVb/O;

    .line 45
    .line 46
    const/4 p2, 0x7

    .line 47
    invoke-direct {p1, p2}, LVb/O;-><init>(I)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v6, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    move-object v2, p1

    .line 54
    check-cast v2, Loi/a;

    .line 55
    .line 56
    invoke-interface {v6}, Lz0/n;->J()V

    .line 57
    .line 58
    .line 59
    const/16 v7, 0x6180

    .line 60
    .line 61
    const/16 v8, 0x28

    .line 62
    .line 63
    iget-object v0, p0, Lk8/A1$a;->a:Lj8/C;

    .line 64
    .line 65
    const/4 v3, 0x0

    .line 66
    const/4 v4, 0x1

    .line 67
    const/4 v5, 0x0

    .line 68
    invoke-static/range {v0 .. v8}, Lk8/q1;->a(Lj8/C;Lb1/d;Loi/a;ZZZLz0/n;II)V

    .line 69
    .line 70
    .line 71
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0
.end method
