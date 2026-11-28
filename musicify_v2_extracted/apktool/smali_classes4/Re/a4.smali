.class public final LRe/a4;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LRe/B2;

.field public final d:Lcom/google/android/gms/internal/measurement/S1;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/String;LRe/B2;)V
    .locals 2

    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    const/4 v1, 0x0

    invoke-direct {p0, p1, v0, p2, v1}, LRe/a4;-><init>(Ljava/lang/String;Ljava/util/Map;LRe/B2;Lcom/google/android/gms/internal/measurement/S1;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/Map;LRe/B2;Lcom/google/android/gms/internal/measurement/S1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "LRe/B2;",
            "Lcom/google/android/gms/internal/measurement/S1;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LRe/a4;->a:Ljava/lang/String;

    .line 4
    iput-object p2, p0, LRe/a4;->b:Ljava/util/Map;

    .line 5
    iput-object p3, p0, LRe/a4;->c:LRe/B2;

    .line 6
    iput-object p4, p0, LRe/a4;->d:Lcom/google/android/gms/internal/measurement/S1;

    return-void
.end method
