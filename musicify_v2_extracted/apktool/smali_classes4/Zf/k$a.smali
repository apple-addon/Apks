.class public abstract LZf/k$a;
.super LZf/k;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZf/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "LZf/k<",
        "TV;>;"
    }
.end annotation


# instance fields
.field public final a:LZf/b;


# direct methods
.method public constructor <init>(LZf/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZf/k$a;->a:LZf/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LZf/k$a;->a:LZf/b;

    .line 2
    .line 3
    return-object p0
.end method
