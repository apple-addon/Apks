.class public final Lׅ/qu;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final A:J

.field public final B:Ljava/lang/String;

.field public final X:Ljava/util/ArrayList;

.field public final synthetic x:Lׅ/uu;


# direct methods
.method public constructor <init>(Lׅ/uu;Ljava/lang/String;JLjava/util/ArrayList;[J)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "key"

    .line 5
    .line 6
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "lengths"

    .line 10
    .line 11
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lׅ/qu;->x:Lׅ/uu;

    .line 15
    .line 16
    iput-object p2, p0, Lׅ/qu;->B:Ljava/lang/String;

    .line 17
    .line 18
    iput-wide p3, p0, Lׅ/qu;->A:J

    .line 19
    .line 20
    iput-object p5, p0, Lׅ/qu;->X:Ljava/util/ArrayList;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/qu;->X:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    check-cast v3, Lokio/Source;

    .line 17
    .line 18
    invoke-static {v3}, Lׅ/tb2;->B(Ljava/io/Closeable;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method
