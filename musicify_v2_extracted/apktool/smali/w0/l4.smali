.class public final synthetic Lw0/l4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lx0/i;

.field public final synthetic b:Lkotlin/jvm/internal/C;


# direct methods
.method public synthetic constructor <init>(Lx0/i;Lkotlin/jvm/internal/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/l4;->a:Lx0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/l4;->b:Lkotlin/jvm/internal/C;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Float;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    check-cast p2, Ljava/lang/Float;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    iget-object v0, p0, Lw0/l4;->a:Lx0/i;

    .line 14
    .line 15
    invoke-interface {v0, p1, p2}, Lx0/i;->a(FF)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lw0/l4;->b:Lkotlin/jvm/internal/C;

    .line 19
    .line 20
    iput p1, p0, Lkotlin/jvm/internal/C;->a:F

    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0
.end method
