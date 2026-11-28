.class public Lx8/b$c;
.super Lx8/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx8/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lx8/b<",
        "Lx8/j$c;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lx8/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic g()Lx8/j;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lx8/b$c;->j()Lx8/j$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Lx8/a;
    .locals 1

    .line 1
    sget-object v0, Lx8/a;->d:Lx8/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()Lx8/j$c;
    .locals 1

    .line 1
    new-instance v0, Lx8/j$c;

    .line 2
    .line 3
    invoke-direct {v0}, Lx8/j$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
