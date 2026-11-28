.class public final Lׅ/ja1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Lokio/ByteString;

.field public final В:I


# direct methods
.method public constructor <init>(Lokio/ByteString;I)V
    .locals 1

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput p2, p0, Lׅ/ja1;->В:I

    .line 10
    .line 11
    iput-object p1, p0, Lׅ/ja1;->B:Lokio/ByteString;

    .line 12
    .line 13
    return-void
.end method
