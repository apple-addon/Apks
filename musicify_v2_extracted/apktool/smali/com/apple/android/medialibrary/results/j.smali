.class public final Lcom/apple/android/medialibrary/results/j;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lcom/apple/android/medialibrary/results/SVMediaError;

.field public final b:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    invoke-direct {v0}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>()V

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lcom/apple/android/medialibrary/results/j;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError;Z)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/medialibrary/results/SVMediaError;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/medialibrary/results/j;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 4
    iput-boolean p2, p0, Lcom/apple/android/medialibrary/results/j;->b:Z

    return-void
.end method
