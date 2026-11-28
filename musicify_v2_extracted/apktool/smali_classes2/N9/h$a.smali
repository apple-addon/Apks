.class public final synthetic LN9/h$a;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN9/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/p<",
        "Landroid/net/Uri;",
        "Landroidx/fragment/app/t;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Landroid/net/Uri;

    .line 3
    .line 4
    move-object v2, p2

    .line 5
    check-cast v2, Landroidx/fragment/app/t;

    .line 6
    .line 7
    const-string p1, "p0"

    .line 8
    .line 9
    invoke-static {v3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string p1, "p1"

    .line 13
    .line 14
    invoke-static {v2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, LN9/h;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    sget-object p0, Lcom/apple/android/music/navigation/deeplink/e;->a:Lcom/apple/android/music/navigation/deeplink/e;

    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    invoke-static {v3, v2}, Lcom/apple/android/music/navigation/deeplink/e;->d(Landroid/net/Uri;Landroidx/fragment/app/t;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_0
    const-string p0, "ts"

    .line 43
    .line 44
    invoke-virtual {v3, p0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-eqz p0, :cond_1

    .line 49
    .line 50
    invoke-static {p0}, LGj/v;->p(Ljava/lang/String;)Ljava/lang/Float;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    if-eqz p0, :cond_1

    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    const/16 p1, 0x3e8

    .line 61
    .line 62
    int-to-float p1, p1

    .line 63
    mul-float/2addr p0, p1

    .line 64
    invoke-static {p0}, Lqi/a;->b(F)I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    :goto_0
    move v4, p0

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    const/4 p0, -0x1

    .line 71
    goto :goto_0

    .line 72
    :goto_1
    invoke-static {v2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    new-instance v0, LN9/d;

    .line 77
    .line 78
    const/4 v5, 0x0

    .line 79
    invoke-direct/range {v0 .. v5}, LN9/d;-><init>(Ljava/lang/String;Landroidx/fragment/app/t;Landroid/net/Uri;ILkotlin/coroutines/Continuation;)V

    .line 80
    .line 81
    .line 82
    const/4 p1, 0x3

    .line 83
    const/4 p2, 0x0

    .line 84
    invoke-static {p0, p2, p2, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 85
    .line 86
    .line 87
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0
.end method
