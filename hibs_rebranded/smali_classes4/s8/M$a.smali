.class public Ls8/M$a;
.super Ls8/M;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls8/M;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls8/M<",
        "Lt8/u;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ls8/M;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic i()Le8/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls8/M$a;->l()Lt8/u;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public k()Lt8/j;
    .locals 1

    .line 1
    sget-object v0, Lt8/j;->b:Lt8/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Lt8/u;
    .locals 1

    .line 1
    new-instance v0, Lt8/u;

    .line 2
    .line 3
    invoke-direct {v0}, Lt8/u;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
