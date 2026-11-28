.class public final LI/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LI/y;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LI/y<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LI/G;


# direct methods
.method public constructor <init>(LI/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/z;->a:LI/G;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()LI/q1;
    .locals 1

    .line 1
    new-instance v0, LI/q1;

    .line 2
    .line 3
    iget-object p0, p0, LI/z;->a:LI/G;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LI/q1;-><init>(LI/G;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
