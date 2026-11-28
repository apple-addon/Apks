.class public final synthetic Lcom/google/android/gms/internal/cast/j1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/g;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/internal/cast/v1;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:Landroid/content/SharedPreferences;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/cast/v1;Ljava/lang/String;ILandroid/content/SharedPreferences;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/j1;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/cast/j1;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lcom/google/android/gms/internal/cast/j1;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/google/android/gms/internal/cast/j1;->d:Landroid/content/SharedPreferences;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final synthetic onSuccess(Ljava/lang/Object;)V
    .locals 9

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Landroid/os/Bundle;

    .line 3
    .line 4
    iget-object v2, p0, Lcom/google/android/gms/internal/cast/j1;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 5
    .line 6
    iget-object p1, v2, Lcom/google/android/gms/internal/cast/v1;->a:Lce/j;

    .line 7
    .line 8
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v5, p0, Lcom/google/android/gms/internal/cast/j1;->b:Ljava/lang/String;

    .line 12
    .line 13
    iget v0, p0, Lcom/google/android/gms/internal/cast/j1;->c:I

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    const-class v6, Lce/e;

    .line 17
    .line 18
    const/4 v3, 0x2

    .line 19
    iget-object v7, v2, Lcom/google/android/gms/internal/cast/v1;->b:Lcom/google/android/gms/internal/cast/d0;

    .line 20
    .line 21
    if-eq v0, v1, :cond_0

    .line 22
    .line 23
    if-ne v0, v3, :cond_1

    .line 24
    .line 25
    move v0, v3

    .line 26
    :cond_0
    new-instance v1, Lcom/google/android/gms/internal/cast/G6;

    .line 27
    .line 28
    iget-object v8, v2, Lcom/google/android/gms/internal/cast/v1;->c:Lcom/google/android/gms/internal/cast/F;

    .line 29
    .line 30
    invoke-direct {v1, v2, v8, v5}, Lcom/google/android/gms/internal/cast/G6;-><init>(Lcom/google/android/gms/internal/cast/v1;Lcom/google/android/gms/internal/cast/F;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    new-instance v8, LMf/c;

    .line 34
    .line 35
    invoke-direct {v8, v1}, LMf/c;-><init>(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v8, v6}, Lce/j;->a(Lce/k;Ljava/lang/Class;)V

    .line 39
    .line 40
    .line 41
    if-eqz v7, :cond_1

    .line 42
    .line 43
    new-instance v8, Lcom/google/android/gms/internal/cast/k6;

    .line 44
    .line 45
    invoke-direct {v8, v1}, Lcom/google/android/gms/internal/cast/k6;-><init>(Lcom/google/android/gms/internal/cast/G6;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v7, v8}, Lcom/google/android/gms/internal/cast/d0;->a(Lce/m;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    const/4 v1, 0x1

    .line 52
    if-eq v0, v1, :cond_2

    .line 53
    .line 54
    if-ne v0, v3, :cond_3

    .line 55
    .line 56
    :cond_2
    new-instance v0, Lcom/google/android/gms/internal/cast/f2;

    .line 57
    .line 58
    iget-object v3, v2, Lcom/google/android/gms/internal/cast/v1;->c:Lcom/google/android/gms/internal/cast/F;

    .line 59
    .line 60
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/j1;->d:Landroid/content/SharedPreferences;

    .line 61
    .line 62
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/cast/f2;-><init>(Landroid/content/SharedPreferences;Lcom/google/android/gms/internal/cast/v1;Lcom/google/android/gms/internal/cast/F;Landroid/os/Bundle;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    new-instance p0, Lcom/google/android/gms/internal/cast/F1;

    .line 66
    .line 67
    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/cast/F1;-><init>(Lcom/google/android/gms/internal/cast/f2;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, p0, v6}, Lce/j;->a(Lce/k;Ljava/lang/Class;)V

    .line 71
    .line 72
    .line 73
    if-eqz v7, :cond_3

    .line 74
    .line 75
    new-instance p0, Lcom/google/android/gms/internal/cast/R1;

    .line 76
    .line 77
    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/cast/R1;-><init>(Lcom/google/android/gms/internal/cast/f2;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v7, p0}, Lcom/google/android/gms/internal/cast/d0;->a(Lce/m;)V

    .line 81
    .line 82
    .line 83
    :cond_3
    return-void
.end method
