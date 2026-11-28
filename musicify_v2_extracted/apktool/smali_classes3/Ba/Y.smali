.class public final synthetic LBa/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LBa/Y;->a:I

    iput-object p3, p0, LBa/Y;->c:Ljava/lang/Object;

    iput-object p4, p0, LBa/Y;->d:Ljava/lang/Object;

    iput p1, p0, LBa/Y;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LBa/j0;LU/L;II)V
    .locals 0

    .line 2
    const/4 p4, 0x0

    iput p4, p0, LBa/Y;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBa/Y;->c:Ljava/lang/Object;

    iput-object p2, p0, LBa/Y;->d:Ljava/lang/Object;

    iput p3, p0, LBa/Y;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LBa/Y;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LBa/Y;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget v2, p0, LBa/Y;->b:I

    .line 6
    .line 7
    iget p0, p0, LBa/Y;->a:I

    .line 8
    .line 9
    check-cast p1, Lz0/n;

    .line 10
    .line 11
    check-cast p2, Ljava/lang/Integer;

    .line 12
    .line 13
    packed-switch p0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    or-int/lit8 p0, v2, 0x1

    .line 20
    .line 21
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    check-cast v1, Lw0/F0;

    .line 26
    .line 27
    check-cast v0, Lx0/M;

    .line 28
    .line 29
    invoke-static {v1, v0, p1, p0}, Lw0/U0;->g(Lw0/F0;Lx0/M;Lz0/n;I)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 36
    .line 37
    .line 38
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 39
    .line 40
    or-int/lit8 p0, v2, 0x1

    .line 41
    .line 42
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    check-cast v1, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 47
    .line 48
    check-cast v0, LSa/x;

    .line 49
    .line 50
    invoke-virtual {v1, v0, p1, p0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->s1(LSa/x;Lz0/n;I)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    const/16 p0, 0x181

    .line 60
    .line 61
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    check-cast v0, LU/L;

    .line 66
    .line 67
    check-cast v1, LBa/j0;

    .line 68
    .line 69
    invoke-virtual {v1, v2, p0, v0, p1}, LBa/j0;->f(IILU/L;Lz0/n;)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    return-object p0

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
