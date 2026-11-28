.class public final LK4/d$d;
.super Ld/b;
.source "MusicApp"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "RestrictedApi"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK4/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public final d:Landroid/os/Bundle;

.field public final e:LJ4/z;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/os/Bundle;LJ4/z;LK4/d$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p4}, Ld/b;-><init>(LK4/d$a;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LK4/d$d;->d:Landroid/os/Bundle;

    .line 5
    .line 6
    iput-object p3, p0, LK4/d$d;->e:LJ4/z;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(ILandroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, LK4/d$d;->e:LJ4/z;

    .line 2
    .line 3
    invoke-static {p2}, LC3/d0;->n(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v1, -0x1

    .line 8
    iget-object p0, p0, LK4/d$d;->d:Landroid/os/Bundle;

    .line 9
    .line 10
    if-eq p1, v1, :cond_4

    .line 11
    .line 12
    if-eqz p1, :cond_3

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eq p1, v0, :cond_0

    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v1, "Unknown result code: "

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string p1, " (extras="

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p0, ", resultData="

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p0, ")"

    .line 44
    .line 45
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_0
    if-nez p0, :cond_1

    .line 57
    .line 58
    sget-object p0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 59
    .line 60
    :cond_1
    if-nez p2, :cond_2

    .line 61
    .line 62
    sget-object p0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 63
    .line 64
    :cond_2
    return-void

    .line 65
    :cond_3
    new-instance p1, Landroid/os/Bundle;

    .line 66
    .line 67
    invoke-direct {p1, p0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, p2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 71
    .line 72
    .line 73
    new-instance p0, LJ4/v4;

    .line 74
    .line 75
    const/4 p2, 0x0

    .line 76
    invoke-direct {p0, p2, p1}, LJ4/v4;-><init>(ILandroid/os/Bundle;)V

    .line 77
    .line 78
    .line 79
    iget-object p1, v0, LJ4/z;->a:LZf/v;

    .line 80
    .line 81
    invoke-virtual {p1, p0}, LZf/b;->l(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_4
    invoke-virtual {v0, p0, p2}, LJ4/z;->a(Landroid/os/Bundle;Landroid/os/Bundle;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method
