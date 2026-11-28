.class public final LRh/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "LAh/b;",
        ">;"
    }
.end annotation


# instance fields
.field public a:LAh/b;


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, LAh/b;

    .line 2
    .line 3
    iput-object p1, p0, LRh/d;->a:LAh/b;

    .line 4
    .line 5
    return-void
.end method
