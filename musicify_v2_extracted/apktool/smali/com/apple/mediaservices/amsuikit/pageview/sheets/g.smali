.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Loi/a;

.field public final synthetic c:LO0/i;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;LO0/i;Loi/a;II)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->f:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->g:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->c:LO0/i;

    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->b:Loi/a;

    iput p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->d:I

    iput p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->e:I

    return-void
.end method

.method public synthetic constructor <init>(Loi/a;LO0/i;LS1/H;LH0/h;II)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->b:Loi/a;

    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->c:LO0/i;

    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->f:Ljava/lang/Object;

    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->g:Ljava/lang/Object;

    iput p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->d:I

    iput p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->e:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v5, p1

    .line 7
    check-cast v5, Lz0/n;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->d:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->g:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v4, p1

    .line 25
    check-cast v4, LH0/h;

    .line 26
    .line 27
    iget v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->e:I

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->b:Loi/a;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->c:LO0/i;

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->f:Ljava/lang/Object;

    .line 34
    .line 35
    move-object v3, p0

    .line 36
    check-cast v3, LS1/H;

    .line 37
    .line 38
    invoke-static/range {v1 .. v7}, Lw0/l;->d(Loi/a;LO0/i;LS1/H;LH0/h;Lz0/n;II)V

    .line 39
    .line 40
    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_0
    move-object v6, p1

    .line 45
    check-cast v6, Lz0/n;

    .line 46
    .line 47
    check-cast p2, Ljava/lang/Integer;

    .line 48
    .line 49
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->f:Ljava/lang/Object;

    .line 54
    .line 55
    move-object v0, p1

    .line 56
    check-cast v0, Ljava/lang/String;

    .line 57
    .line 58
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->g:Ljava/lang/Object;

    .line 59
    .line 60
    move-object v1, p1

    .line 61
    check-cast v1, Ljava/lang/String;

    .line 62
    .line 63
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->b:Loi/a;

    .line 64
    .line 65
    iget v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->d:I

    .line 66
    .line 67
    iget v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->e:I

    .line 68
    .line 69
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;->c:LO0/i;

    .line 70
    .line 71
    invoke-static/range {v0 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ErrorViewKt;->b(Ljava/lang/String;Ljava/lang/String;LO0/i;Loi/a;IILz0/n;I)Lkotlin/Unit;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0

    .line 76
    nop

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
