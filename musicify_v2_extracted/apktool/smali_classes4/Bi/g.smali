.class public final LBi/g;
.super LBi/m;
.source "MusicApp"


# static fields
.field public static final f:Lai/t;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LBi/f;->a:LBi/f;

    .line 2
    .line 3
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LBi/g;->f:Lai/t;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, LBi/g;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 2
    new-instance p1, Ltj/c;

    const-string v0, "DefaultBuiltIns"

    invoke-direct {p1, v0}, Ltj/c;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, p1}, LBi/m;-><init>(Ltj/c;)V

    const/4 p1, 0x0

    .line 3
    invoke-virtual {p0, p1}, LBi/m;->c(Z)V

    return-void
.end method
