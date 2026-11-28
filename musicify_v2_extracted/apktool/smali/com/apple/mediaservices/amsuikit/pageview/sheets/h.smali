.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lai/f;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Loi/a;Loi/a;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->d:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->e:Lai/f;

    iput p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->b:I

    return-void
.end method

.method public synthetic constructor <init>(Lw0/i6;Lz0/t0;LH0/h;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->d:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->e:Lai/f;

    iput p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz0/n;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Integer;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->b:I

    .line 14
    .line 15
    or-int/lit8 p2, p2, 0x1

    .line 16
    .line 17
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->e:Lai/f;

    .line 22
    .line 23
    check-cast v0, LH0/h;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->c:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, Lw0/i6;

    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->d:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p0, Lz0/t0;

    .line 32
    .line 33
    invoke-static {v1, p0, v0, p1, p2}, Lx0/K;->c(Lw0/i6;Lz0/t0;LH0/h;Lz0/n;I)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_0
    move-object v4, p1

    .line 40
    check-cast v4, Lz0/n;

    .line 41
    .line 42
    check-cast p2, Ljava/lang/Integer;

    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->c:Ljava/lang/Object;

    .line 49
    .line 50
    move-object v0, p1

    .line 51
    check-cast v0, Ljava/lang/String;

    .line 52
    .line 53
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->d:Ljava/lang/Object;

    .line 54
    .line 55
    move-object v1, p1

    .line 56
    check-cast v1, Loi/a;

    .line 57
    .line 58
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->e:Lai/f;

    .line 59
    .line 60
    move-object v2, p1

    .line 61
    check-cast v2, Loi/a;

    .line 62
    .line 63
    iget v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;->b:I

    .line 64
    .line 65
    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ErrorViewKt;->e(Ljava/lang/String;Loi/a;Loi/a;ILz0/n;I)Lkotlin/Unit;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
