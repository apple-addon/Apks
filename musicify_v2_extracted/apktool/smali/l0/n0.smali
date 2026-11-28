.class public final synthetic Ll0/n0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ll0/i$c;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(IILl0/i$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Ll0/n0;->a:Ll0/i$c;

    .line 5
    .line 6
    iput p1, p0, Ll0/n0;->b:I

    .line 7
    .line 8
    iput p2, p0, Ll0/n0;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Lk0/a;

    .line 2
    .line 3
    iget-object v0, p1, Lk0/a;->b:Ll0/E0;

    .line 4
    .line 5
    invoke-virtual {v0}, Ll0/E0;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v1, v0}, LNj/u0;->d(II)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    iget-object v2, p0, Ll0/n0;->a:Ll0/i$c;

    .line 15
    .line 16
    invoke-virtual {v2, v0, v1}, Ll0/i$c;->c(J)J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    invoke-static {v0, v1}, Lz1/W;->g(J)I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-static {v0, v1}, Lz1/W;->f(J)I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    iget v5, p0, Ll0/n0;->b:I

    .line 29
    .line 30
    if-ge v5, v3, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v3, v5

    .line 34
    :goto_0
    if-le v3, v4, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v4, v3

    .line 38
    :goto_1
    invoke-static {v0, v1}, Lz1/W;->g(J)I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    invoke-static {v0, v1}, Lz1/W;->f(J)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget p0, p0, Ll0/n0;->c:I

    .line 47
    .line 48
    if-ge p0, v3, :cond_2

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    move v3, p0

    .line 52
    :goto_2
    if-le v3, v0, :cond_3

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_3
    move v0, v3

    .line 56
    :goto_3
    invoke-static {v4, v0}, LNj/u0;->d(II)J

    .line 57
    .line 58
    .line 59
    move-result-wide v0

    .line 60
    invoke-virtual {v2, v0, v1}, Ll0/i$c;->b(J)J

    .line 61
    .line 62
    .line 63
    move-result-wide v0

    .line 64
    invoke-virtual {p1, v0, v1}, Lk0/a;->f(J)V

    .line 65
    .line 66
    .line 67
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0
.end method
