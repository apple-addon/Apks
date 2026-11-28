.class public abstract Lׅ/b10;
.super Lׅ/cp;
.source "_"

# interfaces
.implements Ljava/io/Closeable;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/bp;

    .line 2
    .line 3
    sget-object v1, Lׅ/cp;->B:Lׅ/bp;

    .line 4
    .line 5
    sget-object v2, Lׅ/ap;->X:Lׅ/ap;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lׅ/bp;-><init>(Lkotlin/coroutines/CoroutineContext$Key;Lkotlin/jvm/functions/Function1;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public abstract X()Ljava/util/concurrent/Executor;
.end method
