.class public abstract Lqd/g;
.super Lqd/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<CFG::",
        "Lqd/b;",
        "T:",
        "Lqd/g<",
        "TCFG;TT;>;>",
        "Lqd/f<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final j:Lqd/c$a;

.field public static final k:I

.field public static final l:I


# instance fields
.field public final d:Lud/C;

.field public final e:Lwd/h;

.field public final f:Lqd/e$a;

.field public final g:LBd/p;

.field public final h:Lqd/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lqd/c$a;->a:Lqd/c$a;

    .line 2
    .line 3
    sput-object v0, Lqd/g;->j:Lqd/c$a;

    .line 4
    .line 5
    const-class v0, Lod/n;

    .line 6
    .line 7
    invoke-static {v0}, Lqd/f;->a(Ljava/lang/Class;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    sput v0, Lqd/g;->k:I

    .line 12
    .line 13
    sget-object v0, Lod/n;->AUTO_DETECT_FIELDS:Lod/n;

    .line 14
    .line 15
    invoke-virtual {v0}, Lod/n;->e()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    sget-object v1, Lod/n;->AUTO_DETECT_GETTERS:Lod/n;

    .line 20
    .line 21
    invoke-virtual {v1}, Lod/n;->e()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    or-int/2addr v0, v1

    .line 26
    sget-object v1, Lod/n;->AUTO_DETECT_IS_GETTERS:Lod/n;

    .line 27
    .line 28
    invoke-virtual {v1}, Lod/n;->e()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    or-int/2addr v0, v1

    .line 33
    sget-object v1, Lod/n;->AUTO_DETECT_SETTERS:Lod/n;

    .line 34
    .line 35
    invoke-virtual {v1}, Lod/n;->e()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    or-int/2addr v0, v1

    .line 40
    sget-object v1, Lod/n;->AUTO_DETECT_CREATORS:Lod/n;

    .line 41
    .line 42
    invoke-virtual {v1}, Lod/n;->e()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    or-int/2addr v0, v1

    .line 47
    sput v0, Lqd/g;->l:I

    .line 48
    .line 49
    return-void
.end method

.method public constructor <init>(Lqd/a;Lwd/h;Lud/C;LBd/p;Lqd/d;)V
    .locals 1

    .line 1
    sget v0, Lqd/g;->k:I

    invoke-direct {p0, p1, v0}, Lqd/f;-><init>(Lqd/a;I)V

    .line 2
    iput-object p3, p0, Lqd/g;->d:Lud/C;

    .line 3
    iput-object p2, p0, Lqd/g;->e:Lwd/h;

    .line 4
    iput-object p4, p0, Lqd/g;->g:LBd/p;

    .line 5
    sget-object p1, Lqd/e$a;->c:Lqd/e$a;

    .line 6
    iput-object p1, p0, Lqd/g;->f:Lqd/e$a;

    .line 7
    iput-object p5, p0, Lqd/g;->h:Lqd/d;

    return-void
.end method

.method public constructor <init>(Lqd/g;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqd/g<",
            "TCFG;TT;>;I)V"
        }
    .end annotation

    .line 8
    invoke-direct {p0, p1, p2}, Lqd/f;-><init>(Lqd/g;I)V

    .line 9
    iget-object p2, p1, Lqd/g;->d:Lud/C;

    iput-object p2, p0, Lqd/g;->d:Lud/C;

    .line 10
    iget-object p2, p1, Lqd/g;->e:Lwd/h;

    iput-object p2, p0, Lqd/g;->e:Lwd/h;

    .line 11
    iget-object p2, p1, Lqd/g;->g:LBd/p;

    iput-object p2, p0, Lqd/g;->g:LBd/p;

    .line 12
    iget-object p2, p1, Lqd/g;->f:Lqd/e$a;

    iput-object p2, p0, Lqd/g;->f:Lqd/e$a;

    .line 13
    iget-object p1, p1, Lqd/g;->h:Lqd/d;

    iput-object p1, p0, Lqd/g;->h:Lqd/d;

    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Class;)Lhd/i$d;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lhd/i$d;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lqd/g;->h:Lqd/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object p0, Lqd/f;->c:Lhd/i$d;

    .line 7
    .line 8
    return-object p0
.end method

.method public final h(Ljava/lang/Class;)Lqd/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lqd/c;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lqd/g;->h:Lqd/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object p0, Lqd/g;->j:Lqd/c$a;

    .line 7
    .line 8
    return-object p0
.end method
