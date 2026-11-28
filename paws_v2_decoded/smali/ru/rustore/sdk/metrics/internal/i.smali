.class public final Lru/rustore/sdk/metrics/internal/i;
.super Ljava/lang/Exception;
.source "_"


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    const-string v0, "Metrics backend rejected payload with HTTP "

    .line 2
    .line 3
    invoke-static {p1, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
