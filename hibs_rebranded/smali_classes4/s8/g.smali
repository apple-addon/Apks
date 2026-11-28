.class public Ls8/g;
.super Ls8/i;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls8/i<",
        "Ls8/h;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:S = 0xbs


# direct methods
.method public constructor <init>([BII)V
    .locals 1

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    invoke-direct {p0, v0, p1, p2, p3}, Ls8/i;-><init>(S[BII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls8/g;->h()Ls8/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Ls8/h;
    .locals 1

    .line 1
    new-instance v0, Ls8/h;

    .line 2
    .line 3
    invoke-direct {v0}, Ls8/h;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
