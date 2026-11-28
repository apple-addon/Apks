.class public final Lׅ/c9;
.super Ljava/util/AbstractSet;
.source "_"


# instance fields
.field public final synthetic B:Lׅ/h9;


# direct methods
.method public constructor <init>(Lׅ/h9;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/c9;->B:Lׅ/h9;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/AbstractSet;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 2

    .line 1
    new-instance v0, Lׅ/f9;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/c9;->B:Lׅ/h9;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/f9;-><init>(Lׅ/h9;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/c9;->B:Lׅ/h9;

    .line 2
    .line 3
    iget v0, v0, Lׅ/wu1;->X:I

    .line 4
    .line 5
    return v0
.end method
