.class public final Lׅ/mr2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/ti1;


# instance fields
.field public final A:Lcom/google/android/gms/cast/ApplicationMetadata;

.field public final B:Lcom/google/android/gms/common/api/Status;

.field public final X:Ljava/lang/String;

.field public final x:Ljava/lang/String;

.field public final y:Z


# direct methods
.method public constructor <init>(Lcom/google/android/gms/common/api/Status;Lcom/google/android/gms/cast/ApplicationMetadata;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/mr2;->B:Lcom/google/android/gms/common/api/Status;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/mr2;->A:Lcom/google/android/gms/cast/ApplicationMetadata;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/mr2;->X:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/mr2;->x:Ljava/lang/String;

    .line 11
    .line 12
    iput-boolean p5, p0, Lׅ/mr2;->y:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final getStatus()Lcom/google/android/gms/common/api/Status;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mr2;->B:Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    return-object v0
.end method
