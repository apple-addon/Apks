.class public final Lla/j1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lla/U0;

.field public final synthetic b:Lz1/c;

.field public final synthetic c:Z


# direct methods
.method public constructor <init>(Lla/U0;Lz1/c;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/j1;->a:Lla/U0;

    .line 5
    .line 6
    iput-object p2, p0, Lla/j1;->b:Lz1/c;

    .line 7
    .line 8
    iput-boolean p3, p0, Lla/j1;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    move-object v5, p2

    .line 4
    check-cast v5, Lz0/n;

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
    const-string p3, "$this$item"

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
    invoke-interface {v5}, Lz0/n;->j()Z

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
    invoke-interface {v5}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_3

    .line 34
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 35
    const-wide/16 p2, 0x0

    .line 36
    .line 37
    invoke-static {p2, p3, v5, p1}, LRb/a;->g(JLz0/n;I)J

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    iget-boolean p1, p0, Lla/j1;->c:Z

    .line 42
    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    sget p1, Lla/n1;->h:F

    .line 46
    .line 47
    :goto_1
    move v4, p1

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    sget p1, Lac/c;->a:F

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :goto_2
    iget-object v0, p0, Lla/j1;->a:Lla/U0;

    .line 53
    .line 54
    iget-object v1, p0, Lla/j1;->b:Lz1/c;

    .line 55
    .line 56
    const/4 v6, 0x0

    .line 57
    invoke-static/range {v0 .. v6}, Lla/n1;->b(Lla/U0;Lz1/c;JFLz0/n;I)V

    .line 58
    .line 59
    .line 60
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0
.end method
