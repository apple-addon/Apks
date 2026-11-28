.class public final Lvc/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/k;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LX2/s;


# direct methods
.method public constructor <init>(LX2/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lvc/a;->a:LX2/s;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lg3/k;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    const-string p3, "$this$Column"

    .line 11
    .line 12
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    const/4 p3, 0x0

    .line 17
    invoke-static {p1, p2, p3}, Lpc/o;->a(FLz0/n;I)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lvc/a;->a:LX2/s;

    .line 21
    .line 22
    invoke-static {p0, p2, p3}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 23
    .line 24
    .line 25
    invoke-static {p1, p2, p3}, Lpc/o;->a(FLz0/n;I)V

    .line 26
    .line 27
    .line 28
    invoke-static {p0, p2, p3}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1, p2, p3}, Lpc/o;->a(FLz0/n;I)V

    .line 32
    .line 33
    .line 34
    invoke-static {p0, p2, p3}, Lg3/D;->a(LX2/s;Lz0/n;I)V

    .line 35
    .line 36
    .line 37
    invoke-static {p1, p2, p3}, Lpc/o;->a(FLz0/n;I)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0
.end method
