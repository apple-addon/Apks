.class public Lk8/k$c;
.super Lk8/k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk8/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lk8/k<",
        "Ll8/d;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>([B)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lk8/k;-><init>([B)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lk8/k$c;->j()Lk8/l$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public i()Ll8/n;
    .locals 1

    .line 1
    sget-object v0, Ll8/n;->c:Ll8/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()Lk8/l$c;
    .locals 1

    .line 1
    new-instance v0, Lk8/l$c;

    .line 2
    .line 3
    invoke-direct {v0}, Lk8/l$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
