.class public final Lru/rustore/sdk/pay/internal/z4;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/l5;

.field public final b:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/l5;Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "currencyFormatter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/z4;->a:Lru/rustore/sdk/pay/internal/l5;

    .line 15
    .line 16
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/z4;->b:Landroid/content/Context;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a(Lru/rustore/sdk/pay/internal/n4;)Lru/rustore/sdk/pay/internal/a5;
    .locals 9

    .line 1
    const-string v0, "coupon"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lru/rustore/sdk/pay/internal/a5;

    .line 7
    .line 8
    iget-object v2, p1, Lru/rustore/sdk/pay/internal/n4;->a:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/z4;->a:Lru/rustore/sdk/pay/internal/l5;

    .line 11
    .line 12
    iget-wide v3, p1, Lru/rustore/sdk/pay/internal/n4;->b:J

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static {v3, v4}, Lru/rustore/sdk/pay/internal/l5;->a(J)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/n4;->f:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/n4;->d:Ljava/util/Date;

    .line 24
    .line 25
    new-instance v5, Ljava/text/SimpleDateFormat;

    .line 26
    .line 27
    new-instance v6, Ljava/util/Locale;

    .line 28
    .line 29
    const-string v7, "ru"

    .line 30
    .line 31
    const-string v8, "RU"

    .line 32
    .line 33
    invoke-direct {v6, v7, v8}, Ljava/util/Locale;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v7, "dd.MM.yyyy"

    .line 37
    .line 38
    invoke-direct {v5, v7, v6}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v5, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v5, ". "

    .line 46
    .line 47
    const-string v6, " "

    .line 48
    .line 49
    invoke-static {v0, v5, v6}, Lkotlin/text/StringsKt;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iget-object v5, p0, Lru/rustore/sdk/pay/internal/z4;->b:Landroid/content/Context;

    .line 54
    .line 55
    sget v6, Lru/rustore/sdk/pay/R$string;->sdk_pay_coupon_end_date_title:I

    .line 56
    .line 57
    const/4 v7, 0x1

    .line 58
    new-array v7, v7, [Ljava/lang/Object;

    .line 59
    .line 60
    const/4 v8, 0x0

    .line 61
    aput-object v0, v7, v8

    .line 62
    .line 63
    invoke-virtual {v5, v6, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    iget-object v6, p1, Lru/rustore/sdk/pay/internal/n4;->g:Lru/rustore/sdk/pay/internal/t4;

    .line 68
    .line 69
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/n4;->e:Lru/rustore/sdk/pay/internal/x4;

    .line 70
    .line 71
    sget-object v7, Lru/rustore/sdk/pay/internal/x4$c;->a:Lru/rustore/sdk/pay/internal/x4$c;

    .line 72
    .line 73
    invoke-static {v0, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    iget-object v8, p1, Lru/rustore/sdk/pay/internal/n4;->h:Lru/rustore/sdk/pay/internal/b5;

    .line 78
    .line 79
    invoke-direct/range {v1 .. v8}, Lru/rustore/sdk/pay/internal/a5;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/rustore/sdk/pay/internal/t4;ZLru/rustore/sdk/pay/internal/b5;)V

    .line 80
    .line 81
    .line 82
    return-object v1
.end method
