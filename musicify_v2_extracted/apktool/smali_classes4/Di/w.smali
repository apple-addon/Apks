.class public final LDi/w;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ldj/f;

.field public static final b:Ldj/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "getFirst"

    .line 2
    .line 3
    invoke-static {v0}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LDi/w;->a:Ldj/f;

    .line 8
    .line 9
    const-string v0, "getLast"

    .line 10
    .line 11
    invoke-static {v0}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, LDi/w;->b:Ldj/f;

    .line 16
    .line 17
    return-void
.end method
