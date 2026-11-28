.class public final Lׅ/yq;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Lׅ/bf1;

.field public final А:Lׅ/e10;

.field public final В:Lcom/maxmpz/audioplayer/rest/RestProvider;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/rest/RestProvider;Lׅ/e10;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/yq;->В:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/yq;->А:Lׅ/e10;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->B()Lׅ/bf1;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lׅ/yq;->B:Lׅ/bf1;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final В()Lׅ/nc;
    .locals 2

    .line 1
    new-instance v0, Lׅ/nc;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yq;->В:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/nc;-><init>(Lcom/maxmpz/audioplayer/rest/RestProvider;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lׅ/yq;->А:Lׅ/e10;

    .line 9
    .line 10
    invoke-virtual {v1}, Lׅ/e10;->В()Lׅ/d10;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iput-object v1, v0, Lׅ/ez0;->X:Lׅ/a10;

    .line 15
    .line 16
    return-object v0
.end method
