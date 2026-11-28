.class public final Lge/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbe/e$a;


# instance fields
.field public final a:Lcom/google/android/gms/common/api/Status;

.field public final b:Lbe/d;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Z


# direct methods
.method public constructor <init>(Lcom/google/android/gms/common/api/Status;Lbe/d;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lge/E;->a:Lcom/google/android/gms/common/api/Status;

    .line 5
    .line 6
    iput-object p2, p0, Lge/E;->b:Lbe/d;

    .line 7
    .line 8
    iput-object p3, p0, Lge/E;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lge/E;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-boolean p5, p0, Lge/E;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final L()Lbe/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lge/E;->b:Lbe/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Lcom/google/android/gms/common/api/Status;
    .locals 0

    .line 1
    iget-object p0, p0, Lge/E;->a:Lcom/google/android/gms/common/api/Status;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lge/E;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lge/E;->e:Z

    .line 2
    .line 3
    return p0
.end method

.method public final r()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lge/E;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
