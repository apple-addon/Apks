.class public final synthetic LI/z0;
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
    iput p2, p0, LI/z0;->a:I

    .line 2
    .line 3
    iput-object p3, p0, LI/z0;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p4, p0, LI/z0;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iput p1, p0, LI/z0;->b:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LI/z0;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LI/z0;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget v2, p0, LI/z0;->b:I

    .line 6
    .line 7
    iget p0, p0, LI/z0;->a:I

    .line 8
    .line 9
    check-cast p1, Lz0/n;

    .line 10
    .line 11
    check-cast p2, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    packed-switch p0, :pswitch_data_0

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
    check-cast v1, LU/L;

    .line 26
    .line 27
    check-cast v0, LWb/s;

    .line 28
    .line 29
    invoke-static {v1, v0, p1, p0}, Ly7/o;->a(LU/L;LWb/s;Lz0/n;I)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_0
    sget p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->c:I

    .line 36
    .line 37
    or-int/lit8 p0, v2, 0x1

    .line 38
    .line 39
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    check-cast v1, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 44
    .line 45
    check-cast v0, Ll8/b;

    .line 46
    .line 47
    invoke-virtual {v1, v0, p1, p0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->s1(Ll8/b;Lz0/n;I)V

    .line 48
    .line 49
    .line 50
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_1
    or-int/lit8 p0, v2, 0x1

    .line 54
    .line 55
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    check-cast v1, LI/C0;

    .line 60
    .line 61
    invoke-virtual {v1, v0, p1, p0}, LI/C0;->a(Ljava/lang/Object;Lz0/n;I)V

    .line 62
    .line 63
    .line 64
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
