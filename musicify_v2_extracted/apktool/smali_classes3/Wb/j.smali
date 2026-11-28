.class public final synthetic LWb/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:LWb/A;

.field public final synthetic b:LWb/C;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LWb/A;LWb/C;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWb/j;->a:LWb/A;

    .line 5
    .line 6
    iput-object p2, p0, LWb/j;->b:LWb/C;

    .line 7
    .line 8
    iput p3, p0, LWb/j;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, LWb/j;->a:LWb/A;

    .line 2
    .line 3
    iget-object v1, p0, LWb/j;->b:LWb/C;

    .line 4
    .line 5
    invoke-virtual {v0}, LWb/A;->e()F

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    cmpg-float v4, v2, v3

    .line 11
    .line 12
    if-gtz v4, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    iget p0, p0, LWb/j;->c:I

    .line 16
    .line 17
    invoke-virtual {v0, v1, p0}, LWb/A;->f(LWb/C;I)I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    invoke-virtual {v0}, LWb/A;->d()F

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    int-to-float v4, v4

    .line 26
    mul-float/2addr v4, v2

    .line 27
    sub-float/2addr v5, v4

    .line 28
    div-float/2addr v5, v2

    .line 29
    const/high16 v2, 0x3f800000    # 1.0f

    .line 30
    .line 31
    invoke-static {v5, v3, v2}, Lui/j;->g(FFF)F

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    invoke-virtual {v0, v1}, LWb/A;->a(LWb/C;)I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    sget-object v5, LWb/C;->Start:LWb/C;

    .line 40
    .line 41
    if-ne v1, v5, :cond_1

    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    add-int/lit8 v4, v4, -0x1

    .line 46
    .line 47
    :goto_0
    if-ne p0, v4, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    invoke-virtual {v0, v1}, LWb/A;->c(LWb/C;)F

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    sub-float/2addr v2, p0

    .line 55
    mul-float/2addr v3, v2

    .line 56
    :goto_1
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method
