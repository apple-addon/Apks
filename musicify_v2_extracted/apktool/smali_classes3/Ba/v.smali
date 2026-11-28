.class public final synthetic LBa/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LO0/i;

.field public final synthetic c:Loi/a;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LBa/C;LO0/i;LS/R0;Lb1/d;Loi/a;I)V
    .locals 0

    .line 1
    const/4 p6, 0x0

    iput p6, p0, LBa/v;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBa/v;->d:Ljava/lang/Object;

    iput-object p2, p0, LBa/v;->b:LO0/i;

    iput-object p3, p0, LBa/v;->e:Ljava/lang/Object;

    iput-object p4, p0, LBa/v;->f:Ljava/lang/Object;

    iput-object p5, p0, LBa/v;->c:Loi/a;

    return-void
.end method

.method public synthetic constructor <init>(LO0/i;LSb/z5;Ljava/lang/String;Ljava/lang/String;Loi/a;I)V
    .locals 0

    .line 2
    const/4 p6, 0x1

    iput p6, p0, LBa/v;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBa/v;->b:LO0/i;

    iput-object p2, p0, LBa/v;->d:Ljava/lang/Object;

    iput-object p3, p0, LBa/v;->e:Ljava/lang/Object;

    iput-object p4, p0, LBa/v;->f:Ljava/lang/Object;

    iput-object p5, p0, LBa/v;->c:Loi/a;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, LBa/v;->a:I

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
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    const/16 p1, 0x31

    .line 15
    .line 16
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 17
    .line 18
    .line 19
    move-result v7

    .line 20
    iget-object p1, p0, LBa/v;->e:Ljava/lang/Object;

    .line 21
    .line 22
    move-object v3, p1

    .line 23
    check-cast v3, Ljava/lang/String;

    .line 24
    .line 25
    iget-object p1, p0, LBa/v;->f:Ljava/lang/Object;

    .line 26
    .line 27
    move-object v4, p1

    .line 28
    check-cast v4, Ljava/lang/String;

    .line 29
    .line 30
    iget-object v5, p0, LBa/v;->c:Loi/a;

    .line 31
    .line 32
    iget-object v1, p0, LBa/v;->b:LO0/i;

    .line 33
    .line 34
    iget-object p0, p0, LBa/v;->d:Ljava/lang/Object;

    .line 35
    .line 36
    move-object v2, p0

    .line 37
    check-cast v2, LSb/z5;

    .line 38
    .line 39
    invoke-static/range {v1 .. v7}, LSb/g6;->a(LO0/i;LSb/z5;Ljava/lang/String;Ljava/lang/String;Loi/a;Lz0/n;I)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_0
    move-object v5, p1

    .line 46
    check-cast v5, Lz0/n;

    .line 47
    .line 48
    check-cast p2, Ljava/lang/Integer;

    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    const/16 p1, 0x6001

    .line 54
    .line 55
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    iget-object p1, p0, LBa/v;->f:Ljava/lang/Object;

    .line 60
    .line 61
    move-object v3, p1

    .line 62
    check-cast v3, Lb1/d;

    .line 63
    .line 64
    iget-object v4, p0, LBa/v;->c:Loi/a;

    .line 65
    .line 66
    iget-object p1, p0, LBa/v;->d:Ljava/lang/Object;

    .line 67
    .line 68
    move-object v0, p1

    .line 69
    check-cast v0, LBa/C;

    .line 70
    .line 71
    iget-object v1, p0, LBa/v;->b:LO0/i;

    .line 72
    .line 73
    iget-object p0, p0, LBa/v;->e:Ljava/lang/Object;

    .line 74
    .line 75
    move-object v2, p0

    .line 76
    check-cast v2, LS/R0;

    .line 77
    .line 78
    invoke-virtual/range {v0 .. v6}, LBa/C;->c(LO0/i;LS/R0;Lb1/d;Loi/a;Lz0/n;I)V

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
        :pswitch_0
    .end packed-switch
.end method
