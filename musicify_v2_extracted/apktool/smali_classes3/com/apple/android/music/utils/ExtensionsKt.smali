.class public final Lcom/apple/android/music/utils/ExtensionsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/utils/ExtensionsKt$b;
    }
.end annotation


# static fields
.field public static final a:Lm1/o;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lm1/o;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/utils/ExtensionsKt$a;->a:Lcom/apple/android/music/utils/ExtensionsKt$a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lm1/a;-><init>(Loi/p;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 9
    .line 10
    return-void
.end method

.method public static A(J)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LF3/m;->L(J)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-static {p0, p1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string p1, "#%08X"

    .line 19
    .line 20
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static final B(FLz0/n;)F
    .locals 1

    .line 1
    const v0, 0xcc5ed05

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LO1/c;

    .line 14
    .line 15
    invoke-interface {v0, p0}, LO1/c;->A1(F)F

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    invoke-interface {p1}, Lz0/n;->J()V

    .line 20
    .line 21
    .line 22
    return p0
.end method

.method public static final a(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "key_enter_anim"

    .line 7
    .line 8
    const v1, 0x7f010014

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    const-string v0, "key_pop_exit_anim"

    .line 15
    .line 16
    const v1, 0x7f01000f

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static final b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "tag"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, 0x59481042

    .line 12
    .line 13
    .line 14
    invoke-interface {p2, v0}, Lz0/n;->P(I)V

    .line 15
    .line 16
    .line 17
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 18
    .line 19
    const v1, -0x5e2f0d64

    .line 20
    .line 21
    .line 22
    invoke-interface {p2, v1}, Lz0/n;->P(I)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 30
    .line 31
    if-ne v1, v2, :cond_0

    .line 32
    .line 33
    new-instance v1, LI/b1;

    .line 34
    .line 35
    const/4 v2, 0x5

    .line 36
    invoke-direct {v1, v2}, LI/b1;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-interface {p2, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    check-cast v1, Loi/l;

    .line 43
    .line 44
    invoke-interface {p2}, Lz0/n;->J()V

    .line 45
    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-static {v0, v2, v1}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v0, p1}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-interface {p0, p1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-interface {p2}, Lz0/n;->J()V

    .line 61
    .line 62
    .line 63
    return-object p0
.end method

.method public static final c(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "<[^>]*>"

    .line 7
    .line 8
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "compile(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, ""

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string v0, "replaceAll(...)"

    .line 28
    .line 29
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object p0
.end method

.method public static d(LO0/i;FLV0/f0;)LO0/i;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    int-to-float v1, v0

    .line 3
    invoke-static {p1, v1}, LO1/f;->a(FF)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-lez v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v1, v0

    .line 12
    :goto_0
    sget-wide v5, LV0/N;->a:J

    .line 13
    .line 14
    const-string v2, "$this$clippedShadow"

    .line 15
    .line 16
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v2, "shape"

    .line 20
    .line 21
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    int-to-float v0, v0

    .line 25
    invoke-static {p1, v0}, LO1/f;->a(FF)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-lez v0, :cond_1

    .line 30
    .line 31
    new-instance v2, Lcom/apple/android/music/utils/e0;

    .line 32
    .line 33
    move-wide v7, v5

    .line 34
    move v4, p1

    .line 35
    move-object v3, p2

    .line 36
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/utils/e0;-><init>(LV0/f0;FJJ)V

    .line 37
    .line 38
    .line 39
    invoke-static {p0, v2}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move-object v3, p2

    .line 45
    :goto_1
    if-eqz v1, :cond_2

    .line 46
    .line 47
    invoke-static {p0, v3}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    :cond_2
    return-object p0
.end method

.method public static final e(LS/R0;FFFFLz0/n;I)LS/T0;
    .locals 1

    .line 1
    const-string v0, "$this$copy"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x16be565d

    .line 7
    .line 8
    .line 9
    invoke-interface {p5, v0}, Lz0/n;->P(I)V

    .line 10
    .line 11
    .line 12
    and-int/lit8 v0, p6, 0x1

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    sget-object p1, Lp1/o0;->n:Lz0/E1;

    .line 17
    .line 18
    invoke-interface {p5, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, LO1/n;

    .line 23
    .line 24
    invoke-static {p0, p1}, LS/O0;->d(LS/R0;LO1/n;)F

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    :cond_0
    and-int/lit8 v0, p6, 0x2

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-interface {p0}, LS/R0;->d()F

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    :cond_1
    and-int/lit8 v0, p6, 0x4

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    sget-object p3, Lp1/o0;->n:Lz0/E1;

    .line 41
    .line 42
    invoke-interface {p5, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    check-cast p3, LO1/n;

    .line 47
    .line 48
    invoke-static {p0, p3}, LS/O0;->c(LS/R0;LO1/n;)F

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    :cond_2
    and-int/lit8 p6, p6, 0x8

    .line 53
    .line 54
    if-eqz p6, :cond_3

    .line 55
    .line 56
    invoke-interface {p0}, LS/R0;->a()F

    .line 57
    .line 58
    .line 59
    move-result p4

    .line 60
    :cond_3
    new-instance p0, LS/T0;

    .line 61
    .line 62
    invoke-direct {p0, p1, p2, p3, p4}, LS/T0;-><init>(FFFF)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p5}, Lz0/n;->J()V

    .line 66
    .line 67
    .line 68
    return-object p0
.end method

.method public static final f(FLz0/n;)I
    .locals 1

    .line 1
    const v0, -0x7880c602

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LO1/c;

    .line 14
    .line 15
    invoke-interface {v0, p0}, LO1/c;->A1(F)F

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    float-to-int p0, p0

    .line 20
    invoke-interface {p1}, Lz0/n;->J()V

    .line 21
    .line 22
    .line 23
    return p0
.end method

.method public static final g(Lz0/n;)J
    .locals 2

    .line 1
    const v0, 0x6387d4a6

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LO1/c;

    .line 14
    .line 15
    const/16 v1, 0x8

    .line 16
    .line 17
    int-to-float v1, v1

    .line 18
    invoke-interface {v0, v1}, LO1/c;->B(F)J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    invoke-interface {p0}, Lz0/n;->J()V

    .line 23
    .line 24
    .line 25
    return-wide v0
.end method

.method public static final h(FLz0/n;)F
    .locals 2

    .line 1
    const v0, 0x3b483ff

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/16 v1, 0x22

    .line 10
    .line 11
    if-lt v0, v1, :cond_0

    .line 12
    .line 13
    const v0, 0x34658133

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 17
    .line 18
    .line 19
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 20
    .line 21
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/content/res/Resources;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v1, 0x2

    .line 32
    invoke-static {v1, p0, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 37
    .line 38
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, LO1/c;

    .line 43
    .line 44
    invoke-interface {v0, p0}, LO1/c;->r1(F)F

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    invoke-interface {p1}, Lz0/n;->J()V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const v0, 0x34696171

    .line 53
    .line 54
    .line 55
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 56
    .line 57
    .line 58
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 59
    .line 60
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, LO1/c;

    .line 65
    .line 66
    invoke-interface {v0}, LO1/c;->y1()F

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    mul-float/2addr p0, v0

    .line 71
    invoke-interface {p1}, Lz0/n;->J()V

    .line 72
    .line 73
    .line 74
    :goto_0
    invoke-interface {p1}, Lz0/n;->J()V

    .line 75
    .line 76
    .line 77
    return p0
.end method

.method public static final i(Lcom/apple/android/music/storeapi/model/UserProfile;Lcom/apple/android/music/common/MainActivity;IILgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    instance-of v2, p4, Lcom/apple/android/music/utils/h0;

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    move-object v2, p4

    .line 8
    check-cast v2, Lcom/apple/android/music/utils/h0;

    .line 9
    .line 10
    iget v3, v2, Lcom/apple/android/music/utils/h0;->b:I

    .line 11
    .line 12
    const/high16 v4, -0x80000000

    .line 13
    .line 14
    and-int v5, v3, v4

    .line 15
    .line 16
    if-eqz v5, :cond_0

    .line 17
    .line 18
    sub-int/2addr v3, v4

    .line 19
    iput v3, v2, Lcom/apple/android/music/utils/h0;->b:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v2, Lcom/apple/android/music/utils/h0;

    .line 23
    .line 24
    invoke-direct {v2, p4}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p4, v2, Lcom/apple/android/music/utils/h0;->a:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v4, v2, Lcom/apple/android/music/utils/h0;->b:I

    .line 32
    .line 33
    if-eqz v4, :cond_2

    .line 34
    .line 35
    if-ne v4, v1, :cond_1

    .line 36
    .line 37
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getProfileImage()Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    const/4 p4, 0x0

    .line 57
    if-eqz p0, :cond_4

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/UserProfileImage;->getUrl()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    if-eqz p0, :cond_4

    .line 64
    .line 65
    new-instance v4, Li6/g$a;

    .line 66
    .line 67
    invoke-direct {v4, p1}, Li6/g$a;-><init>(Landroid/content/Context;)V

    .line 68
    .line 69
    .line 70
    iput-object p0, v4, Li6/g$a;->c:Ljava/lang/Object;

    .line 71
    .line 72
    invoke-virtual {v4, p2, p3}, Li6/g$a;->e(II)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4, v0}, Li6/g$a;->b(Z)V

    .line 76
    .line 77
    .line 78
    new-instance p0, Ll6/a;

    .line 79
    .line 80
    invoke-direct {p0}, Ll6/a;-><init>()V

    .line 81
    .line 82
    .line 83
    new-array p1, v1, [Ll6/c;

    .line 84
    .line 85
    aput-object p0, p1, v0

    .line 86
    .line 87
    invoke-static {p1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-static {p0}, Ln6/b;->a(Ljava/util/List;)Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    iput-object p0, v4, Li6/g$a;->g:Ljava/util/List;

    .line 96
    .line 97
    iput-object p4, v4, Li6/g$a;->r:Landroid/graphics/drawable/ColorDrawable;

    .line 98
    .line 99
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    iput-object p0, v4, Li6/g$a;->q:Ljava/lang/Integer;

    .line 104
    .line 105
    invoke-virtual {v4}, Li6/g$a;->a()Li6/g;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 110
    .line 111
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-static {p1}, LX5/a;->a(Landroid/content/Context;)LX5/g;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    iput v1, v2, Lcom/apple/android/music/utils/h0;->b:I

    .line 120
    .line 121
    invoke-interface {p1, p0, v2}, LX5/g;->b(Li6/g;Lgi/c;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p4

    .line 125
    if-ne p4, v3, :cond_3

    .line 126
    .line 127
    return-object v3

    .line 128
    :cond_3
    :goto_1
    check-cast p4, Li6/h;

    .line 129
    .line 130
    invoke-virtual {p4}, Li6/h;->a()Landroid/graphics/drawable/Drawable;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0

    .line 135
    :cond_4
    return-object p4
.end method

.method public static final j(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Landroid/os/Parcelable;",
            ">(",
            "Landroid/os/Bundle;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v1, 0x21

    .line 9
    .line 10
    if-lt v0, v1, :cond_0

    .line 11
    .line 12
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/utils/Z;->a(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Landroid/os/Parcelable;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {p0, p1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_1
    const/4 p0, 0x0

    .line 27
    return-object p0
.end method

.method public static final k(Landroid/os/Bundle;Lcom/apple/android/music/utils/w0;)V
    .locals 4

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "launchMode"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isAnthemEnabled()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    :goto_0
    const v1, 0x7f0a0086

    .line 32
    .line 33
    .line 34
    const-string v2, "intent_destination_id"

    .line 35
    .line 36
    if-eqz v0, :cond_5

    .line 37
    .line 38
    sget-object v0, LQb/a;->a:LQb/a;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {}, LQb/a;->h()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_5

    .line 48
    .line 49
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 50
    .line 51
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Lcom/apple/android/music/utils/i;->y(Landroid/content/Context;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    sget-object v0, Lcom/apple/android/music/utils/ExtensionsKt$b;->a:[I

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    aget v0, v0, v3

    .line 69
    .line 70
    const/4 v3, 0x1

    .line 71
    if-eq v0, v3, :cond_4

    .line 72
    .line 73
    const/4 v3, 0x2

    .line 74
    if-eq v0, v3, :cond_3

    .line 75
    .line 76
    const/4 v3, 0x3

    .line 77
    if-eq v0, v3, :cond_3

    .line 78
    .line 79
    const/4 v1, 0x4

    .line 80
    if-ne v0, v1, :cond_2

    .line 81
    .line 82
    const v0, 0x7f0a006a

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, v2, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 86
    .line 87
    .line 88
    const-string v0, "key_enter_anim"

    .line 89
    .line 90
    const v1, 0x7f010011

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 94
    .line 95
    .line 96
    const-string v0, "key_exit_anim"

    .line 97
    .line 98
    const v1, 0x7f010012

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 102
    .line 103
    .line 104
    const-string v0, "key_pop_enter_anim"

    .line 105
    .line 106
    const v1, 0x7f010010

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 110
    .line 111
    .line 112
    const-string v0, "key_pop_exit_anim"

    .line 113
    .line 114
    const v1, 0x7f010013

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 118
    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_2
    new-instance p0, Lai/n;

    .line 122
    .line 123
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 124
    .line 125
    .line 126
    throw p0

    .line 127
    :cond_3
    invoke-virtual {p0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 128
    .line 129
    .line 130
    invoke-static {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->b(Landroid/os/Bundle;)V

    .line 131
    .line 132
    .line 133
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->a(Landroid/os/Bundle;)V

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_4
    const v0, 0x7f0a0080

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, v2, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 141
    .line 142
    .line 143
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->a(Landroid/os/Bundle;)V

    .line 144
    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_5
    :goto_1
    invoke-virtual {p0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 148
    .line 149
    .line 150
    invoke-static {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->b(Landroid/os/Bundle;)V

    .line 151
    .line 152
    .line 153
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->a(Landroid/os/Bundle;)V

    .line 154
    .line 155
    .line 156
    :goto_2
    const-string v0, "pl_edit_launchMode"

    .line 157
    .line 158
    invoke-virtual {p0, v0, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 159
    .line 160
    .line 161
    return-void
.end method

.method public static final l(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/io/Serializable;",
            ">(",
            "Landroid/os/Bundle;",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "name"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 16
    .line 17
    .line 18
    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 19
    .line 20
    const/16 v1, 0x21

    .line 21
    .line 22
    if-lt v0, v1, :cond_0

    .line 23
    .line 24
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/utils/Y;->a(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_0
    invoke-virtual {p0, p1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 30
    .line 31
    .line 32
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    return-object p0

    .line 36
    :catch_0
    :cond_1
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public static final m(Ljava/lang/String;Landroid/content/Intent;)Ljava/io/Serializable;
    .locals 2

    .line 1
    const-class v0, Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setExtrasClassLoader(Ljava/lang/ClassLoader;)V

    .line 8
    .line 9
    .line 10
    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    const/16 v1, 0x21

    .line 13
    .line 14
    if-lt v0, v1, :cond_0

    .line 15
    .line 16
    invoke-static {p0, p1}, LX3/w;->a(Ljava/lang/String;Landroid/content/Intent;)Ljava/io/Serializable;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    invoke-virtual {p1, p0}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 22
    .line 23
    .line 24
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    if-eqz p0, :cond_1

    .line 26
    .line 27
    return-object p0

    .line 28
    :catch_0
    :cond_1
    const/4 p0, 0x0

    .line 29
    return-object p0
.end method

.method public static final n(Lz0/n;)Z
    .locals 1

    .line 1
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LO1/c;

    .line 8
    .line 9
    invoke-interface {p0}, LO1/c;->y1()F

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/high16 v0, 0x3fc00000    # 1.5f

    .line 14
    .line 15
    cmpl-float p0, p0, v0

    .line 16
    .line 17
    if-ltz p0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public static final o()Z
    .locals 4

    .line 1
    sget v0, Lk/f;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v2, :cond_2

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    if-eq v0, v3, :cond_1

    .line 9
    .line 10
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    .line 19
    .line 20
    and-int/lit8 v0, v0, 0x30

    .line 21
    .line 22
    const/16 v3, 0x20

    .line 23
    .line 24
    if-ne v0, v3, :cond_0

    .line 25
    .line 26
    return v2

    .line 27
    :cond_0
    return v1

    .line 28
    :cond_1
    return v2

    .line 29
    :cond_2
    return v1
.end method

.method public static final p(Landroid/content/res/Resources;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget p0, p0, Landroid/content/res/Configuration;->uiMode:I

    .line 6
    .line 7
    and-int/lit8 p0, p0, 0x30

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    const/16 v0, 0x10

    .line 12
    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/16 v0, 0x20

    .line 16
    .line 17
    if-eq p0, v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x1

    .line 21
    return p0

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public static final q(Ljava/lang/String;LH0/h;Lz0/n;I)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ComposableNaming"
        }
    .end annotation

    .line 1
    const v0, 0x589352e9

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int/2addr v0, p3

    .line 18
    and-int/lit8 v1, v0, 0x13

    .line 19
    .line 20
    const/16 v2, 0x12

    .line 21
    .line 22
    if-ne v1, v2, :cond_2

    .line 23
    .line 24
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 32
    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_2
    :goto_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_3

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_3
    and-int/lit8 v0, v0, 0x7e

    .line 43
    .line 44
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p1, p0, p2, v0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    :goto_2
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    if-eqz p2, :cond_4

    .line 56
    .line 57
    new-instance v0, Lcom/apple/android/music/utils/c0;

    .line 58
    .line 59
    invoke-direct {v0, p0, p1, p3}, Lcom/apple/android/music/utils/c0;-><init>(Ljava/lang/String;LH0/h;I)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 63
    .line 64
    :cond_4
    return-void
.end method

.method public static final r(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)Z
    .locals 4

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getRoleFlags()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/16 v1, 0x1000

    .line 11
    .line 12
    and-int/2addr v0, v1

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x1

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    move v0, v3

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v0, v2

    .line 20
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getRoleFlags()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    const/16 v1, 0x400

    .line 25
    .line 26
    and-int/2addr p0, v1

    .line 27
    if-ne p0, v1, :cond_1

    .line 28
    .line 29
    move p0, v3

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move p0, v2

    .line 32
    :goto_1
    if-eqz v0, :cond_2

    .line 33
    .line 34
    if-eqz p0, :cond_2

    .line 35
    .line 36
    return v3

    .line 37
    :cond_2
    return v2
.end method

.method public static final s(Ljava/util/ArrayList;II)V
    .locals 1

    .line 1
    if-ne p1, p2, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    if-ltz p1, :cond_4

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-lt p1, v0, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    if-ltz p2, :cond_4

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-lt p2, v0, :cond_2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    const/4 v0, 0x1

    .line 23
    if-gt p1, p2, :cond_3

    .line 24
    .line 25
    add-int/2addr p2, v0

    .line 26
    invoke-virtual {p0, p1, p2}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const/4 p1, -0x1

    .line 31
    invoke-static {p0, p1}, Ljava/util/Collections;->rotate(Ljava/util/List;I)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_3
    add-int/2addr p1, v0

    .line 36
    invoke-virtual {p0, p2, p1}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0, v0}, Ljava/util/Collections;->rotate(Ljava/util/List;I)V

    .line 41
    .line 42
    .line 43
    :cond_4
    :goto_0
    return-void
.end method

.method public static final t(Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/C;LBa/X;)V
    .locals 4

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lkotlin/jvm/internal/B;

    .line 11
    .line 12
    invoke-direct {v1}, Lkotlin/jvm/internal/B;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v2, LSb/p2;

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    invoke-direct {v2, v1, v0, p2, v3}, LSb/p2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 19
    .line 20
    .line 21
    new-instance p2, Lcom/apple/android/music/utils/ExtensionsKt$sam$androidx_lifecycle_Observer$0;

    .line 22
    .line 23
    invoke-direct {p2, v2}, Lcom/apple/android/music/utils/ExtensionsKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static final u(LO0/i;)LO0/i;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/utils/ExtensionsKt$c;->a:Lcom/apple/android/music/utils/ExtensionsKt$c;

    .line 7
    .line 8
    sget-object v1, Lp1/G0;->a:Lp1/G0$a;

    .line 9
    .line 10
    invoke-static {p0, v1, v0}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static final v(Lz0/n;I)F
    .locals 1

    .line 1
    const v0, 0x41bf8680

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lp1/o0;->h:Lz0/E1;

    .line 8
    .line 9
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LO1/c;

    .line 14
    .line 15
    invoke-interface {v0, p1}, LO1/c;->q1(I)F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-interface {p0}, Lz0/n;->J()V

    .line 20
    .line 21
    .line 22
    return p1
.end method

.method public static final w(Landroidx/fragment/app/DialogFragment;)V
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "getParentFragmentManager(...)"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->dismiss()V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    :catch_0
    return-void
.end method

.method public static final x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/MutableLiveData<",
            "TT;>;TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static final y(Ljava/lang/String;)J
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const-string v1, "#"

    .line 8
    .line 9
    invoke-static {p0, v1, v0}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_0
    invoke-static {p0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    invoke-static {p0}, LF3/m;->c(I)J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    return-wide v0
.end method

.method public static final z(JLcom/apple/android/music/utils/U0;Lz0/n;)Ljava/lang/String;
    .locals 10

    .line 1
    const v0, 0x9b9f90c

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget v0, LHj/a;->d:I

    .line 8
    .line 9
    sget-object v0, LHj/c;->HOURS:LHj/c;

    .line 10
    .line 11
    invoke-static {p0, p1, v0}, LHj/a;->t(JLHj/c;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    invoke-static {p0, p1}, LHj/a;->o(J)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-static {p0, p1}, LHj/a;->q(J)I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-static {p0, p1}, LHj/a;->p(J)I

    .line 24
    .line 25
    .line 26
    const p0, 0x7f140bda

    .line 27
    .line 28
    .line 29
    invoke-static {p3, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-wide/16 v4, 0x0

    .line 34
    .line 35
    cmp-long p1, v0, v4

    .line 36
    .line 37
    const/4 v4, 0x1

    .line 38
    const/4 v5, 0x0

    .line 39
    const/4 v6, 0x3

    .line 40
    const/4 v7, 0x2

    .line 41
    if-gtz p1, :cond_1

    .line 42
    .line 43
    const-string p1, "%s"

    .line 44
    .line 45
    filled-new-array {p1}, [Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object v8, p2, Lcom/apple/android/music/utils/U0;->a:Ljava/lang/String;

    .line 50
    .line 51
    const/4 v9, 0x6

    .line 52
    invoke-static {v8, p1, v9}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-le p1, v7, :cond_0

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    new-array p1, v6, [Ljava/lang/Object;

    .line 64
    .line 65
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    aput-object v0, p1, v5

    .line 70
    .line 71
    aput-object p0, p1, v4

    .line 72
    .line 73
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    aput-object p0, p1, v7

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_1
    :goto_0
    const/4 p1, 0x5

    .line 81
    new-array p1, p1, [Ljava/lang/Object;

    .line 82
    .line 83
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    aput-object v0, p1, v5

    .line 88
    .line 89
    aput-object p0, p1, v4

    .line 90
    .line 91
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    aput-object v0, p1, v7

    .line 96
    .line 97
    aput-object p0, p1, v6

    .line 98
    .line 99
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    const/4 v0, 0x4

    .line 104
    aput-object p0, p1, v0

    .line 105
    .line 106
    :goto_1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    iget-object p2, p2, Lcom/apple/android/music/utils/U0;->a:Ljava/lang/String;

    .line 111
    .line 112
    array-length v0, p1

    .line 113
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    array-length v0, p1

    .line 118
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-static {p0, p2, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-interface {p3}, Lz0/n;->J()V

    .line 127
    .line 128
    .line 129
    return-object p0
.end method
