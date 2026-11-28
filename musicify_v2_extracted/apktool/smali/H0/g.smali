.class public final synthetic LH0/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LH0/h;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LH0/h;Ljava/lang/String;Ljava/lang/Boolean;LN/d;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LH0/g;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH0/g;->b:LH0/h;

    iput-object p2, p0, LH0/g;->d:Ljava/lang/Object;

    iput-object p3, p0, LH0/g;->e:Ljava/lang/Object;

    iput-object p4, p0, LH0/g;->f:Ljava/lang/Object;

    iput-object p5, p0, LH0/g;->g:Ljava/lang/Object;

    iput-object p6, p0, LH0/g;->h:Ljava/lang/Object;

    iput p7, p0, LH0/g;->c:I

    return-void
.end method

.method public synthetic constructor <init>(LO0/i;Lv7/F;LH0/h;LH0/h;LH0/h;LH0/h;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LH0/g;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH0/g;->d:Ljava/lang/Object;

    iput-object p2, p0, LH0/g;->e:Ljava/lang/Object;

    iput-object p3, p0, LH0/g;->b:LH0/h;

    iput-object p4, p0, LH0/g;->f:Ljava/lang/Object;

    iput-object p5, p0, LH0/g;->g:Ljava/lang/Object;

    iput-object p6, p0, LH0/g;->h:Ljava/lang/Object;

    iput p7, p0, LH0/g;->c:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, LH0/g;->a:I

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
    iget p1, p0, LH0/g;->c:I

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
    iget-object p1, p0, LH0/g;->e:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v2, p1

    .line 25
    check-cast v2, Lv7/F;

    .line 26
    .line 27
    iget-object v3, p0, LH0/g;->b:LH0/h;

    .line 28
    .line 29
    iget-object p1, p0, LH0/g;->f:Ljava/lang/Object;

    .line 30
    .line 31
    move-object v4, p1

    .line 32
    check-cast v4, LH0/h;

    .line 33
    .line 34
    iget-object p1, p0, LH0/g;->g:Ljava/lang/Object;

    .line 35
    .line 36
    move-object v5, p1

    .line 37
    check-cast v5, LH0/h;

    .line 38
    .line 39
    iget-object p1, p0, LH0/g;->h:Ljava/lang/Object;

    .line 40
    .line 41
    move-object v6, p1

    .line 42
    check-cast v6, LH0/h;

    .line 43
    .line 44
    iget-object p0, p0, LH0/g;->d:Ljava/lang/Object;

    .line 45
    .line 46
    move-object v1, p0

    .line 47
    check-cast v1, LO0/i;

    .line 48
    .line 49
    invoke-static/range {v1 .. v8}, Lv7/E;->j(LO0/i;Lv7/F;LH0/h;LH0/h;LH0/h;LH0/h;Lz0/n;I)V

    .line 50
    .line 51
    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_0
    move-object v6, p1

    .line 56
    check-cast v6, Lz0/n;

    .line 57
    .line 58
    check-cast p2, Ljava/lang/Integer;

    .line 59
    .line 60
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    .line 62
    .line 63
    iget p1, p0, LH0/g;->c:I

    .line 64
    .line 65
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    or-int/lit8 v7, p1, 0x1

    .line 70
    .line 71
    iget-object p1, p0, LH0/g;->e:Ljava/lang/Object;

    .line 72
    .line 73
    move-object v2, p1

    .line 74
    check-cast v2, Ljava/lang/Boolean;

    .line 75
    .line 76
    iget-object v5, p0, LH0/g;->h:Ljava/lang/Object;

    .line 77
    .line 78
    iget-object v0, p0, LH0/g;->b:LH0/h;

    .line 79
    .line 80
    iget-object p1, p0, LH0/g;->d:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v1, p1

    .line 83
    check-cast v1, Ljava/lang/String;

    .line 84
    .line 85
    iget-object p1, p0, LH0/g;->f:Ljava/lang/Object;

    .line 86
    .line 87
    move-object v3, p1

    .line 88
    check-cast v3, LN/d;

    .line 89
    .line 90
    iget-object v4, p0, LH0/g;->g:Ljava/lang/Object;

    .line 91
    .line 92
    invoke-virtual/range {v0 .. v7}, LH0/h;->d(Ljava/lang/String;Ljava/lang/Boolean;LN/d;Ljava/lang/Object;Ljava/lang/Object;Lz0/n;I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    return-object p0

    .line 98
    nop

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
