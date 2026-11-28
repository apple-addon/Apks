.class public final LOc/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LOc/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LOc/g$d;,
        LOc/g$c;,
        LOc/g$b;,
        LOc/g$e;,
        LOc/g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LOc/r<",
        "Ljava/io/File;",
        "TData;>;"
    }
.end annotation


# instance fields
.field public final a:LOc/g$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LOc/g$d<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LOc/g$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LOc/g$d<",
            "TData;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LOc/g;->a:LOc/g$d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Ljava/io/File;

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0
.end method

.method public final b(Ljava/lang/Object;IILIc/i;)LOc/r$a;
    .locals 0

    .line 1
    check-cast p1, Ljava/io/File;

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
    new-instance p4, LOc/g$c;

    .line 11
    .line 12
    iget-object p0, p0, LOc/g;->a:LOc/g$d;

    .line 13
    .line 14
    invoke-direct {p4, p1, p0}, LOc/g$c;-><init>(Ljava/io/File;LOc/g$d;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p2, p3, p4}, LOc/r$a;-><init>(LIc/f;Lcom/bumptech/glide/load/data/d;)V

    .line 18
    .line 19
    .line 20
    return-object p2
.end method
