.class public final synthetic LO/J0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/C;

.field public final synthetic b:LO/O0;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/C;LO/O0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO/J0;->a:Lkotlin/jvm/internal/C;

    .line 5
    .line 6
    iput-object p2, p0, LO/J0;->b:LO/O0;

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
    iget-object p2, p0, LO/J0;->a:Lkotlin/jvm/internal/C;

    .line 13
    .line 14
    iget v0, p2, Lkotlin/jvm/internal/C;->a:F

    .line 15
    .line 16
    sub-float/2addr p1, v0

    .line 17
    iget-object p0, p0, LO/J0;->b:LO/O0;

    .line 18
    .line 19
    invoke-interface {p0, p1}, LO/O0;->c(F)F

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    add-float/2addr p0, v0

    .line 24
    iput p0, p2, Lkotlin/jvm/internal/C;->a:F

    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
