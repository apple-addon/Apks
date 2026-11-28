.class public final synthetic LX2/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Loi/a;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LX2/B;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LX2/B;->b:Ljava/lang/String;

    iput-object p4, p0, LX2/B;->e:Ljava/lang/Object;

    iput p1, p0, LX2/B;->c:I

    iput-object p5, p0, LX2/B;->f:Ljava/lang/Object;

    iput-object p6, p0, LX2/B;->g:Ljava/lang/Object;

    iput p2, p0, LX2/B;->d:I

    return-void
.end method

.method public synthetic constructor <init>(LX2/E;Ljava/lang/String;LX2/s;ILX2/f;I)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LX2/B;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LX2/B;->e:Ljava/lang/Object;

    iput-object p2, p0, LX2/B;->b:Ljava/lang/String;

    iput-object p3, p0, LX2/B;->f:Ljava/lang/Object;

    iput p4, p0, LX2/B;->c:I

    iput-object p5, p0, LX2/B;->g:Ljava/lang/Object;

    iput p6, p0, LX2/B;->d:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, LX2/B;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v7, p1

    .line 7
    check-cast v7, Lz0/n;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget p1, p0, LX2/B;->d:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    iget-object p1, p0, LX2/B;->e:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v4, p1

    .line 25
    check-cast v4, Ljava/util/ArrayList;

    .line 26
    .line 27
    iget-object p1, p0, LX2/B;->f:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v5, p1

    .line 30
    check-cast v5, Ljava/util/List;

    .line 31
    .line 32
    iget-object p1, p0, LX2/B;->g:Ljava/lang/Object;

    .line 33
    .line 34
    move-object v6, p1

    .line 35
    check-cast v6, Loi/a;

    .line 36
    .line 37
    iget-object v3, p0, LX2/B;->b:Ljava/lang/String;

    .line 38
    .line 39
    iget v1, p0, LX2/B;->c:I

    .line 40
    .line 41
    invoke-static/range {v1 .. v7}, Lwa/N0;->a(IILjava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Loi/a;Lz0/n;)V

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_0
    move-object v5, p1

    .line 48
    check-cast v5, Lz0/n;

    .line 49
    .line 50
    check-cast p2, Ljava/lang/Integer;

    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    iget p1, p0, LX2/B;->d:I

    .line 56
    .line 57
    or-int/lit8 p1, p1, 0x1

    .line 58
    .line 59
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    iget-object p1, p0, LX2/B;->e:Ljava/lang/Object;

    .line 64
    .line 65
    move-object v0, p1

    .line 66
    check-cast v0, LX2/E;

    .line 67
    .line 68
    iget v3, p0, LX2/B;->c:I

    .line 69
    .line 70
    iget-object p1, p0, LX2/B;->g:Ljava/lang/Object;

    .line 71
    .line 72
    move-object v4, p1

    .line 73
    check-cast v4, LX2/f;

    .line 74
    .line 75
    iget-object v1, p0, LX2/B;->b:Ljava/lang/String;

    .line 76
    .line 77
    iget-object p0, p0, LX2/B;->f:Ljava/lang/Object;

    .line 78
    .line 79
    move-object v2, p0

    .line 80
    check-cast v2, LX2/s;

    .line 81
    .line 82
    invoke-static/range {v0 .. v6}, LX2/D;->b(LX2/E;Ljava/lang/String;LX2/s;ILX2/f;Lz0/n;I)V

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
