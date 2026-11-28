.class public Ls8/E$a;
.super Ls8/E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls8/E;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls8/E<",
        "Lt8/n;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>([BIII)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Ls8/E;-><init>([BIII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls8/E$a;->i()Ls8/F$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Lt8/c;
    .locals 1

    .line 1
    sget-object v0, Lt8/c;->d:Lt8/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()Ls8/F$a;
    .locals 1

    .line 1
    new-instance v0, Ls8/F$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ls8/F$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
