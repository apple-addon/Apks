.class public final synthetic LSb/d1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LO0/i;

.field public final synthetic c:Loi/a;

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/Object;Ljava/lang/Object;Loi/a;II)V
    .locals 0

    .line 1
    iput p6, p0, LSb/d1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/d1;->b:LO0/i;

    .line 4
    .line 5
    iput-object p2, p0, LSb/d1;->e:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LSb/d1;->f:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, LSb/d1;->c:Loi/a;

    .line 10
    .line 11
    iput p5, p0, LSb/d1;->d:I

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LSb/d1;->a:I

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
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget p1, p0, LSb/d1;->d:I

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
    iget-object p1, p0, LSb/d1;->e:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v2, p1

    .line 25
    check-cast v2, Lmh/w;

    .line 26
    .line 27
    iget-object p1, p0, LSb/d1;->f:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v3, p1

    .line 30
    check-cast v3, Ls7/b;

    .line 31
    .line 32
    iget-object v4, p0, LSb/d1;->c:Loi/a;

    .line 33
    .line 34
    iget-object v1, p0, LSb/d1;->b:LO0/i;

    .line 35
    .line 36
    invoke-static/range {v1 .. v6}, Ls7/u;->d(LO0/i;Lmh/w;Ls7/b;Loi/a;Lz0/n;I)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0

    .line 42
    :pswitch_0
    move-object v4, p1

    .line 43
    check-cast v4, Lz0/n;

    .line 44
    .line 45
    check-cast p2, Ljava/lang/Integer;

    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    iget p1, p0, LSb/d1;->d:I

    .line 51
    .line 52
    or-int/lit8 p1, p1, 0x1

    .line 53
    .line 54
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    iget-object p1, p0, LSb/d1;->f:Ljava/lang/Object;

    .line 59
    .line 60
    move-object v2, p1

    .line 61
    check-cast v2, Ljava/lang/String;

    .line 62
    .line 63
    iget-object v3, p0, LSb/d1;->c:Loi/a;

    .line 64
    .line 65
    iget-object v0, p0, LSb/d1;->b:LO0/i;

    .line 66
    .line 67
    iget-object p0, p0, LSb/d1;->e:Ljava/lang/Object;

    .line 68
    .line 69
    move-object v1, p0

    .line 70
    check-cast v1, Ljava/lang/String;

    .line 71
    .line 72
    invoke-static/range {v0 .. v5}, LSb/f1;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;Loi/a;Lz0/n;I)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0

    .line 78
    nop

    .line 79
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
