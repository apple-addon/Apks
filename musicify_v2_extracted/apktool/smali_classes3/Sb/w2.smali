.class public final synthetic LSb/w2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Loi/l;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/io/Serializable;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Ljava/io/Serializable;Loi/l;I)V
    .locals 0

    .line 1
    const/4 p4, 0x0

    iput p4, p0, LSb/w2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSb/w2;->c:Ljava/lang/Object;

    iput-object p2, p0, LSb/w2;->d:Ljava/io/Serializable;

    iput-object p3, p0, LSb/w2;->b:Loi/l;

    return-void
.end method

.method public synthetic constructor <init>(Loi/l;Lj8/C;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;I)V
    .locals 0

    .line 2
    const/4 p4, 0x1

    iput p4, p0, LSb/w2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSb/w2;->b:Loi/l;

    iput-object p2, p0, LSb/w2;->c:Ljava/lang/Object;

    iput-object p3, p0, LSb/w2;->d:Ljava/io/Serializable;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LSb/w2;->a:I

    .line 2
    .line 3
    check-cast p1, Lz0/n;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-object v0, p0, LSb/w2;->d:Ljava/io/Serializable;

    .line 19
    .line 20
    check-cast v0, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 21
    .line 22
    iget-object v1, p0, LSb/w2;->b:Loi/l;

    .line 23
    .line 24
    iget-object p0, p0, LSb/w2;->c:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p0, Lj8/C;

    .line 27
    .line 28
    invoke-static {v1, p0, v0, p1, p2}, Lk8/i1;->c(Loi/l;Lj8/C;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    const/4 p2, 0x1

    .line 35
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    iget-object v0, p0, LSb/w2;->d:Ljava/io/Serializable;

    .line 40
    .line 41
    iget-object v1, p0, LSb/w2;->b:Loi/l;

    .line 42
    .line 43
    iget-object p0, p0, LSb/w2;->c:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, Ljava/util/List;

    .line 46
    .line 47
    invoke-static {p0, v0, v1, p1, p2}, LSb/x2;->a(Ljava/util/List;Ljava/io/Serializable;Loi/l;Lz0/n;I)V

    .line 48
    .line 49
    .line 50
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
