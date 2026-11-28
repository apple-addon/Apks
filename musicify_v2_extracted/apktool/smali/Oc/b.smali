.class public final LOc/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LOc/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LOc/b$b;,
        LOc/b$c;,
        LOc/b$d;,
        LOc/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LOc/r<",
        "[BTData;>;"
    }
.end annotation


# instance fields
.field public final a:LOc/b$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LOc/b$b<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LOc/b$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LOc/b$b<",
            "TData;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LOc/b;->a:LOc/b$b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, [B

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0
.end method

.method public final b(Ljava/lang/Object;IILIc/i;)LOc/r$a;
    .locals 0

    .line 1
    check-cast p1, [B

    .line 2
    .line 3
    new-instance p2, LOc/r$a;

    .line 4
    .line 5
    new-instance p3, Ldd/d;

    .line 6
    .line 7
    invoke-direct {p3, p1}, Ldd/d;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance p4, LOc/b$c;

    .line 11
    .line 12
    iget-object p0, p0, LOc/b;->a:LOc/b$b;

    .line 13
    .line 14
    invoke-direct {p4, p1, p0}, LOc/b$c;-><init>([BLOc/b$b;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p2, p3, p4}, LOc/r$a;-><init>(LIc/f;Lcom/bumptech/glide/load/data/d;)V

    .line 18
    .line 19
    .line 20
    return-object p2
.end method
