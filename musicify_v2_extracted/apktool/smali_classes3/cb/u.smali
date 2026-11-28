.class public final synthetic Lcb/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LO0/i;

.field public final synthetic c:LH0/h;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lai/f;

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Loi/l;Ljava/lang/String;LO0/i;LH0/h;Lb0/T0;II)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lcb/u;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcb/u;->f:Ljava/lang/Object;

    iput-object p2, p0, Lcb/u;->h:Lai/f;

    iput-object p3, p0, Lcb/u;->g:Ljava/lang/Object;

    iput-object p4, p0, Lcb/u;->b:LO0/i;

    iput-object p5, p0, Lcb/u;->c:LH0/h;

    iput-object p6, p0, Lcb/u;->j:Ljava/lang/Object;

    iput p7, p0, Lcb/u;->d:I

    iput p8, p0, Lcb/u;->e:I

    return-void
.end method

.method public synthetic constructor <init>(Loi/a;LO0/i;LS1/H;LH0/h;LH0/h;LH0/h;II)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lcb/u;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcb/u;->f:Ljava/lang/Object;

    iput-object p2, p0, Lcb/u;->b:LO0/i;

    iput-object p3, p0, Lcb/u;->g:Ljava/lang/Object;

    iput-object p4, p0, Lcb/u;->c:LH0/h;

    iput-object p5, p0, Lcb/u;->h:Lai/f;

    iput-object p6, p0, Lcb/u;->j:Ljava/lang/Object;

    iput p7, p0, Lcb/u;->d:I

    iput p8, p0, Lcb/u;->e:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget v0, p0, Lcb/u;->a:I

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
    iget p1, p0, Lcb/u;->d:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v8

    .line 22
    iget-object p1, p0, Lcb/u;->j:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v6, p1

    .line 25
    check-cast v6, LH0/h;

    .line 26
    .line 27
    iget v9, p0, Lcb/u;->e:I

    .line 28
    .line 29
    iget-object p1, p0, Lcb/u;->f:Ljava/lang/Object;

    .line 30
    .line 31
    move-object v1, p1

    .line 32
    check-cast v1, Loi/a;

    .line 33
    .line 34
    iget-object v2, p0, Lcb/u;->b:LO0/i;

    .line 35
    .line 36
    iget-object p1, p0, Lcb/u;->g:Ljava/lang/Object;

    .line 37
    .line 38
    move-object v3, p1

    .line 39
    check-cast v3, LS1/H;

    .line 40
    .line 41
    iget-object v4, p0, Lcb/u;->c:LH0/h;

    .line 42
    .line 43
    iget-object p0, p0, Lcb/u;->h:Lai/f;

    .line 44
    .line 45
    move-object v5, p0

    .line 46
    check-cast v5, LH0/h;

    .line 47
    .line 48
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/ui/modal/p;->b(Loi/a;LO0/i;LS1/H;LH0/h;LH0/h;LH0/h;Lz0/n;II)V

    .line 49
    .line 50
    .line 51
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0

    .line 54
    :pswitch_0
    move-object v6, p1

    .line 55
    check-cast v6, Lz0/n;

    .line 56
    .line 57
    check-cast p2, Ljava/lang/Integer;

    .line 58
    .line 59
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    iget p1, p0, Lcb/u;->d:I

    .line 63
    .line 64
    or-int/lit8 p1, p1, 0x1

    .line 65
    .line 66
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    iget-object p1, p0, Lcb/u;->j:Ljava/lang/Object;

    .line 71
    .line 72
    move-object v5, p1

    .line 73
    check-cast v5, Lb0/T0;

    .line 74
    .line 75
    iget v8, p0, Lcb/u;->e:I

    .line 76
    .line 77
    iget-object p1, p0, Lcb/u;->f:Ljava/lang/Object;

    .line 78
    .line 79
    move-object v0, p1

    .line 80
    check-cast v0, Ljava/lang/String;

    .line 81
    .line 82
    iget-object p1, p0, Lcb/u;->h:Lai/f;

    .line 83
    .line 84
    move-object v1, p1

    .line 85
    check-cast v1, Loi/l;

    .line 86
    .line 87
    iget-object p1, p0, Lcb/u;->g:Ljava/lang/Object;

    .line 88
    .line 89
    move-object v2, p1

    .line 90
    check-cast v2, Ljava/lang/String;

    .line 91
    .line 92
    iget-object v3, p0, Lcb/u;->b:LO0/i;

    .line 93
    .line 94
    iget-object v4, p0, Lcb/u;->c:LH0/h;

    .line 95
    .line 96
    invoke-static/range {v0 .. v8}, Lcb/y;->c(Ljava/lang/String;Loi/l;Ljava/lang/String;LO0/i;LH0/h;Lb0/T0;Lz0/n;II)V

    .line 97
    .line 98
    .line 99
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0

    .line 102
    nop

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
