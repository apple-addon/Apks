.class public final LO3/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO3/o$b;


# instance fields
.field public final a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO3/i;->a:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LO3/o$a;)LO3/o;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p0, p0, LO3/i;->a:Landroid/content/Context;

    .line 9
    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v0, "com.amazon.hardware.tv_screen"

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    :goto_0
    iget-object p0, p1, LO3/o$a;->c:Lz3/r;

    .line 25
    .line 26
    iget-object p0, p0, Lz3/r;->o:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {p0}, Lz3/A;->h(Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    new-instance v0, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    const-string v1, "Creating an asynchronous MediaCodec adapter for track type "

    .line 35
    .line 36
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p0}, LC3/d0;->D(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {v0}, LC3/x;->f(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance v0, LO3/e$a;

    .line 54
    .line 55
    new-instance v1, LO3/c;

    .line 56
    .line 57
    invoke-direct {v1, p0}, LO3/c;-><init>(I)V

    .line 58
    .line 59
    .line 60
    new-instance v2, LO3/d;

    .line 61
    .line 62
    invoke-direct {v2, p0}, LO3/d;-><init>(I)V

    .line 63
    .line 64
    .line 65
    invoke-direct {v0, v1, v2}, LO3/e$a;-><init>(LO3/c;LO3/d;)V

    .line 66
    .line 67
    .line 68
    const/4 p0, 0x1

    .line 69
    iput-boolean p0, v0, LO3/e$a;->c:Z

    .line 70
    .line 71
    invoke-virtual {v0, p1}, LO3/e$a;->b(LO3/o$a;)LO3/e;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0

    .line 76
    :cond_1
    new-instance p0, LO3/A$a;

    .line 77
    .line 78
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, p1}, LO3/A$a;->a(LO3/o$a;)LO3/o;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    return-object p0
.end method
