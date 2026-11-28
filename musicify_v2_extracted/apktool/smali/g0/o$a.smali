.class public final Lg0/o$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg0/o;->a(Le0/g;Le0/c;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LV0/y;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Le0/d;


# direct methods
.method public constructor <init>(Le0/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/o$a;->a:Le0/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LV0/y;

    .line 2
    .line 3
    iget-wide v0, p1, LV0/y;->a:J

    .line 4
    .line 5
    check-cast p2, Lz0/n;

    .line 6
    .line 7
    check-cast p3, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    and-int/lit8 p3, p1, 0x6

    .line 14
    .line 15
    if-nez p3, :cond_1

    .line 16
    .line 17
    invoke-interface {p2, v0, v1}, Lz0/n;->f(J)Z

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    if-eqz p3, :cond_0

    .line 22
    .line 23
    const/4 p3, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p3, 0x2

    .line 26
    :goto_0
    or-int/2addr p1, p3

    .line 27
    :cond_1
    and-int/lit8 p3, p1, 0x13

    .line 28
    .line 29
    const/16 v2, 0x12

    .line 30
    .line 31
    if-eq p3, v2, :cond_2

    .line 32
    .line 33
    const/4 p3, 0x1

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    const/4 p3, 0x0

    .line 36
    :goto_1
    and-int/lit8 v2, p1, 0x1

    .line 37
    .line 38
    invoke-interface {p2, v2, p3}, Lz0/n;->s(IZ)Z

    .line 39
    .line 40
    .line 41
    move-result p3

    .line 42
    if-eqz p3, :cond_3

    .line 43
    .line 44
    iget-object p0, p0, Lg0/o$a;->a:Le0/d;

    .line 45
    .line 46
    iget p0, p0, Le0/d;->c:I

    .line 47
    .line 48
    shl-int/lit8 p1, p1, 0x3

    .line 49
    .line 50
    and-int/lit8 p1, p1, 0x70

    .line 51
    .line 52
    invoke-static {p0, v0, v1, p2, p1}, Lg0/o;->b(IJLz0/n;I)V

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_3
    invoke-interface {p2}, Lz0/n;->I()V

    .line 57
    .line 58
    .line 59
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    return-object p0
.end method
