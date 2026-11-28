.class public final Lׅ/pv0;
.super Lׅ/op;
.source "_"


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 6
    sget-object v0, Lׅ/mp;->B:Lׅ/mp;

    .line 7
    invoke-direct {p0, v0}, Lׅ/pv0;-><init>(Lׅ/op;)V

    return-void
.end method

.method public constructor <init>(Lׅ/op;)V
    .locals 1

    const-string v0, "initialExtras"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p1, p1, Lׅ/op;->В:Ljava/util/LinkedHashMap;

    .line 2
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Lׅ/op;-><init>()V

    .line 4
    iget-object v0, p0, Lׅ/op;->В:Ljava/util/LinkedHashMap;

    .line 5
    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    return-void
.end method


# virtual methods
.method public final В(Lׅ/np;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/op;->В:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
