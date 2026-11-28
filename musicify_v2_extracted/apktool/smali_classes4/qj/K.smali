.class public final Lqj/K;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ldj/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ldj/c;

    .line 2
    .line 3
    const-string v1, "kotlin.suspend"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lqj/K;->a:Ldj/c;

    .line 9
    .line 10
    new-instance v0, Ldj/a;

    .line 11
    .line 12
    sget-object v1, LBi/s;->l:Ldj/c;

    .line 13
    .line 14
    const-string v2, "suspend"

    .line 15
    .line 16
    invoke-static {v2}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-direct {v0, v1, v2}, Ldj/a;-><init>(Ldj/c;Ldj/f;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
