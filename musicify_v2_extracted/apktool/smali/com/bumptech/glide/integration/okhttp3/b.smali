.class public final Lcom/bumptech/glide/integration/okhttp3/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LOc/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/bumptech/glide/integration/okhttp3/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LOc/r<",
        "LOc/j;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljk/y;


# direct methods
.method public constructor <init>(Ljk/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/bumptech/glide/integration/okhttp3/b;->a:Ljk/y;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, LOc/j;

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0
.end method

.method public final b(Ljava/lang/Object;IILIc/i;)LOc/r$a;
    .locals 0

    .line 1
    check-cast p1, LOc/j;

    .line 2
    .line 3
    new-instance p2, LOc/r$a;

    .line 4
    .line 5
    new-instance p3, LHc/a;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/bumptech/glide/integration/okhttp3/b;->a:Ljk/y;

    .line 8
    .line 9
    invoke-direct {p3, p0, p1}, LHc/a;-><init>(Ljk/y;LOc/j;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p2, p1, p3}, LOc/r$a;-><init>(LIc/f;Lcom/bumptech/glide/load/data/d;)V

    .line 13
    .line 14
    .line 15
    return-object p2
.end method
