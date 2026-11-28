.class public final LSb/l2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/settings2/model/b$b;

.field public final synthetic b:LO2/e;

.field public final synthetic c:Lja/E0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/b$b;LO2/e;Lja/E0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/l2;->a:Lcom/apple/android/music/settings2/model/b$b;

    .line 5
    .line 6
    iput-object p2, p0, LSb/l2;->b:LO2/e;

    .line 7
    .line 8
    iput-object p3, p0, LSb/l2;->c:Lja/E0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$item"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    const/4 v5, 0x0

    .line 35
    const/16 v6, 0x8

    .line 36
    .line 37
    iget-object v0, p0, LSb/l2;->a:Lcom/apple/android/music/settings2/model/b$b;

    .line 38
    .line 39
    iget-object v1, p0, LSb/l2;->b:LO2/e;

    .line 40
    .line 41
    iget-object v2, p0, LSb/l2;->c:Lja/E0;

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    invoke-static/range {v0 .. v6}, LSb/r2;->a(Lcom/apple/android/music/settings2/model/b$b;LO2/e;Lja/E0;LO0/i;Lz0/n;II)V

    .line 45
    .line 46
    .line 47
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p0
.end method
