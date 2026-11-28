.class public final Lgk/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lgk/A$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Lgk/y;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lgk/A;

.field public static final b:Lgk/A$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lgk/A;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lgk/A;->a:Lgk/A;

    .line 7
    .line 8
    sget-object v0, Lgk/A$a;->b:Lgk/A$a;

    .line 9
    .line 10
    sput-object v0, Lgk/A;->b:Lgk/A$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final deserialize(Lek/c;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string p0, "decoder"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, LO2/j;->b(Lek/c;)Lgk/k;

    .line 7
    .line 8
    .line 9
    new-instance p0, Lgk/y;

    .line 10
    .line 11
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 12
    .line 13
    sget-object v0, Lgk/n;->a:Lgk/n;

    .line 14
    .line 15
    invoke-static {v0}, Lck/a;->a(Lbk/c;)Lfk/L;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, p1}, Lfk/a;->deserialize(Lek/c;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Ljava/util/Map;

    .line 24
    .line 25
    invoke-direct {p0, p1}, Lgk/y;-><init>(Ljava/util/Map;)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lgk/A;->b:Lgk/A$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lgk/y;

    .line 2
    .line 3
    const-string p0, "encoder"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "value"

    .line 9
    .line 10
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, LO2/j;->c(Lek/d;)Lgk/p;

    .line 14
    .line 15
    .line 16
    sget-object p0, Lfk/o0;->a:Lfk/o0;

    .line 17
    .line 18
    sget-object p0, Lgk/n;->a:Lgk/n;

    .line 19
    .line 20
    invoke-static {p0}, Lck/a;->a(Lbk/c;)Lfk/L;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0, p1, p2}, Lfk/U;->serialize(Lek/d;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
