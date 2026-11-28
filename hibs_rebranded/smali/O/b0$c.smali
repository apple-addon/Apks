.class public LO/b0$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO/b0$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO/b0;->i(LL/f$d;IZ)LL/f$e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LO/b0$d<",
        "LL/f$e;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LO/b0;


# direct methods
.method public constructor <init>(LO/b0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO/b0$c;->a:LO/b0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, LL/f$e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LO/b0$c;->d(LL/f$e;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, LL/f$e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LO/b0$c;->c(LL/f$e;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public c(LL/f$e;)I
    .locals 0

    .line 1
    invoke-virtual {p1}, LL/f$e;->e()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public d(LL/f$e;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, LL/f$e;->f()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
