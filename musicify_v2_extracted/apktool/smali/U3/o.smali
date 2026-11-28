.class public final synthetic LU3/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LU3/o;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    iget p0, p0, LU3/o;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LW/J0;

    .line 7
    .line 8
    check-cast p2, LW/J0;

    .line 9
    .line 10
    iget p0, p2, LW/J0;->a:I

    .line 11
    .line 12
    iget p1, p1, LW/J0;->a:I

    .line 13
    .line 14
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->h(II)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0

    .line 19
    :pswitch_0
    check-cast p1, LU3/n$h;

    .line 20
    .line 21
    check-cast p2, LU3/n$h;

    .line 22
    .line 23
    invoke-static {p1, p2}, LU3/n$h;->g(LU3/n$h;LU3/n$h;)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
