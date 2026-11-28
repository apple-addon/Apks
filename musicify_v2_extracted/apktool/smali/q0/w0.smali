.class public final synthetic Lq0/w0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LH0/h;

.field public final synthetic c:LH0/h;

.field public final synthetic d:LH0/h;

.field public final synthetic e:Lq0/k0;

.field public final synthetic f:LH0/h;

.field public final synthetic g:LH0/h;

.field public final synthetic h:Lq0/B0;


# direct methods
.method public synthetic constructor <init>(ILH0/h;LH0/h;LH0/h;Lq0/k0;LH0/h;LH0/h;Lq0/B0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lq0/w0;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lq0/w0;->b:LH0/h;

    .line 7
    .line 8
    iput-object p3, p0, Lq0/w0;->c:LH0/h;

    .line 9
    .line 10
    iput-object p4, p0, Lq0/w0;->d:LH0/h;

    .line 11
    .line 12
    iput-object p5, p0, Lq0/w0;->e:Lq0/k0;

    .line 13
    .line 14
    iput-object p6, p0, Lq0/w0;->f:LH0/h;

    .line 15
    .line 16
    iput-object p7, p0, Lq0/w0;->g:LH0/h;

    .line 17
    .line 18
    iput-object p8, p0, Lq0/w0;->h:Lq0/B0;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p2, p1, 0x3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq p2, v0, :cond_0

    .line 15
    .line 16
    move p2, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p2, 0x0

    .line 19
    :goto_0
    and-int/2addr p1, v1

    .line 20
    invoke-interface {v7, p1, p2}, Lz0/n;->s(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    new-instance p1, Lcom/apple/android/music/ui/modal/h0;

    .line 27
    .line 28
    iget-object p2, p0, Lq0/w0;->g:LH0/h;

    .line 29
    .line 30
    iget-object v0, p0, Lq0/w0;->h:Lq0/B0;

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-direct {p1, p2, v2, v0}, Lcom/apple/android/music/ui/modal/h0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    const p2, 0x20811187

    .line 37
    .line 38
    .line 39
    invoke-static {p2, v1, p1, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    iget-object v2, p0, Lq0/w0;->c:LH0/h;

    .line 44
    .line 45
    iget-object v4, p0, Lq0/w0;->d:LH0/h;

    .line 46
    .line 47
    iget-object v5, p0, Lq0/w0;->e:Lq0/k0;

    .line 48
    .line 49
    iget-object v6, p0, Lq0/w0;->f:LH0/h;

    .line 50
    .line 51
    iget v0, p0, Lq0/w0;->a:I

    .line 52
    .line 53
    iget-object v1, p0, Lq0/w0;->b:LH0/h;

    .line 54
    .line 55
    const/16 v8, 0x6000

    .line 56
    .line 57
    invoke-static/range {v0 .. v8}, Lq0/z0;->c(ILH0/h;LH0/h;LH0/h;LH0/h;LS/t1;LH0/h;Lz0/n;I)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    invoke-interface {v7}, Lz0/n;->I()V

    .line 62
    .line 63
    .line 64
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0
.end method
