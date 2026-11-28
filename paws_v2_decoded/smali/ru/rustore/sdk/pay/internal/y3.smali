.class public final Lru/rustore/sdk/pay/internal/y3;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/reactive/subject/MutableStateSubject;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lru/rustore/sdk/pay/internal/y3;->a:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 11
    .line 12
    return-void
.end method
