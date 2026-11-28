.class public interface abstract Lcom/google/android/gms/internal/measurement/q;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final A:Lcom/google/android/gms/internal/measurement/k;

.field public static final B:Lcom/google/android/gms/internal/measurement/k;

.field public static final C:Lcom/google/android/gms/internal/measurement/h;

.field public static final D:Lcom/google/android/gms/internal/measurement/h;

.field public static final E:Lcom/google/android/gms/internal/measurement/s;

.field public static final v:Lcom/google/android/gms/internal/measurement/x;

.field public static final w:Lcom/google/android/gms/internal/measurement/o;

.field public static final z:Lcom/google/android/gms/internal/measurement/k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/x;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 7
    .line 8
    new-instance v0, Lcom/google/android/gms/internal/measurement/o;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/google/android/gms/internal/measurement/q;->w:Lcom/google/android/gms/internal/measurement/o;

    .line 14
    .line 15
    new-instance v0, Lcom/google/android/gms/internal/measurement/k;

    .line 16
    .line 17
    const-string v1, "continue"

    .line 18
    .line 19
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/k;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lcom/google/android/gms/internal/measurement/q;->z:Lcom/google/android/gms/internal/measurement/k;

    .line 23
    .line 24
    new-instance v0, Lcom/google/android/gms/internal/measurement/k;

    .line 25
    .line 26
    const-string v1, "break"

    .line 27
    .line 28
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/k;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sput-object v0, Lcom/google/android/gms/internal/measurement/q;->A:Lcom/google/android/gms/internal/measurement/k;

    .line 32
    .line 33
    new-instance v0, Lcom/google/android/gms/internal/measurement/k;

    .line 34
    .line 35
    const-string v1, "return"

    .line 36
    .line 37
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/k;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/google/android/gms/internal/measurement/q;->B:Lcom/google/android/gms/internal/measurement/k;

    .line 41
    .line 42
    new-instance v0, Lcom/google/android/gms/internal/measurement/h;

    .line 43
    .line 44
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 45
    .line 46
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/h;-><init>(Ljava/lang/Boolean;)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/google/android/gms/internal/measurement/q;->C:Lcom/google/android/gms/internal/measurement/h;

    .line 50
    .line 51
    new-instance v0, Lcom/google/android/gms/internal/measurement/h;

    .line 52
    .line 53
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 54
    .line 55
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/h;-><init>(Ljava/lang/Boolean;)V

    .line 56
    .line 57
    .line 58
    sput-object v0, Lcom/google/android/gms/internal/measurement/q;->D:Lcom/google/android/gms/internal/measurement/h;

    .line 59
    .line 60
    new-instance v0, Lcom/google/android/gms/internal/measurement/s;

    .line 61
    .line 62
    const-string v1, ""

    .line 63
    .line 64
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/s;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    sput-object v0, Lcom/google/android/gms/internal/measurement/q;->E:Lcom/google/android/gms/internal/measurement/s;

    .line 68
    .line 69
    return-void
.end method


# virtual methods
.method public abstract c()Lcom/google/android/gms/internal/measurement/q;
.end method

.method public abstract d()Ljava/lang/Double;
.end method

.method public abstract e()Ljava/lang/String;
.end method

.method public abstract f()Ljava/lang/Boolean;
.end method

.method public abstract g()Ljava/util/Iterator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/google/android/gms/internal/measurement/q;",
            ">;"
        }
    .end annotation
.end method

.method public abstract r(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/m2;Ljava/util/ArrayList;)Lcom/google/android/gms/internal/measurement/q;
.end method
