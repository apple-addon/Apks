.class public abstract Lz0/C;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lz0/i0;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Loi/a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lz0/i0;

    invoke-direct {v0, p1}, Lz0/i0;-><init>(Loi/a;)V

    iput-object v0, p0, Lz0/C;->a:Lz0/i0;

    return-void
.end method


# virtual methods
.method public a()Lz0/I1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/I1<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lz0/C;->a:Lz0/i0;

    .line 2
    .line 3
    return-object p0
.end method
