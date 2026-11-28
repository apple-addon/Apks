.class public final synthetic Lcb/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILV0/y;LO0/i;I)V
    .locals 0

    .line 1
    const/4 p4, 0x2

    iput p4, p0, Lcb/D;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcb/D;->c:I

    iput-object p2, p0, Lcb/D;->d:Ljava/lang/Object;

    iput-object p3, p0, Lcb/D;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/model/SocialProfileStatus;Loi/a;I)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lcb/D;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcb/D;->d:Ljava/lang/Object;

    iput-object p2, p0, Lcb/D;->b:Ljava/lang/Object;

    iput p3, p0, Lcb/D;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Loi/a;LO0/i;I)V
    .locals 1

    .line 3
    const/4 v0, 0x1

    iput v0, p0, Lcb/D;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcb/D;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcb/D;->d:Ljava/lang/Object;

    iput p3, p0, Lcb/D;->c:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcb/D;->a:I

    .line 2
    .line 3
    check-cast p1, Lz0/n;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 p2, 0x7

    .line 14
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-object v0, p0, Lcb/D;->d:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, LV0/y;

    .line 21
    .line 22
    iget-object v1, p0, Lcb/D;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, LO0/i;

    .line 25
    .line 26
    iget p0, p0, Lcb/D;->c:I

    .line 27
    .line 28
    invoke-static {p0, v0, v1, p1, p2}, Lsc/y;->e(ILV0/y;LO0/i;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    iget p2, p0, Lcb/D;->c:I

    .line 38
    .line 39
    or-int/lit8 p2, p2, 0x1

    .line 40
    .line 41
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    iget-object v0, p0, Lcb/D;->b:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Loi/a;

    .line 48
    .line 49
    iget-object p0, p0, Lcb/D;->d:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, LO0/i;

    .line 52
    .line 53
    invoke-static {p2, p0, v0, p1}, Lcb/w0;->c(ILO0/i;Loi/a;Lz0/n;)V

    .line 54
    .line 55
    .line 56
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_1
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 60
    .line 61
    .line 62
    iget p2, p0, Lcb/D;->c:I

    .line 63
    .line 64
    or-int/lit8 p2, p2, 0x1

    .line 65
    .line 66
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    iget-object v0, p0, Lcb/D;->d:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v0, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 73
    .line 74
    iget-object p0, p0, Lcb/D;->b:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p0, Loi/a;

    .line 77
    .line 78
    invoke-static {v0, p0, p1, p2}, Lcb/L;->c(Lcom/apple/android/music/model/SocialProfileStatus;Loi/a;Lz0/n;I)V

    .line 79
    .line 80
    .line 81
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
