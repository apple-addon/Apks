.class public final LPc/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LOc/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LPc/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LOc/r<",
        "Ljava/net/URL;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LOc/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LOc/r<",
            "LOc/j;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LOc/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LOc/r<",
            "LOc/j;",
            "Ljava/io/InputStream;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LPc/f;->a:LOc/r;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Ljava/net/URL;

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0
.end method

.method public final b(Ljava/lang/Object;IILIc/i;)LOc/r$a;
    .locals 1

    .line 1
    check-cast p1, Ljava/net/URL;

    .line 2
    .line 3
    new-instance v0, LOc/j;

    .line 4
    .line 5
    invoke-direct {v0, p1}, LOc/j;-><init>(Ljava/net/URL;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LPc/f;->a:LOc/r;

    .line 9
    .line 10
    invoke-interface {p0, v0, p2, p3, p4}, LOc/r;->b(Ljava/lang/Object;IILIc/i;)LOc/r$a;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method
