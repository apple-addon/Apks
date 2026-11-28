.class public final Lde/N;
.super Lde/I;
.source "MusicApp"


# instance fields
.field public final synthetic f:Lde/c;


# direct methods
.method public constructor <init>(Lde/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lde/N;->f:Lde/c;

    .line 2
    .line 3
    const-string p1, "com.google.android.gms.cast.framework.media.IImagePicker"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/cast/I;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final e()Lve/a;
    .locals 1

    .line 1
    new-instance v0, Lve/b;

    .line 2
    .line 3
    iget-object p0, p0, Lde/N;->f:Lde/c;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lve/b;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
