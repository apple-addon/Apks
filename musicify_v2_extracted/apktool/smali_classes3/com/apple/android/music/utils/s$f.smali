.class public final Lcom/apple/android/music/utils/s$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/utils/s;->f(Lcom/apple/android/music/utils/s$a;JZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/g;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/utils/s;

.field public final synthetic b:Lcom/apple/android/music/utils/s$a;

.field public final synthetic c:J

.field public final synthetic d:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/utils/s;Lcom/apple/android/music/utils/s$a;JZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/s$f;->a:Lcom/apple/android/music/utils/s;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/utils/s$f;->b:Lcom/apple/android/music/utils/s$a;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/utils/s$f;->c:J

    .line 9
    .line 10
    iput-boolean p5, p0, Lcom/apple/android/music/utils/s$f;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/utils/s;->c:Lcom/apple/android/music/utils/s$b;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_2

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/utils/s$f;->a:Lcom/apple/android/music/utils/s;

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/utils/s;->a:LHh/i;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-static {p0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_1
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 30
    .line 31
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->p:LXh/c;

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance v0, Lcom/apple/android/music/utils/t;

    .line 42
    .line 43
    iget-wide v3, p0, Lcom/apple/android/music/utils/s$f;->c:J

    .line 44
    .line 45
    iget-boolean v5, p0, Lcom/apple/android/music/utils/s$f;->d:Z

    .line 46
    .line 47
    iget-object v1, p0, Lcom/apple/android/music/utils/s$f;->a:Lcom/apple/android/music/utils/s;

    .line 48
    .line 49
    iget-object v2, p0, Lcom/apple/android/music/utils/s$f;->b:Lcom/apple/android/music/utils/s$a;

    .line 50
    .line 51
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/utils/t;-><init>(Lcom/apple/android/music/utils/s;Lcom/apple/android/music/utils/s$a;JZ)V

    .line 52
    .line 53
    .line 54
    sget-object p0, LFh/a;->e:LFh/a$j;

    .line 55
    .line 56
    invoke-virtual {p1, v0, p0}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 57
    .line 58
    .line 59
    const/4 p0, 0x1

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    const/4 p0, 0x0

    .line 62
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method
