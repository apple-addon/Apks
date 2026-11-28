.class public Ls8/K$c;
.super Ls8/K;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls8/K;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls8/K<",
        "Lt8/q;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ls8/K;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic i()Le8/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls8/K$c;->l()Lt8/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public k()Ll8/a;
    .locals 1

    .line 1
    sget-object v0, Ll8/a;->b:Ll8/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Lt8/q;
    .locals 1

    .line 1
    new-instance v0, Lt8/q;

    .line 2
    .line 3
    invoke-direct {v0}, Lt8/q;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
