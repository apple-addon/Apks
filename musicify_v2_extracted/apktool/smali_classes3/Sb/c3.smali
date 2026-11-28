.class public final LSb/c3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lw0/M4;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LQ/k;


# direct methods
.method public constructor <init>(LQ/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/c3;->a:LQ/k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lw0/M4;

    .line 2
    .line 3
    move-object v7, p2

    .line 4
    check-cast v7, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "it"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v7}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    sget-object v0, Lw0/y4;->a:Lw0/y4;

    .line 35
    .line 36
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 37
    .line 38
    const/4 p2, 0x1

    .line 39
    int-to-float p3, p2

    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-static {p1, v1, p3, p2}, LS/D0;->c(LO0/i;FFI)LO0/i;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const/16 p1, 0xe

    .line 46
    .line 47
    int-to-float p1, p1

    .line 48
    invoke-static {p1, p1}, LEi/k0;->b(FF)J

    .line 49
    .line 50
    .line 51
    move-result-wide v5

    .line 52
    const v8, 0x36036

    .line 53
    .line 54
    .line 55
    const/16 v9, 0xc

    .line 56
    .line 57
    iget-object v1, p0, LSb/c3;->a:LQ/k;

    .line 58
    .line 59
    const/4 v3, 0x0

    .line 60
    const/4 v4, 0x0

    .line 61
    invoke-virtual/range {v0 .. v9}, Lw0/y4;->a(LQ/k;LO0/i;Lw0/r4;ZJLz0/n;II)V

    .line 62
    .line 63
    .line 64
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0
.end method
