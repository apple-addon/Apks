.class public final synthetic LS/Z0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:[Lm1/y0;

.field public final synthetic b:LS/a1;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:[I


# direct methods
.method public synthetic constructor <init>([Lm1/y0;LS/a1;II[I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS/Z0;->a:[Lm1/y0;

    .line 5
    .line 6
    iput-object p2, p0, LS/Z0;->b:LS/a1;

    .line 7
    .line 8
    iput p3, p0, LS/Z0;->c:I

    .line 9
    .line 10
    iput p4, p0, LS/Z0;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LS/Z0;->e:[I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lm1/y0$a;

    .line 2
    .line 3
    iget-object v0, p0, LS/Z0;->a:[Lm1/y0;

    .line 4
    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    move v3, v2

    .line 8
    :goto_0
    if-ge v2, v1, :cond_3

    .line 9
    .line 10
    aget-object v4, v0, v2

    .line 11
    .line 12
    add-int/lit8 v5, v3, 0x1

    .line 13
    .line 14
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v4}, Lm1/e0;->d()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    instance-of v7, v6, LS/X0;

    .line 22
    .line 23
    const/4 v8, 0x0

    .line 24
    if-eqz v7, :cond_0

    .line 25
    .line 26
    check-cast v6, LS/X0;

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    move-object v6, v8

    .line 30
    :goto_1
    iget-object v7, p0, LS/Z0;->b:LS/a1;

    .line 31
    .line 32
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    if-eqz v6, :cond_1

    .line 36
    .line 37
    iget-object v8, v6, LS/X0;->c:LS/F;

    .line 38
    .line 39
    :cond_1
    iget v6, p0, LS/Z0;->c:I

    .line 40
    .line 41
    if-eqz v8, :cond_2

    .line 42
    .line 43
    sget-object v7, LO1/n;->Ltr:LO1/n;

    .line 44
    .line 45
    iget v9, p0, LS/Z0;->d:I

    .line 46
    .line 47
    invoke-virtual {v8, v6, v7, v4, v9}, LS/F;->a(ILO1/n;Lm1/y0;I)I

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    iget v8, v4, Lm1/y0;->b:I

    .line 53
    .line 54
    iget-object v7, v7, LS/a1;->b:LO0/e$b;

    .line 55
    .line 56
    invoke-virtual {v7, v8, v6}, LO0/e$b;->a(II)I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    :goto_2
    iget-object v7, p0, LS/Z0;->e:[I

    .line 61
    .line 62
    aget v3, v7, v3

    .line 63
    .line 64
    invoke-static {p1, v4, v3, v6}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 65
    .line 66
    .line 67
    add-int/lit8 v2, v2, 0x1

    .line 68
    .line 69
    move v3, v5

    .line 70
    goto :goto_0

    .line 71
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0
.end method
