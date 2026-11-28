.class public Lw8/f$b;
.super Lw8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw8/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lw8/f<",
        "Lx8/d;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(LD8/d$b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lw8/f;-><init>(LD8/d$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw8/f$b;->i()Lw8/g$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Lx8/k;
    .locals 1

    .line 1
    sget-object v0, Lx8/k;->c:Lx8/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()Lw8/g$b;
    .locals 1

    .line 1
    new-instance v0, Lw8/g$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lw8/g$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
