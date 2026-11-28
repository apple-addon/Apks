.class public Ls8/O$a;
.super Ls8/O;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls8/O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls8/O<",
        "Lt8/B;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ls8/O;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic i()Le8/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls8/O$a;->l()Lt8/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public k()Lt8/D;
    .locals 1

    .line 1
    sget-object v0, Lt8/D;->b:Lt8/D;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Lt8/B;
    .locals 1

    .line 1
    new-instance v0, Lt8/B;

    .line 2
    .line 3
    invoke-direct {v0}, Lt8/B;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
