.class public final Lw1/F;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lw1/a<",
        "Lai/f<",
        "+",
        "Ljava/lang/Boolean;",
        ">;>;",
        "Lw1/a<",
        "Lai/f<",
        "+",
        "Ljava/lang/Boolean;",
        ">;>;",
        "Lw1/a<",
        "Lai/f<",
        "+",
        "Ljava/lang/Boolean;",
        ">;>;>;"
    }
.end annotation


# static fields
.field public static final a:Lw1/F;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lw1/F;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lw1/F;->a:Lw1/F;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lw1/a;

    .line 2
    .line 3
    check-cast p2, Lw1/a;

    .line 4
    .line 5
    new-instance p0, Lw1/a;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p1, Lw1/a;->a:Ljava/lang/String;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    :cond_0
    iget-object v0, p2, Lw1/a;->a:Ljava/lang/String;

    .line 14
    .line 15
    :cond_1
    if-eqz p1, :cond_2

    .line 16
    .line 17
    iget-object p1, p1, Lw1/a;->b:Lai/f;

    .line 18
    .line 19
    if-nez p1, :cond_3

    .line 20
    .line 21
    :cond_2
    iget-object p1, p2, Lw1/a;->b:Lai/f;

    .line 22
    .line 23
    :cond_3
    invoke-direct {p0, v0, p1}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 24
    .line 25
    .line 26
    return-object p0
.end method
