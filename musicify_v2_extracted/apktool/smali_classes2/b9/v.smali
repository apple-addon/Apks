.class public final synthetic Lb9/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    const/4 p5, 0x1

    iput p5, p0, Lb9/v;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb9/v;->d:Ljava/lang/Object;

    iput-object p2, p0, Lb9/v;->b:Ljava/lang/String;

    iput-object p3, p0, Lb9/v;->c:Ljava/lang/String;

    iput-object p4, p0, Lb9/v;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Loi/l;Loi/a;I)V
    .locals 0

    .line 2
    const/4 p5, 0x0

    iput p5, p0, Lb9/v;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb9/v;->b:Ljava/lang/String;

    iput-object p2, p0, Lb9/v;->c:Ljava/lang/String;

    iput-object p3, p0, Lb9/v;->d:Ljava/lang/Object;

    iput-object p4, p0, Lb9/v;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lb9/v;->a:I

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
    const/4 p1, 0x1

    .line 15
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v6

    .line 19
    iget-object v3, p0, Lb9/v;->c:Ljava/lang/String;

    .line 20
    .line 21
    iget-object p1, p0, Lb9/v;->e:Ljava/lang/Object;

    .line 22
    .line 23
    move-object v4, p1

    .line 24
    check-cast v4, Ljava/lang/String;

    .line 25
    .line 26
    iget-object p1, p0, Lb9/v;->d:Ljava/lang/Object;

    .line 27
    .line 28
    move-object v1, p1

    .line 29
    check-cast v1, LO0/i;

    .line 30
    .line 31
    iget-object v2, p0, Lb9/v;->b:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static/range {v1 .. v6}, Lwa/v;->e(LO0/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_0
    move-object v4, p1

    .line 40
    check-cast v4, Lz0/n;

    .line 41
    .line 42
    check-cast p2, Ljava/lang/Integer;

    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    const/4 p1, 0x1

    .line 48
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    iget-object v1, p0, Lb9/v;->c:Ljava/lang/String;

    .line 53
    .line 54
    iget-object p1, p0, Lb9/v;->d:Ljava/lang/Object;

    .line 55
    .line 56
    move-object v2, p1

    .line 57
    check-cast v2, Loi/l;

    .line 58
    .line 59
    iget-object p1, p0, Lb9/v;->e:Ljava/lang/Object;

    .line 60
    .line 61
    move-object v3, p1

    .line 62
    check-cast v3, Loi/a;

    .line 63
    .line 64
    iget-object v0, p0, Lb9/v;->b:Ljava/lang/String;

    .line 65
    .line 66
    invoke-static/range {v0 .. v5}, Lb9/w;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;Loi/a;Lz0/n;I)V

    .line 67
    .line 68
    .line 69
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0

    .line 72
    nop

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
