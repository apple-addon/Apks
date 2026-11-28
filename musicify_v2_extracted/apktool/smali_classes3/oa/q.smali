.class public final synthetic Loa/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Loi/p;

.field public final synthetic c:Ljava/io/Serializable;

.field public final synthetic d:Ljava/io/Serializable;


# direct methods
.method public synthetic constructor <init>(Loi/p;Ljava/io/Serializable;Ljava/io/Serializable;I)V
    .locals 0

    .line 1
    iput p4, p0, Loa/q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Loa/q;->b:Loi/p;

    .line 4
    .line 5
    iput-object p2, p0, Loa/q;->c:Ljava/io/Serializable;

    .line 6
    .line 7
    iput-object p3, p0, Loa/q;->d:Ljava/io/Serializable;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Loa/q;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Loa/q;->b:Loi/p;

    .line 7
    .line 8
    iget-object v1, p0, Loa/q;->c:Ljava/io/Serializable;

    .line 9
    .line 10
    check-cast v1, Ljava/lang/String;

    .line 11
    .line 12
    iget-object p0, p0, Loa/q;->d:Ljava/io/Serializable;

    .line 13
    .line 14
    check-cast p0, Ljava/lang/String;

    .line 15
    .line 16
    invoke-interface {v0, v1, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_0
    iget-object v0, p0, Loa/q;->d:Ljava/io/Serializable;

    .line 23
    .line 24
    check-cast v0, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->getDisplayStyle()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v1, "expanded"

    .line 31
    .line 32
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object v1, p0, Loa/q;->b:Loi/p;

    .line 41
    .line 42
    iget-object p0, p0, Loa/q;->c:Ljava/io/Serializable;

    .line 43
    .line 44
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    invoke-interface {v1, p0, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
