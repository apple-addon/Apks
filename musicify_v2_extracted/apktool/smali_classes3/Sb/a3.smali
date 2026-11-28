.class public final synthetic LSb/a3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Loi/l;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:LO0/i;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LO0/i$a;LU/L;LS/T0;LS/e$e;LO0/e$b;LO/C;ZLK/X0;Loi/l;II)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LSb/a3;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSb/a3;->f:LO0/i;

    iput-object p2, p0, LSb/a3;->g:Ljava/lang/Object;

    iput-object p3, p0, LSb/a3;->h:Ljava/lang/Object;

    iput-object p4, p0, LSb/a3;->j:Ljava/lang/Object;

    iput-object p5, p0, LSb/a3;->k:Ljava/lang/Object;

    iput-object p6, p0, LSb/a3;->l:Ljava/lang/Object;

    iput-boolean p7, p0, LSb/a3;->b:Z

    iput-object p8, p0, LSb/a3;->x:Ljava/lang/Object;

    iput-object p9, p0, LSb/a3;->c:Loi/l;

    iput p10, p0, LSb/a3;->d:I

    iput p11, p0, LSb/a3;->e:I

    return-void
.end method

.method public synthetic constructor <init>(LO0/i;ILui/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLoi/l;I)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LSb/a3;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSb/a3;->f:LO0/i;

    iput p2, p0, LSb/a3;->d:I

    iput-object p3, p0, LSb/a3;->g:Ljava/lang/Object;

    iput-object p4, p0, LSb/a3;->h:Ljava/lang/Object;

    iput-object p5, p0, LSb/a3;->j:Ljava/lang/Object;

    iput-object p6, p0, LSb/a3;->k:Ljava/lang/Object;

    iput-object p7, p0, LSb/a3;->l:Ljava/lang/Object;

    iput-object p8, p0, LSb/a3;->x:Ljava/lang/Object;

    iput-boolean p9, p0, LSb/a3;->b:Z

    iput-object p10, p0, LSb/a3;->c:Loi/l;

    iput p11, p0, LSb/a3;->e:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget v0, p0, LSb/a3;->a:I

    .line 2
    .line 3
    move-object v10, p1

    .line 4
    check-cast v10, Lz0/n;

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    iget p1, p0, LSb/a3;->d:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v11

    .line 22
    iget-object p1, p0, LSb/a3;->h:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v3, p1

    .line 25
    check-cast v3, LS/T0;

    .line 26
    .line 27
    iget-object v9, p0, LSb/a3;->c:Loi/l;

    .line 28
    .line 29
    iget v12, p0, LSb/a3;->e:I

    .line 30
    .line 31
    iget-object p1, p0, LSb/a3;->f:LO0/i;

    .line 32
    .line 33
    move-object v1, p1

    .line 34
    check-cast v1, LO0/i$a;

    .line 35
    .line 36
    iget-object p1, p0, LSb/a3;->g:Ljava/lang/Object;

    .line 37
    .line 38
    move-object v2, p1

    .line 39
    check-cast v2, LU/L;

    .line 40
    .line 41
    iget-object p1, p0, LSb/a3;->j:Ljava/lang/Object;

    .line 42
    .line 43
    move-object v4, p1

    .line 44
    check-cast v4, LS/e$e;

    .line 45
    .line 46
    iget-object p1, p0, LSb/a3;->k:Ljava/lang/Object;

    .line 47
    .line 48
    move-object v5, p1

    .line 49
    check-cast v5, LO0/e$b;

    .line 50
    .line 51
    iget-object p1, p0, LSb/a3;->l:Ljava/lang/Object;

    .line 52
    .line 53
    move-object v6, p1

    .line 54
    check-cast v6, LO/C;

    .line 55
    .line 56
    iget-boolean v7, p0, LSb/a3;->b:Z

    .line 57
    .line 58
    iget-object p0, p0, LSb/a3;->x:Ljava/lang/Object;

    .line 59
    .line 60
    move-object v8, p0

    .line 61
    check-cast v8, LK/X0;

    .line 62
    .line 63
    invoke-static/range {v1 .. v12}, LU/c;->b(LO0/i$a;LU/L;LS/T0;LS/e$e;LO0/e$b;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 64
    .line 65
    .line 66
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object p0

    .line 69
    :pswitch_0
    iget p1, p0, LSb/a3;->e:I

    .line 70
    .line 71
    or-int/lit8 p1, p1, 0x1

    .line 72
    .line 73
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 74
    .line 75
    .line 76
    move-result v11

    .line 77
    iget-boolean v8, p0, LSb/a3;->b:Z

    .line 78
    .line 79
    iget-object v9, p0, LSb/a3;->c:Loi/l;

    .line 80
    .line 81
    iget-object v0, p0, LSb/a3;->f:LO0/i;

    .line 82
    .line 83
    iget v1, p0, LSb/a3;->d:I

    .line 84
    .line 85
    iget-object p1, p0, LSb/a3;->g:Ljava/lang/Object;

    .line 86
    .line 87
    move-object v2, p1

    .line 88
    check-cast v2, Lui/f;

    .line 89
    .line 90
    iget-object p1, p0, LSb/a3;->h:Ljava/lang/Object;

    .line 91
    .line 92
    move-object v3, p1

    .line 93
    check-cast v3, Ljava/lang/String;

    .line 94
    .line 95
    iget-object p1, p0, LSb/a3;->j:Ljava/lang/Object;

    .line 96
    .line 97
    move-object v4, p1

    .line 98
    check-cast v4, Ljava/lang/String;

    .line 99
    .line 100
    iget-object p1, p0, LSb/a3;->k:Ljava/lang/Object;

    .line 101
    .line 102
    move-object v5, p1

    .line 103
    check-cast v5, Ljava/lang/String;

    .line 104
    .line 105
    iget-object p1, p0, LSb/a3;->l:Ljava/lang/Object;

    .line 106
    .line 107
    move-object v6, p1

    .line 108
    check-cast v6, Ljava/lang/String;

    .line 109
    .line 110
    iget-object p0, p0, LSb/a3;->x:Ljava/lang/Object;

    .line 111
    .line 112
    move-object v7, p0

    .line 113
    check-cast v7, Ljava/lang/String;

    .line 114
    .line 115
    invoke-static/range {v0 .. v11}, LSb/f3;->a(LO0/i;ILui/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLoi/l;Lz0/n;I)V

    .line 116
    .line 117
    .line 118
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    .line 120
    return-object p0

    .line 121
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
