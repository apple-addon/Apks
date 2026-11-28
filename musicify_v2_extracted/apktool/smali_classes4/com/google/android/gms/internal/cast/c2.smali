.class public final Lcom/google/android/gms/internal/cast/c2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/gms/internal/cast/Y0;


# static fields
.field public static final a:Lcom/google/android/gms/internal/cast/c2;

.field public static final synthetic b:Lcom/google/android/gms/internal/cast/c2;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/cast/c2;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/cast/c2;->a:Lcom/google/android/gms/internal/cast/c2;

    .line 7
    .line 8
    new-instance v0, Lcom/google/android/gms/internal/cast/c2;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/google/android/gms/internal/cast/c2;->b:Lcom/google/android/gms/internal/cast/c2;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/cast/b;->v:Lge/b;

    .line 2
    .line 3
    sget-object p0, Lce/b;->n:Lge/b;

    .line 4
    .line 5
    const-string p0, "Must be called from the main thread."

    .line 6
    .line 7
    invoke-static {p0}, Lne/m;->d(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v0, Lce/b;->p:Lce/b;

    .line 11
    .line 12
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-static {p0}, Lne/m;->d(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, v0, Lce/b;->e:Lce/c;

    .line 19
    .line 20
    iget-object p0, p0, Lce/c;->a:Ljava/lang/String;

    .line 21
    .line 22
    return-object p0
.end method
