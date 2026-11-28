.class public final Lcb/L$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcb/L;->e(ZZZZZLjava/util/List;Loi/a;Loi/a;Loi/a;Loi/l;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Lab/a$a;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lab/a$a;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lab/a$a;ZZLoi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/L$b;->a:Lab/a$a;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcb/L$b;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lcb/L$b;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lcb/L$b;->d:Loi/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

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
    invoke-interface {v4}, Lz0/n;->j()Z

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
    invoke-interface {v4}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    iget-boolean p1, p0, Lcb/L$b;->c:Z

    .line 35
    .line 36
    xor-int/lit8 v2, p1, 0x1

    .line 37
    .line 38
    const p1, -0x51f8d3b

    .line 39
    .line 40
    .line 41
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcb/L$b;->d:Loi/l;

    .line 45
    .line 46
    invoke-interface {v4, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    iget-object v0, p0, Lcb/L$b;->a:Lab/a$a;

    .line 51
    .line 52
    invoke-interface {v4, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p3

    .line 56
    or-int/2addr p2, p3

    .line 57
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    if-nez p2, :cond_2

    .line 62
    .line 63
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 64
    .line 65
    if-ne p3, p2, :cond_3

    .line 66
    .line 67
    :cond_2
    new-instance p3, LSa/Y;

    .line 68
    .line 69
    const/4 p2, 0x1

    .line 70
    invoke-direct {p3, p1, v0, p2}, LSa/Y;-><init>(Lai/f;Ljava/lang/Object;I)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v4, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_3
    move-object v3, p3

    .line 77
    check-cast v3, Loi/a;

    .line 78
    .line 79
    invoke-interface {v4}, Lz0/n;->J()V

    .line 80
    .line 81
    .line 82
    iget-boolean v1, p0, Lcb/L$b;->b:Z

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    invoke-static/range {v0 .. v5}, Lcb/L;->a(Lab/a$a;ZZLoi/a;Lz0/n;I)V

    .line 86
    .line 87
    .line 88
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0
.end method
