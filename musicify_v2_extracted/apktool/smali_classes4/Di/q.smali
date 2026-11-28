.class public final LDi/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDj/a$c;


# static fields
.field public static final a:LDi/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LDi/q;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LDi/q;->a:LDi/q;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 0

    .line 1
    check-cast p1, LEi/b;

    .line 2
    .line 3
    sget-object p0, LDi/t;->h:[Lvi/l;

    .line 4
    .line 5
    invoke-interface {p1}, LEi/b;->a()LEi/b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0}, LEi/b;->k()Ljava/util/Collection;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/Iterable;

    .line 14
    .line 15
    return-object p0
.end method
