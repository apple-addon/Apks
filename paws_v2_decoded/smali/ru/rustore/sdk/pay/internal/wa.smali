.class public final Lru/rustore/sdk/pay/internal/wa;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final e:Ljava/lang/String;


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/h1;

.field public final b:Lru/rustore/sdk/pay/internal/gs;

.field public final c:Lru/rustore/sdk/pay/internal/v8;

.field public final d:Lru/rustore/sdk/pay/internal/w8;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    invoke-static {}, Lru/rustore/sdk/pay/internal/q3;->values()[Lru/rustore/sdk/pay/internal/q3;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lru/rustore/sdk/pay/internal/wa$a;->a:Lru/rustore/sdk/pay/internal/wa$a;

    .line 6
    .line 7
    const-string v2, ","

    .line 8
    .line 9
    const/16 v3, 0x1e

    .line 10
    .line 11
    invoke-static {v0, v2, v1, v3}, Lkotlin/collections/ArraysKt;->о([Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lru/rustore/sdk/pay/internal/wa;->e:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/gs;Lru/rustore/sdk/pay/internal/v8;Lru/rustore/sdk/pay/internal/w8;)V
    .locals 1

    .line 1
    const-string v0, "requestFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "telephonyCountryCodeProvider"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "localeCountryCodeProvider"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "locationCountryCodeProvider"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/wa;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 25
    .line 26
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/wa;->b:Lru/rustore/sdk/pay/internal/gs;

    .line 27
    .line 28
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/wa;->c:Lru/rustore/sdk/pay/internal/v8;

    .line 29
    .line 30
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/wa;->d:Lru/rustore/sdk/pay/internal/w8;

    .line 31
    .line 32
    return-void
.end method
