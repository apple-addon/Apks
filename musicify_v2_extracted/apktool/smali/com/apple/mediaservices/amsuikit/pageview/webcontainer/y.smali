.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;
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
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Lai/f;II)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;->e:Lai/f;

    .line 8
    .line 9
    iput p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;->b:I

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;->a:I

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
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 11
    .line 12
    .line 13
    iget p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;->b:I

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
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;->c:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Le0/g;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;->d:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, Li0/h;

    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;->e:Lai/f;

    .line 30
    .line 31
    check-cast p0, Loi/a;

    .line 32
    .line 33
    invoke-static {v0, v1, p0, p1, p2}, Lg0/o;->c(Le0/g;Li0/h;Loi/a;Lz0/n;I)V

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
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;->c:Ljava/lang/Object;

    .line 49
    .line 50
    move-object v0, p1

    .line 51
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 52
    .line 53
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;->d:Ljava/lang/Object;

    .line 54
    .line 55
    move-object v1, p1

    .line 56
    check-cast v1, Lz0/W;

    .line 57
    .line 58
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;->e:Lai/f;

    .line 59
    .line 60
    move-object v2, p1

    .line 61
    check-cast v2, Loi/l;

    .line 62
    .line 63
    iget v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;->b:I

    .line 64
    .line 65
    invoke-static/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->m(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;Lz0/W;Loi/l;ILz0/n;I)Lkotlin/Unit;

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
