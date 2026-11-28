.class public final Ll0/U0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "LL/a;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "LL/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LL/a;->b:LL/a;

    .line 2
    .line 3
    invoke-static {v0}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ll0/U0;->a:Ljava/util/Set;

    .line 8
    .line 9
    sget-object v0, LL/a;->c:LL/a;

    .line 10
    .line 11
    invoke-static {v0}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Ll0/U0;->b:Ljava/util/Set;

    .line 16
    .line 17
    return-void
.end method
