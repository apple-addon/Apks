.class public final Lׅ/ym2;
.super Lׅ/de2;
.source "_"


# instance fields
.field public final synthetic X:Lׅ/ed;


# direct methods
.method public constructor <init>(Lׅ/ed;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/ym2;->X:Lׅ/ed;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3}, Lׅ/de2;-><init>(Lׅ/ed;ILandroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final B(Lcom/google/android/gms/common/ConnectionResult;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ym2;->X:Lׅ/ed;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ed;->у:Lׅ/dd;

    .line 4
    .line 5
    invoke-interface {v1, p1}, Lׅ/dd;->B(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lׅ/ed;->P(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final В()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ym2;->X:Lׅ/ed;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ed;->у:Lׅ/dd;

    .line 4
    .line 5
    sget-object v1, Lcom/google/android/gms/common/ConnectionResult;->y:Lcom/google/android/gms/common/ConnectionResult;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lׅ/dd;->B(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    return v0
.end method
