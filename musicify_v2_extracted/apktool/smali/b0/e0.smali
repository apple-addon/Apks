.class public final synthetic Lb0/e0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lm0/q;ZLH0/h;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lb0/e0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/e0;->d:Ljava/lang/Object;

    iput-boolean p2, p0, Lb0/e0;->b:Z

    iput-object p3, p0, Lb0/e0;->e:Ljava/lang/Object;

    iput p4, p0, Lb0/e0;->c:I

    return-void
.end method

.method public synthetic constructor <init>(ZLK1/g;Lp0/p0;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lb0/e0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lb0/e0;->b:Z

    iput-object p2, p0, Lb0/e0;->d:Ljava/lang/Object;

    iput-object p3, p0, Lb0/e0;->e:Ljava/lang/Object;

    iput p4, p0, Lb0/e0;->c:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lb0/e0;->a:I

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
    iget p2, p0, Lb0/e0;->c:I

    .line 14
    .line 15
    or-int/lit8 p2, p2, 0x1

    .line 16
    .line 17
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iget-object v0, p0, Lb0/e0;->e:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lp0/p0;

    .line 24
    .line 25
    iget-boolean v1, p0, Lb0/e0;->b:Z

    .line 26
    .line 27
    iget-object p0, p0, Lb0/e0;->d:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, LK1/g;

    .line 30
    .line 31
    invoke-static {v1, p0, v0, p1, p2}, Lp0/s0;->a(ZLK1/g;Lp0/p0;Lz0/n;I)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_0
    iget p2, p0, Lb0/e0;->c:I

    .line 38
    .line 39
    or-int/lit8 p2, p2, 0x1

    .line 40
    .line 41
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    iget-object v0, p0, Lb0/e0;->e:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, LH0/h;

    .line 48
    .line 49
    iget-object v1, p0, Lb0/e0;->d:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v1, Lm0/q;

    .line 52
    .line 53
    iget-boolean p0, p0, Lb0/e0;->b:Z

    .line 54
    .line 55
    invoke-static {v1, p0, v0, p1, p2}, LBh/b;->b(Lm0/q;ZLH0/h;Lz0/n;I)V

    .line 56
    .line 57
    .line 58
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object p0

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
