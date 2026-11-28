.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/a;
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


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Loi/a;LO0/i;III)V
    .locals 0

    .line 1
    iput p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->f:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->b:Loi/a;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->c:LO0/i;

    .line 8
    .line 9
    iput p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->d:I

    .line 10
    .line 11
    iput p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->e:I

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v6, p1

    .line 7
    check-cast v6, Lz0/n;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v7

    .line 15
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->f:Ljava/lang/Object;

    .line 16
    .line 17
    move-object v1, p1

    .line 18
    check-cast v1, Ljava/lang/String;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->b:Loi/a;

    .line 21
    .line 22
    iget v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->d:I

    .line 23
    .line 24
    iget v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->e:I

    .line 25
    .line 26
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->c:LO0/i;

    .line 27
    .line 28
    invoke-static/range {v1 .. v7}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->i(Ljava/lang/String;Loi/a;LO0/i;IILz0/n;I)Lkotlin/Unit;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :pswitch_0
    move-object v5, p1

    .line 34
    check-cast v5, Lz0/n;

    .line 35
    .line 36
    check-cast p2, Ljava/lang/Integer;

    .line 37
    .line 38
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->f:Ljava/lang/Object;

    .line 43
    .line 44
    move-object v0, p1

    .line 45
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;

    .line 46
    .line 47
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->b:Loi/a;

    .line 48
    .line 49
    iget v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->d:I

    .line 50
    .line 51
    iget v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->e:I

    .line 52
    .line 53
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/a;->c:LO0/i;

    .line 54
    .line 55
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewKt;->h(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Loi/a;LO0/i;IILz0/n;I)Lkotlin/Unit;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
