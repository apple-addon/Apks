.class public Ls8/F$a;
.super Ls8/F;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls8/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls8/F<",
        "Lt8/n;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ls8/F;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic i()Le8/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls8/F$a;->n()Lt8/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public k()Lt8/c;
    .locals 1

    .line 1
    sget-object v0, Lt8/c;->d:Lt8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Lt8/n;
    .locals 1

    .line 1
    new-instance v0, Lt8/n;

    .line 2
    .line 3
    invoke-direct {v0}, Lt8/n;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
