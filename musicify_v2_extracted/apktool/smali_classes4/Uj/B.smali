.class public final synthetic LUj/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LUj/B;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget p0, p0, LUj/B;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LL0/w;

    .line 7
    .line 8
    check-cast p2, Lz1/a0;

    .line 9
    .line 10
    iget-object p0, p2, Lz1/a0;->a:Ljava/lang/String;

    .line 11
    .line 12
    return-object p0

    .line 13
    :pswitch_0
    check-cast p1, LUj/H;

    .line 14
    .line 15
    check-cast p2, Lei/e$a;

    .line 16
    .line 17
    instance-of p0, p2, LNj/M0;

    .line 18
    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    check-cast p2, LNj/M0;

    .line 22
    .line 23
    iget-object p0, p1, LUj/H;->a:Lei/e;

    .line 24
    .line 25
    invoke-interface {p2, p0}, LNj/M0;->f0(Lei/e;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    iget v0, p1, LUj/H;->d:I

    .line 30
    .line 31
    iget-object v1, p1, LUj/H;->b:[Ljava/lang/Object;

    .line 32
    .line 33
    aput-object p0, v1, v0

    .line 34
    .line 35
    add-int/lit8 p0, v0, 0x1

    .line 36
    .line 37
    iput p0, p1, LUj/H;->d:I

    .line 38
    .line 39
    iget-object p0, p1, LUj/H;->c:[LNj/M0;

    .line 40
    .line 41
    aput-object p2, p0, v0

    .line 42
    .line 43
    :cond_0
    return-object p1

    .line 44
    nop

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
