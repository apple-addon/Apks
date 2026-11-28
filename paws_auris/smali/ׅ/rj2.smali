.class public final Lׅ/rj2;
.super Lׅ/dj2;
.source "_"


# instance fields
.field public final transient X:Lׅ/tj2;

.field public final transient x:Lׅ/sj2;


# direct methods
.method public constructor <init>(Lׅ/tj2;Lׅ/sj2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/rj2;->X:Lׅ/tj2;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/rj2;->x:Lׅ/sj2;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final B([Ljava/lang/Object;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/rj2;->x:Lׅ/sj2;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zi2;->B([Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/rj2;->X:Lׅ/tj2;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/tj2;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method public final synthetic iterator()Ljava/util/Iterator;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/rj2;->x:Lׅ/sj2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lׅ/zi2;->К(I)Lׅ/ti2;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public final size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/rj2;->X:Lׅ/tj2;

    .line 2
    .line 3
    iget v0, v0, Lׅ/tj2;->H:I

    .line 4
    .line 5
    return v0
.end method

.method public final х()Lׅ/zi2;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/rj2;->x:Lׅ/sj2;

    .line 2
    .line 3
    return-object v0
.end method
