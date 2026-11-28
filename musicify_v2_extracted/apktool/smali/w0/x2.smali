.class public final Lw0/x2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "LS/t1;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lw0/x2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw0/x2;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw0/x2;->a:Lw0/x2;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    const p0, -0x1e824845

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lw0/A;->a:Lw0/A;

    .line 15
    .line 16
    sget-object p0, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 17
    .line 18
    invoke-static {p1}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    new-instance p2, LS/z0;

    .line 23
    .line 24
    iget-object p0, p0, LS/w1;->l:LS/k1;

    .line 25
    .line 26
    const/16 v0, 0x30

    .line 27
    .line 28
    invoke-direct {p2, p0, v0}, LS/z0;-><init>(LS/t1;I)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p1}, Lz0/n;->J()V

    .line 32
    .line 33
    .line 34
    return-object p2
.end method
