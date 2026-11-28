.class public final synthetic LBa/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 1
    iput p6, p0, LBa/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBa/d;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LBa/d;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LBa/d;->d:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, LBa/d;->e:Ljava/lang/Object;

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
    .locals 8

    .line 1
    iget v0, p0, LBa/d;->a:I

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
    const/16 p1, 0x181

    .line 15
    .line 16
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 17
    .line 18
    .line 19
    move-result v7

    .line 20
    iget-object p1, p0, LBa/d;->c:Ljava/lang/Object;

    .line 21
    .line 22
    move-object v2, p1

    .line 23
    check-cast v2, Lmh/w;

    .line 24
    .line 25
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 26
    .line 27
    iget-object p1, p0, LBa/d;->b:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v1, p1

    .line 30
    check-cast v1, Lk7/g;

    .line 31
    .line 32
    iget-object p1, p0, LBa/d;->d:Ljava/lang/Object;

    .line 33
    .line 34
    move-object v3, p1

    .line 35
    check-cast v3, LN8/d;

    .line 36
    .line 37
    iget-object p0, p0, LBa/d;->e:Ljava/lang/Object;

    .line 38
    .line 39
    move-object v4, p0

    .line 40
    check-cast v4, Loi/a;

    .line 41
    .line 42
    invoke-static/range {v1 .. v7}, Lk7/b;->a(Lk7/g;Lmh/w;LN8/d;Loi/a;LO0/i;Lz0/n;I)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_0
    move-object v4, p1

    .line 49
    check-cast v4, Lz0/n;

    .line 50
    .line 51
    check-cast p2, Ljava/lang/Integer;

    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    const/16 p1, 0xc07

    .line 57
    .line 58
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    iget-object p1, p0, LBa/d;->e:Ljava/lang/Object;

    .line 63
    .line 64
    move-object v3, p1

    .line 65
    check-cast v3, Ljava/util/ArrayList;

    .line 66
    .line 67
    iget-object p1, p0, LBa/d;->b:Ljava/lang/Object;

    .line 68
    .line 69
    move-object v0, p1

    .line 70
    check-cast v0, LBa/C;

    .line 71
    .line 72
    iget-object p1, p0, LBa/d;->c:Ljava/lang/Object;

    .line 73
    .line 74
    move-object v1, p1

    .line 75
    check-cast v1, Lz0/t0;

    .line 76
    .line 77
    iget-object p0, p0, LBa/d;->d:Ljava/lang/Object;

    .line 78
    .line 79
    move-object v2, p0

    .line 80
    check-cast v2, LBa/l0;

    .line 81
    .line 82
    invoke-virtual/range {v0 .. v5}, LBa/C;->h(Lz0/t0;LBa/l0;Ljava/util/ArrayList;Lz0/n;I)V

    .line 83
    .line 84
    .line 85
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0

    .line 88
    nop

    .line 89
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
