.class public Ls8/e;
.super Ls8/i;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls8/i<",
        "Ls8/f;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:S = 0x6s


# direct methods
.method public constructor <init>([BII)V
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-direct {p0, v0, p1, p2, p3}, Ls8/i;-><init>(S[BII)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls8/e;->h()Ls8/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Ls8/f;
    .locals 1

    .line 1
    new-instance v0, Ls8/f;

    .line 2
    .line 3
    invoke-direct {v0}, Ls8/f;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
