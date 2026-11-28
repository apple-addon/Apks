.class public Lr5/f$a;
.super Ls5/h;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr5/f;->r(Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic m:Ljava/io/File;

.field public final synthetic n:Ljava/lang/String;

.field public final synthetic o:Lr5/f;


# direct methods
.method public constructor <init>(Lr5/f;Ljava/io/File;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr5/f$a;->o:Lr5/f;

    .line 2
    .line 3
    iput-object p2, p0, Lr5/f$a;->m:Ljava/io/File;

    .line 4
    .line 5
    iput-object p3, p0, Lr5/f$a;->n:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ls5/h;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public f(JJFF)V
    .locals 3

    .line 1
    new-instance p3, Landroid/os/Message;

    .line 2
    .line 3
    invoke-direct {p3}, Landroid/os/Message;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p4, 0x2

    .line 7
    iput p4, p3, Landroid/os/Message;->what:I

    .line 8
    .line 9
    iget-object p4, p0, Lr5/f$a;->o:Lr5/f;

    .line 10
    .line 11
    invoke-static {p4}, Lr5/f;->a(Lr5/f;)J

    .line 12
    .line 13
    .line 14
    move-result-wide p4

    .line 15
    const-wide/16 v0, 0x0

    .line 16
    .line 17
    cmp-long v2, p4, v0

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    iget-object p4, p0, Lr5/f$a;->o:Lr5/f;

    .line 22
    .line 23
    invoke-static {p4}, Lr5/f;->b(Lr5/f;)J

    .line 24
    .line 25
    .line 26
    move-result-wide p4

    .line 27
    add-long/2addr p1, p4

    .line 28
    const-wide/16 p4, 0x3e8

    .line 29
    .line 30
    mul-long p1, p1, p4

    .line 31
    .line 32
    iget-object p4, p0, Lr5/f$a;->o:Lr5/f;

    .line 33
    .line 34
    invoke-static {p4}, Lr5/f;->a(Lr5/f;)J

    .line 35
    .line 36
    .line 37
    move-result-wide p4

    .line 38
    div-long/2addr p1, p4

    .line 39
    long-to-int p2, p1

    .line 40
    iput p2, p3, Landroid/os/Message;->arg1:I

    .line 41
    .line 42
    :cond_0
    float-to-int p1, p6

    .line 43
    mul-int/lit16 p1, p1, 0x3e8

    .line 44
    .line 45
    div-int/lit16 p1, p1, 0x400

    .line 46
    .line 47
    iput p1, p3, Landroid/os/Message;->arg2:I

    .line 48
    .line 49
    iget-object p1, p0, Lr5/f$a;->m:Ljava/io/File;

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p3, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 56
    .line 57
    iget-object p1, p0, Lr5/f$a;->o:Lr5/f;

    .line 58
    .line 59
    iget-object p2, p0, Lr5/f$a;->n:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {p1, p2}, Lr5/f;->k(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_1

    .line 66
    .line 67
    iget-object p1, p0, Lr5/f$a;->o:Lr5/f;

    .line 68
    .line 69
    invoke-static {p1}, Lr5/f;->c(Lr5/f;)Landroid/os/Handler;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p1, p3}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 74
    .line 75
    .line 76
    :cond_1
    iget-object p1, p0, Lr5/f$a;->o:Lr5/f;

    .line 77
    .line 78
    const/4 p2, 0x4

    .line 79
    const/4 p3, 0x1

    .line 80
    invoke-static {p1, p2, p3}, Lr5/f;->d(Lr5/f;IZ)V

    .line 81
    .line 82
    .line 83
    return-void
.end method
