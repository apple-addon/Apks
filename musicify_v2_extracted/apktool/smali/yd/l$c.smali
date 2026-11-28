.class public final Lyd/l$c;
.super Lyd/l;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lyd/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final a:[Lyd/l$f;


# direct methods
.method public constructor <init>(Lyd/l;[Lyd/l$f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lyd/l$c;->a:[Lyd/l$f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Class;Lod/l;)Lyd/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;)",
            "Lyd/l;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lyd/l$c;->a:[Lyd/l$f;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/16 v2, 0x8

    .line 5
    .line 6
    if-ne v1, v2, :cond_0

    .line 7
    .line 8
    return-object p0

    .line 9
    :cond_0
    add-int/lit8 v2, v1, 0x1

    .line 10
    .line 11
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, [Lyd/l$f;

    .line 16
    .line 17
    new-instance v2, Lyd/l$f;

    .line 18
    .line 19
    invoke-direct {v2, p1, p2}, Lyd/l$f;-><init>(Ljava/lang/Class;Lod/l;)V

    .line 20
    .line 21
    .line 22
    aput-object v2, v0, v1

    .line 23
    .line 24
    new-instance p1, Lyd/l$c;

    .line 25
    .line 26
    invoke-direct {p1, p0, v0}, Lyd/l$c;-><init>(Lyd/l;[Lyd/l$f;)V

    .line 27
    .line 28
    .line 29
    return-object p1
.end method

.method public final c(Ljava/lang/Class;)Lod/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lyd/l$c;->a:[Lyd/l$f;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    if-ge v1, v0, :cond_1

    .line 6
    .line 7
    aget-object v2, p0, v1

    .line 8
    .line 9
    iget-object v3, v2, Lyd/l$f;->a:Ljava/lang/Class;

    .line 10
    .line 11
    if-ne v3, p1, :cond_0

    .line 12
    .line 13
    iget-object p0, v2, Lyd/l$f;->b:Lod/l;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method
