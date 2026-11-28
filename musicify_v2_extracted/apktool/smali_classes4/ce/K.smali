.class public final Lce/K;
.super Lce/G;
.source "MusicApp"


# instance fields
.field public final f:Lce/k;

.field public final g:Ljava/lang/Class;


# direct methods
.method public constructor <init>(Lce/k;Ljava/lang/Class;)V
    .locals 1

    .line 1
    const-string v0, "com.google.android.gms.cast.framework.ISessionManagerListener"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/cast/I;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lce/K;->f:Lce/k;

    .line 7
    .line 8
    iput-object p2, p0, Lce/K;->g:Ljava/lang/Class;

    .line 9
    .line 10
    return-void
.end method
