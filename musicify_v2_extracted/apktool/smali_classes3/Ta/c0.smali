.class public final synthetic LTa/c0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LTa/q;LTa/m;I)V
    .locals 0

    .line 1
    const/4 p3, 0x0

    iput p3, p0, LTa/c0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTa/c0;->b:Ljava/lang/Object;

    iput-object p2, p0, LTa/c0;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/C;LX/N;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LTa/c0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTa/c0;->b:Ljava/lang/Object;

    iput-object p2, p0, LTa/c0;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LTa/c0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Float;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    check-cast p2, Ljava/lang/Float;

    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget-object p2, p0, LTa/c0;->b:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p2, Lkotlin/jvm/internal/C;

    .line 20
    .line 21
    iget v0, p2, Lkotlin/jvm/internal/C;->a:F

    .line 22
    .line 23
    sub-float/2addr p1, v0

    .line 24
    iget-object p0, p0, LTa/c0;->c:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p0, LX/N;

    .line 27
    .line 28
    iget-object p0, p0, LX/N;->a:LO/O0;

    .line 29
    .line 30
    invoke-interface {p0, p1}, LO/O0;->c(F)F

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    iget p1, p2, Lkotlin/jvm/internal/C;->a:F

    .line 35
    .line 36
    add-float/2addr p1, p0

    .line 37
    iput p1, p2, Lkotlin/jvm/internal/C;->a:F

    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0

    .line 42
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 43
    .line 44
    check-cast p2, Ljava/lang/Integer;

    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    const/4 p2, 0x1

    .line 50
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    iget-object v0, p0, LTa/c0;->b:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, LTa/q;

    .line 57
    .line 58
    iget-object p0, p0, LTa/c0;->c:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast p0, LTa/m;

    .line 61
    .line 62
    invoke-static {v0, p0, p1, p2}, LTa/j0;->b(LTa/q;LTa/m;Lz0/n;I)V

    .line 63
    .line 64
    .line 65
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
