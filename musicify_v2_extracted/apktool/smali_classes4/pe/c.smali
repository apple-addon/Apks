.class public final Lpe/c;
.super Lke/f;
.source "MusicApp"


# static fields
.field public static final l:Lke/a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lke/a$g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lpe/b;

    .line 7
    .line 8
    invoke-direct {v1}, Lke/a$a;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lke/a;

    .line 12
    .line 13
    const-string v3, "ClientTelemetry.API"

    .line 14
    .line 15
    invoke-direct {v2, v3, v1, v0}, Lke/a;-><init>(Ljava/lang/String;Lke/a$a;Lke/a$g;)V

    .line 16
    .line 17
    .line 18
    sput-object v2, Lpe/c;->l:Lke/a;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final e(Lne/p;)LVe/F;
    .locals 2

    .line 1
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LGe/d;->a:Lje/d;

    .line 6
    .line 7
    filled-new-array {v1}, [Lje/d;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iput-object v1, v0, Lle/p$a;->c:[Lje/d;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    iput-boolean v1, v0, Lle/p$a;->b:Z

    .line 15
    .line 16
    new-instance v1, LE8/g;

    .line 17
    .line 18
    invoke-direct {v1, p1}, LE8/g;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iput-object v1, v0, Lle/p$a;->a:Lle/n;

    .line 22
    .line 23
    invoke-virtual {v0}, Lle/p$a;->a()Lle/P;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/4 v0, 0x2

    .line 28
    invoke-virtual {p0, v0, p1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method
