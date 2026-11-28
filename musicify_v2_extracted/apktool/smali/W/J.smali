.class public final synthetic LW/J;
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


# direct methods
.method public synthetic constructor <init>(LW/L;Ljava/lang/Object;ILjava/lang/Object;I)V
    .locals 0

    .line 1
    const/4 p5, 0x0

    iput p5, p0, LW/J;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LW/J;->c:Ljava/lang/Object;

    iput-object p2, p0, LW/J;->d:Ljava/lang/Object;

    iput p3, p0, LW/J;->b:I

    iput-object p4, p0, LW/J;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;Lz0/W;Loi/l;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LW/J;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LW/J;->c:Ljava/lang/Object;

    iput-object p2, p0, LW/J;->d:Ljava/lang/Object;

    iput-object p3, p0, LW/J;->e:Ljava/lang/Object;

    iput p4, p0, LW/J;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LW/J;->a:I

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
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v6

    .line 15
    iget-object p1, p0, LW/J;->c:Ljava/lang/Object;

    .line 16
    .line 17
    move-object v1, p1

    .line 18
    check-cast v1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 19
    .line 20
    iget-object p1, p0, LW/J;->d:Ljava/lang/Object;

    .line 21
    .line 22
    move-object v2, p1

    .line 23
    check-cast v2, Lz0/W;

    .line 24
    .line 25
    iget-object p1, p0, LW/J;->e:Ljava/lang/Object;

    .line 26
    .line 27
    move-object v3, p1

    .line 28
    check-cast v3, Loi/l;

    .line 29
    .line 30
    iget v4, p0, LW/J;->b:I

    .line 31
    .line 32
    invoke-static/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->j(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;Lz0/W;Loi/l;ILz0/n;I)Lkotlin/Unit;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :pswitch_0
    move-object v4, p1

    .line 38
    check-cast v4, Lz0/n;

    .line 39
    .line 40
    check-cast p2, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x1

    .line 46
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    iget-object p1, p0, LW/J;->c:Ljava/lang/Object;

    .line 51
    .line 52
    move-object v0, p1

    .line 53
    check-cast v0, LW/L;

    .line 54
    .line 55
    iget v2, p0, LW/J;->b:I

    .line 56
    .line 57
    iget-object v3, p0, LW/J;->e:Ljava/lang/Object;

    .line 58
    .line 59
    iget-object v1, p0, LW/J;->d:Ljava/lang/Object;

    .line 60
    .line 61
    invoke-static/range {v0 .. v5}, LW/K;->b(LW/L;Ljava/lang/Object;ILjava/lang/Object;Lz0/n;I)V

    .line 62
    .line 63
    .line 64
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
