.class public final synthetic Lb0/o0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lp0/p0;ZI)V
    .locals 0

    .line 1
    const/4 p3, 0x0

    iput p3, p0, Lb0/o0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/o0;->c:Ljava/lang/Object;

    iput-boolean p2, p0, Lb0/o0;->b:Z

    return-void
.end method

.method public synthetic constructor <init>(ZLoi/a;I)V
    .locals 0

    .line 2
    const/4 p3, 0x1

    iput p3, p0, Lb0/o0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lb0/o0;->b:Z

    iput-object p2, p0, Lb0/o0;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lb0/o0;->a:I

    .line 2
    .line 3
    check-cast p1, Lz0/n;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-boolean v0, p0, Lb0/o0;->b:Z

    .line 19
    .line 20
    iget-object p0, p0, Lb0/o0;->c:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Loi/a;

    .line 23
    .line 24
    invoke-static {v0, p0, p1, p2}, Lw7/I;->d(ZLoi/a;Lz0/n;I)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_0
    const/4 p2, 0x1

    .line 31
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    iget-object v0, p0, Lb0/o0;->c:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Lp0/p0;

    .line 38
    .line 39
    iget-boolean p0, p0, Lb0/o0;->b:Z

    .line 40
    .line 41
    invoke-static {v0, p0, p1, p2}, Lb0/B0;->c(Lp0/p0;ZLz0/n;I)V

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
