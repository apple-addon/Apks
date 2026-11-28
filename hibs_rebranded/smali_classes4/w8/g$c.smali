.class public Lw8/g$c;
.super Lw8/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw8/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lw8/g<",
        "Lx8/e;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lw8/g;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic i()Lx8/i;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw8/g$c;->l()Lx8/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public k()Lx8/k;
    .locals 1

    .line 1
    sget-object v0, Lx8/k;->d:Lx8/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Lx8/e;
    .locals 1

    .line 1
    new-instance v0, Lx8/e;

    .line 2
    .line 3
    invoke-direct {v0}, Lx8/e;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
