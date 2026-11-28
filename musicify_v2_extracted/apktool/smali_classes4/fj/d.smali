.class public final Lfj/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# static fields
.field public static final a:Lfj/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lfj/d;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lfj/d;->a:Lfj/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lfj/s;

    .line 2
    .line 3
    sget-object p0, Lfj/n;->a:Lfj/q;

    .line 4
    .line 5
    const-string p0, "$this$withOptions"

    .line 6
    .line 7
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lfj/C;->HTML:Lfj/C;

    .line 11
    .line 12
    invoke-interface {p1, p0}, Lfj/s;->d(Lfj/C;)V

    .line 13
    .line 14
    .line 15
    sget-object p0, Lfj/r;->ALL:Ljava/util/Set;

    .line 16
    .line 17
    invoke-interface {p1, p0}, Lfj/s;->k(Ljava/util/Set;)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method
