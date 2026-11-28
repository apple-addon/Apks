.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Loi/p;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LO0/i;Loi/p;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->d:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->e:Ljava/lang/Object;

    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->f:Loi/p;

    iput p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->b:I

    return-void
.end method

.method public synthetic constructor <init>(Loi/a;LV0/f0;Lw0/H1;LH0/h;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->d:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->e:Ljava/lang/Object;

    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->f:Loi/p;

    iput p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->a:I

    .line 2
    .line 3
    move-object v5, p1

    .line 4
    check-cast v5, Lz0/n;

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    packed-switch v0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->b:I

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
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->e:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v3, p1

    .line 25
    check-cast v3, Lw0/H1;

    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->f:Loi/p;

    .line 28
    .line 29
    move-object v4, p1

    .line 30
    check-cast v4, LH0/h;

    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->c:Ljava/lang/Object;

    .line 33
    .line 34
    move-object v1, p1

    .line 35
    check-cast v1, Loi/a;

    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->d:Ljava/lang/Object;

    .line 38
    .line 39
    move-object v2, p0

    .line 40
    check-cast v2, LV0/f0;

    .line 41
    .line 42
    invoke-static/range {v1 .. v6}, Lw0/N1;->d(Loi/a;LV0/f0;Lw0/H1;LH0/h;Lz0/n;I)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->c:Ljava/lang/Object;

    .line 53
    .line 54
    move-object v0, p1

    .line 55
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion;

    .line 56
    .line 57
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->d:Ljava/lang/Object;

    .line 58
    .line 59
    move-object v1, p1

    .line 60
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;

    .line 61
    .line 62
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->e:Ljava/lang/Object;

    .line 63
    .line 64
    move-object v2, p1

    .line 65
    check-cast v2, LO0/i;

    .line 66
    .line 67
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->f:Loi/p;

    .line 68
    .line 69
    iget v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/M;->b:I

    .line 70
    .line 71
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion;->a(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$Companion;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;LO0/i;Loi/p;ILz0/n;I)Lkotlin/Unit;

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
