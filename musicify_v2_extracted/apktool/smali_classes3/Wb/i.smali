.class public final synthetic LWb/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LO0/i;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 1
    iput p7, p0, LWb/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LWb/i;->b:LO0/i;

    .line 4
    .line 5
    iput-object p2, p0, LWb/i;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LWb/i;->e:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, LWb/i;->f:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p5, p0, LWb/i;->g:Ljava/lang/Object;

    .line 12
    .line 13
    iput p6, p0, LWb/i;->c:I

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, LWb/i;->a:I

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
    iget p1, p0, LWb/i;->c:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v7

    .line 22
    iget-object p1, p0, LWb/i;->f:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v4, p1

    .line 25
    check-cast v4, Ljava/lang/String;

    .line 26
    .line 27
    iget-object p1, p0, LWb/i;->g:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v5, p1

    .line 30
    check-cast v5, Ljava/lang/String;

    .line 31
    .line 32
    iget-object v1, p0, LWb/i;->b:LO0/i;

    .line 33
    .line 34
    iget-object p1, p0, LWb/i;->d:Ljava/lang/Object;

    .line 35
    .line 36
    move-object v2, p1

    .line 37
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    iget-object p0, p0, LWb/i;->e:Ljava/lang/Object;

    .line 40
    .line 41
    move-object v3, p0

    .line 42
    check-cast v3, Lq7/j;

    .line 43
    .line 44
    invoke-static/range {v1 .. v7}, Ly7/O;->a(LO0/i;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/j;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 45
    .line 46
    .line 47
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p0

    .line 50
    :pswitch_0
    move-object v5, p1

    .line 51
    check-cast v5, Lz0/n;

    .line 52
    .line 53
    check-cast p2, Ljava/lang/Integer;

    .line 54
    .line 55
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    iget p1, p0, LWb/i;->c:I

    .line 59
    .line 60
    or-int/lit8 p1, p1, 0x1

    .line 61
    .line 62
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    iget-object p1, p0, LWb/i;->f:Ljava/lang/Object;

    .line 67
    .line 68
    move-object v3, p1

    .line 69
    check-cast v3, LWb/A;

    .line 70
    .line 71
    iget-object p1, p0, LWb/i;->g:Ljava/lang/Object;

    .line 72
    .line 73
    move-object v4, p1

    .line 74
    check-cast v4, Loi/l;

    .line 75
    .line 76
    iget-object v0, p0, LWb/i;->b:LO0/i;

    .line 77
    .line 78
    iget-object p1, p0, LWb/i;->d:Ljava/lang/Object;

    .line 79
    .line 80
    move-object v1, p1

    .line 81
    check-cast v1, Ljava/util/List;

    .line 82
    .line 83
    iget-object p0, p0, LWb/i;->e:Ljava/lang/Object;

    .line 84
    .line 85
    move-object v2, p0

    .line 86
    check-cast v2, Ljava/util/List;

    .line 87
    .line 88
    invoke-static/range {v0 .. v6}, LWb/r;->c(LO0/i;Ljava/util/List;Ljava/util/List;LWb/A;Loi/l;Lz0/n;I)V

    .line 89
    .line 90
    .line 91
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0

    .line 94
    nop

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
