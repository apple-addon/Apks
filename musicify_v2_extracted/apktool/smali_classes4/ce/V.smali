.class public final Lce/V;
.super Lce/p;
.source "MusicApp"


# instance fields
.field public final synthetic f:Lce/e;


# direct methods
.method public constructor <init>(Lce/e;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lce/V;->f:Lce/e;

    .line 5
    .line 6
    const-string p1, "com.google.android.gms.cast.framework.ICastConnectionController"

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/cast/I;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
