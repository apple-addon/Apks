.class public final Lׅ/vd0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final A:[B

.field public final B:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;[B)V
    .locals 1

    .line 1
    const-string v0, "bytes"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lׅ/vd0;->B:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p2, p0, Lׅ/vd0;->A:[B

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 0

    .line 1
    return-void
.end method
