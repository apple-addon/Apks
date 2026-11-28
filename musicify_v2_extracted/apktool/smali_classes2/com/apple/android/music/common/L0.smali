.class public final Lcom/apple/android/music/common/L0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/g<",
        "Ljava/lang/Throwable;",
        "Lcom/apple/android/music/common/O0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/O0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/O0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/L0;->a:Lcom/apple/android/music/common/O0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/L0;->a:Lcom/apple/android/music/common/O0;

    .line 5
    .line 6
    iput-boolean p1, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 7
    .line 8
    return-object p0
.end method
