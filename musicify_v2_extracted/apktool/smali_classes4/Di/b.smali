.class public final LDi/b;
.super LBi/m;
.source "MusicApp"


# static fields
.field public static final f:LDi/b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LDi/b;

    .line 2
    .line 3
    new-instance v1, Ltj/c;

    .line 4
    .line 5
    const-string v2, "FallbackBuiltIns"

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ltj/c;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v1}, LBi/m;-><init>(Ltj/c;)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, LBi/m;->c(Z)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LDi/b;->f:LDi/b;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final bridge synthetic q()LGi/c;
    .locals 0

    .line 1
    sget-object p0, LGi/c$a;->a:LGi/c$a;

    .line 2
    .line 3
    return-object p0
.end method
