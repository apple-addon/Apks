.class public final Lge/B;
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
    new-instance v1, Lge/w;

    .line 7
    .line 8
    invoke-direct {v1}, Lke/a$a;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lke/a;

    .line 12
    .line 13
    const-string v3, "CastApi.API"

    .line 14
    .line 15
    invoke-direct {v2, v3, v1, v0}, Lke/a;-><init>(Ljava/lang/String;Lke/a$a;Lke/a$g;)V

    .line 16
    .line 17
    .line 18
    sput-object v2, Lge/B;->l:Lke/a;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 6

    .line 1
    sget-object v4, Lke/a$d;->G:Lke/a$d$c;

    .line 2
    .line 3
    sget-object v5, Lke/f$a;->c:Lke/f$a;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    sget-object v3, Lge/B;->l:Lke/a;

    .line 7
    .line 8
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    invoke-direct/range {v0 .. v5}, Lke/f;-><init>(Landroid/content/Context;Landroid/app/Activity;Lke/a;Lke/a$d;Lke/f$a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final e([Ljava/lang/String;)LVe/F;
    .locals 2

    .line 1
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lge/A;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lge/A;-><init>(Lge/B;[Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iput-object v1, v0, Lle/p$a;->a:Lle/n;

    .line 11
    .line 12
    sget-object p1, Lbe/A;->b:Lje/d;

    .line 13
    .line 14
    filled-new-array {p1}, [Lje/d;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, v0, Lle/p$a;->c:[Lje/d;

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    iput-boolean p1, v0, Lle/p$a;->b:Z

    .line 22
    .line 23
    const/16 v1, 0x20e9

    .line 24
    .line 25
    iput v1, v0, Lle/p$a;->d:I

    .line 26
    .line 27
    invoke-virtual {v0}, Lle/p$a;->a()Lle/P;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0, p1, v0}, Lke/f;->d(ILle/P;)LVe/F;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method
