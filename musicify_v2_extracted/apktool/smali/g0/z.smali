.class public final synthetic Lg0/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lg0/B;Landroid/graphics/drawable/Drawable;I)V
    .locals 0

    .line 1
    const/4 p3, 0x0

    iput p3, p0, Lg0/z;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lg0/z;->b:Ljava/lang/Object;

    iput-object p2, p0, Lg0/z;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lm0/q;LNj/G;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lg0/z;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lg0/z;->b:Ljava/lang/Object;

    iput-object p2, p0, Lg0/z;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, Lg0/z;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v1, p1

    .line 7
    check-cast v1, Ld0/a;

    .line 8
    .line 9
    move-object v2, p2

    .line 10
    check-cast v2, Landroid/content/Context;

    .line 11
    .line 12
    iget-object p1, p0, Lg0/z;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p1, Lm0/q;

    .line 15
    .line 16
    invoke-virtual {p1}, Lm0/q;->m()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    iget-object p2, p1, Lm0/q;->a:Ll0/m1;

    .line 21
    .line 22
    invoke-virtual {p2}, Ll0/m1;->d()Lk0/b;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v4, v0, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 27
    .line 28
    invoke-virtual {p2}, Ll0/m1;->d()Lk0/b;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    iget-wide v5, p2, Lk0/b;->d:J

    .line 33
    .line 34
    move-wide v6, v5

    .line 35
    new-instance v5, Lz1/W;

    .line 36
    .line 37
    invoke-direct {v5, v6, v7}, Lz1/W;-><init>(J)V

    .line 38
    .line 39
    .line 40
    new-instance v7, Lm0/F;

    .line 41
    .line 42
    iget-object p0, p0, Lg0/z;->c:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, LNj/G;

    .line 45
    .line 46
    invoke-direct {v7, p1, p0, v2}, Lm0/F;-><init>(Lm0/q;LNj/G;Landroid/content/Context;)V

    .line 47
    .line 48
    .line 49
    iget-object v6, p1, Lm0/q;->h:Lp0/s;

    .line 50
    .line 51
    invoke-static/range {v1 .. v7}, Lp0/z;->a(Ld0/a;Landroid/content/Context;ZLjava/lang/CharSequence;Lz1/W;Lp0/s;Loi/l;)V

    .line 52
    .line 53
    .line 54
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0

    .line 57
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 58
    .line 59
    check-cast p2, Ljava/lang/Integer;

    .line 60
    .line 61
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    const/16 p2, 0x31

    .line 65
    .line 66
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    iget-object v0, p0, Lg0/z;->c:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v0, Landroid/graphics/drawable/Drawable;

    .line 73
    .line 74
    iget-object p0, p0, Lg0/z;->b:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p0, Lg0/B;

    .line 77
    .line 78
    invoke-virtual {p0, v0, p1, p2}, Lg0/B;->a(Landroid/graphics/drawable/Drawable;Lz0/n;I)V

    .line 79
    .line 80
    .line 81
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
