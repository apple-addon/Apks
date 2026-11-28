.class public final LNi/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# static fields
.field public static final a:LNi/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LNi/l;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LNi/l;->a:LNi/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LEi/n0;

    .line 2
    .line 3
    invoke-interface {p1}, LEi/m0;->getType()Luj/z;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
