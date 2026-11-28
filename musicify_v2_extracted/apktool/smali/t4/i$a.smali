.class public final Lt4/i$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt4/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/util/UUID;

.field public final b:I

.field public final c:[B


# direct methods
.method public constructor <init>(Ljava/util/UUID;I[B[Ljava/util/UUID;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt4/i$a;->a:Ljava/util/UUID;

    .line 5
    .line 6
    iput p2, p0, Lt4/i$a;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lt4/i$a;->c:[B

    .line 9
    .line 10
    return-void
.end method
