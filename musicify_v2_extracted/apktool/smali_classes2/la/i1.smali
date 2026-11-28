.class public final Lla/i1;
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

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:F


# direct methods
.method public constructor <init>(Lla/U0;ZZF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/i1;->a:Lla/U0;

    .line 5
    .line 6
    iput-boolean p2, p0, Lla/i1;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lla/i1;->c:Z

    .line 9
    .line 10
    iput p4, p0, Lla/i1;->d:F

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LU/d;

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
    move-result p3

    .line 11
    const-string v0, "$this$item"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 p1, p3, 0x11

    .line 17
    .line 18
    const/16 p3, 0x10

    .line 19
    .line 20
    if-ne p1, p3, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_1
    :goto_0
    iget-object p1, p0, Lla/i1;->a:Lla/U0;

    .line 34
    .line 35
    iget-object p1, p1, Lla/U0;->b:Ljava/lang/String;

    .line 36
    .line 37
    iget-boolean p3, p0, Lla/i1;->c:Z

    .line 38
    .line 39
    iget v0, p0, Lla/i1;->d:F

    .line 40
    .line 41
    if-eqz p3, :cond_2

    .line 42
    .line 43
    sget p3, Lla/n1;->g:F

    .line 44
    .line 45
    sub-float/2addr v0, p3

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    sget p3, Lla/n1;->f:F

    .line 48
    .line 49
    add-float/2addr v0, p3

    .line 50
    :goto_1
    iget-boolean p0, p0, Lla/i1;->b:Z

    .line 51
    .line 52
    const/4 p3, 0x0

    .line 53
    invoke-static {p1, p0, v0, p2, p3}, Lla/n1;->e(Ljava/lang/String;ZFLz0/n;I)V

    .line 54
    .line 55
    .line 56
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0
.end method
