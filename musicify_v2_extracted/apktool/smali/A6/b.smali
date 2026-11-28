.class public final LA6/b;
.super Ljava/lang/Exception;
.source "MusicApp"


# instance fields
.field public final a:Lcom/apple/android/medialibrary/results/SVMediaError;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 4
    new-instance p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    invoke-direct {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>()V

    iput-object p1, p0, LA6/b;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 2
    iput-object p2, p0, LA6/b;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    return-void
.end method
