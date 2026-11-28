.class public final Lpc/g;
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
.field public final synthetic a:Z

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LH0/h;


# direct methods
.method public constructor <init>(ZLjava/lang/String;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lpc/g;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lpc/g;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lpc/g;->c:LH0/h;

    .line 9
    .line 10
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
    const p1, 0x2213f71d

    .line 16
    .line 17
    .line 18
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 19
    .line 20
    .line 21
    iget-boolean p1, p0, Lpc/g;->a:Z

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lpc/g;->b:Ljava/lang/String;

    .line 27
    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    const-string p1, " "

    .line 31
    .line 32
    :cond_0
    invoke-static {p1, p2, p3}, Lpc/d0;->a(Ljava/lang/String;Lz0/n;I)V

    .line 33
    .line 34
    .line 35
    :cond_1
    invoke-interface {p2}, Lz0/n;->J()V

    .line 36
    .line 37
    .line 38
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iget-object p0, p0, Lpc/g;->c:LH0/h;

    .line 43
    .line 44
    invoke-virtual {p0, p2, p1}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p0
.end method
