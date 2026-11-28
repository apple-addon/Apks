.class public abstract Lׅ/m20;
.super Lׅ/jq;
.source "_"

# interfaces
.implements Ljava/io/Closeable;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/iq;

    .line 2
    .line 3
    sget-object v1, Lׅ/jq;->B:Lׅ/iq;

    .line 4
    .line 5
    sget-object v2, Lׅ/hq;->X:Lׅ/hq;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lׅ/iq;-><init>(Lkotlin/coroutines/CoroutineContext$Key;Lkotlin/jvm/functions/Function1;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public abstract X()Ljava/util/concurrent/Executor;
.end method
