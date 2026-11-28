.class public final synthetic LN5/h0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/c;ZLjava/lang/String;LN5/j0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LN5/h0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN5/h0;->c:Ljava/lang/Object;

    iput-boolean p2, p0, LN5/h0;->b:Z

    iput-object p3, p0, LN5/h0;->d:Ljava/lang/Object;

    iput-object p4, p0, LN5/h0;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(ZLoi/a;Loi/a;Loi/l;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LN5/h0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LN5/h0;->b:Z

    iput-object p2, p0, LN5/h0;->c:Ljava/lang/Object;

    iput-object p3, p0, LN5/h0;->d:Ljava/lang/Object;

    iput-object p4, p0, LN5/h0;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LN5/h0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v5, p1

    .line 7
    check-cast v5, Lw0/o4;

    .line 8
    .line 9
    new-instance v1, Lw0/n4;

    .line 10
    .line 11
    iget-object p1, p0, LN5/h0;->d:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v4, p1

    .line 14
    check-cast v4, Loi/a;

    .line 15
    .line 16
    iget-object p1, p0, LN5/h0;->e:Ljava/lang/Object;

    .line 17
    .line 18
    move-object v6, p1

    .line 19
    check-cast v6, Loi/l;

    .line 20
    .line 21
    iget-boolean v2, p0, LN5/h0;->b:Z

    .line 22
    .line 23
    iget-object p0, p0, LN5/h0;->c:Ljava/lang/Object;

    .line 24
    .line 25
    move-object v3, p0

    .line 26
    check-cast v3, Loi/a;

    .line 27
    .line 28
    invoke-direct/range {v1 .. v6}, Lw0/n4;-><init>(ZLoi/a;Loi/a;Lw0/o4;Loi/l;)V

    .line 29
    .line 30
    .line 31
    return-object v1

    .line 32
    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    .line 33
    .line 34
    instance-of v0, p1, LN5/d0;

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    check-cast p1, LN5/d0;

    .line 39
    .line 40
    iget p1, p1, LN5/d0;->a:I

    .line 41
    .line 42
    iget-object v0, p0, LN5/h0;->c:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Landroidx/work/c;

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Landroidx/work/c;->stop(I)V

    .line 47
    .line 48
    .line 49
    :cond_0
    iget-boolean p1, p0, LN5/h0;->b:Z

    .line 50
    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    iget-object p1, p0, LN5/h0;->d:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p1, Ljava/lang/String;

    .line 56
    .line 57
    if-eqz p1, :cond_1

    .line 58
    .line 59
    iget-object p0, p0, LN5/h0;->e:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p0, LN5/j0;

    .line 62
    .line 63
    iget-object v0, p0, LN5/j0;->f:Landroidx/work/a;

    .line 64
    .line 65
    iget-object v0, v0, Landroidx/work/a;->m:LM5/c;

    .line 66
    .line 67
    iget-object p0, p0, LN5/j0;->a:LU5/z;

    .line 68
    .line 69
    invoke-virtual {p0}, LU5/z;->hashCode()I

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    invoke-static {p0, p1}, Lu5/a;->c(ILjava/lang/String;)V

    .line 77
    .line 78
    .line 79
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object p0

    .line 82
    nop

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
