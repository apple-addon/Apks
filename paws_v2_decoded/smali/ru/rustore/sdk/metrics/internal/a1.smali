.class public final Lru/rustore/sdk/metrics/internal/a1;
.super Lru/rustore/sdk/metrics/internal/b1;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/metrics/internal/a1$a;
    }
.end annotation


# static fields
.field public static final o:Lru/rustore/sdk/metrics/internal/a1$a;

.field public static p:Lru/rustore/sdk/metrics/internal/a1;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "StaticFieldLeak"
        }
    .end annotation
.end field


# instance fields
.field public final n:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/metrics/internal/a1$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/metrics/internal/a1;->o:Lru/rustore/sdk/metrics/internal/a1$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lru/rustore/sdk/metrics/internal/b1;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lru/rustore/sdk/metrics/internal/a1$b;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Lru/rustore/sdk/metrics/internal/a1$b;-><init>(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/a1;->n:Lkotlin/Lazy;

    .line 14
    .line 15
    return-void
.end method
