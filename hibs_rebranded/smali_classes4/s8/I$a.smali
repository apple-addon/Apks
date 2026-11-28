.class public Ls8/I$a;
.super Ls8/I;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls8/I;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls8/I<",
        "Lt8/o;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>([B)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ls8/I;-><init>([B)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls8/I$a;->j()Ls8/K$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public i()Ll8/a;
    .locals 1

    .line 1
    sget-object v0, Ll8/a;->d:Ll8/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()Ls8/K$a;
    .locals 1

    .line 1
    new-instance v0, Ls8/K$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ls8/K$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
