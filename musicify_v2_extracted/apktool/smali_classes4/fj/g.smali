.class public final Lfj/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# static fields
.field public static final a:Lfj/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lfj/g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lfj/g;->a:Lfj/g;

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
    invoke-interface {p1}, Lfj/s;->m()V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 14
    .line 15
    invoke-interface {p1, p0}, Lfj/s;->k(Ljava/util/Set;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1}, Lfj/s;->i()V

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0
.end method
