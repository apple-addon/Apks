.class public final LSb/r2$g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LSb/r2;->a(Lcom/apple/android/music/settings2/model/b$b;LO2/e;Lja/E0;LO0/i;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/settings2/model/b$b;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/b$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/r2$g;->a:Lcom/apple/android/music/settings2/model/b$b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    iget-object p0, p0, LSb/r2$g;->a:Lcom/apple/android/music/settings2/model/b$b;

    .line 27
    .line 28
    check-cast p0, Lcom/apple/android/music/settings2/model/b$b$a;

    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/b$b$a;->e:Ljava/lang/String;

    .line 31
    .line 32
    sget-object p1, LRb/n;->c:Lz0/E1;

    .line 33
    .line 34
    invoke-interface {v4, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Lbc/l;

    .line 39
    .line 40
    iget v2, p1, Lbc/l;->E:F

    .line 41
    .line 42
    const/4 v3, 0x0

    .line 43
    const/4 v5, 0x0

    .line 44
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/b$b$a;->f:Ljava/lang/String;

    .line 45
    .line 46
    invoke-static/range {v0 .. v5}, LSb/v2;->a(Ljava/lang/String;Ljava/lang/String;FLO0/i$a;Lz0/n;I)V

    .line 47
    .line 48
    .line 49
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0
.end method
