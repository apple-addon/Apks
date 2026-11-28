.class public final Lcom/google/android/gms/internal/cast/b7;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/f;


# static fields
.field public static final b:Lcom/google/android/gms/internal/cast/b2;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/cast/b2;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/cast/b7;->b:Lcom/google/android/gms/internal/cast/b2;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 2
    new-instance v0, Lcom/google/android/gms/internal/cast/a7;

    sget v1, Lcom/google/android/gms/internal/cast/m6;->a:I

    const/4 v1, 0x2

    new-array v1, v1, [Lcom/google/android/gms/internal/cast/h7;

    sget-object v2, Lcom/google/android/gms/internal/cast/F6;->a:Lcom/google/android/gms/internal/cast/F6;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    sget-object v2, Lcom/google/android/gms/internal/cast/b7;->b:Lcom/google/android/gms/internal/cast/b2;

    const/4 v3, 0x1

    aput-object v2, v1, v3

    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/cast/a7;-><init>([Lcom/google/android/gms/internal/cast/h7;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    sget-object v1, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    iput-object v0, p0, Lcom/google/android/gms/internal/cast/b7;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/android/gms/internal/cast/d0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/cast/b7;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public onFailure(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/b7;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/google/android/gms/internal/cast/d0;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    new-array p1, p1, [Ljava/lang/Object;

    .line 10
    .line 11
    sget-object v0, Lcom/google/android/gms/internal/cast/d0;->j:Lge/b;

    .line 12
    .line 13
    const-string v1, "Fail to store SessionState"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const/16 p1, 0x64

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/cast/d0;->c(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
