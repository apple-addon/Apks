.class public final LVb/q$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LVb/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LO0/i;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LVb/q$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LVb/q$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LVb/q$a;->a:LVb/q$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LO0/i;

    .line 3
    .line 4
    move-object v8, p2

    .line 5
    check-cast v8, Lz0/n;

    .line 6
    .line 7
    check-cast p3, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const-string p1, "it"

    .line 14
    .line 15
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    and-int/lit8 p1, p0, 0x6

    .line 19
    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    invoke-interface {v8, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x2

    .line 31
    :goto_0
    or-int/2addr p0, p1

    .line 32
    :cond_1
    and-int/lit8 p1, p0, 0x13

    .line 33
    .line 34
    const/16 p2, 0x12

    .line 35
    .line 36
    if-ne p1, p2, :cond_3

    .line 37
    .line 38
    invoke-interface {v8}, Lz0/n;->j()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-nez p1, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-interface {v8}, Lz0/n;->I()V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    :goto_1
    invoke-static {v8}, LRb/a;->f(Lz0/n;)J

    .line 50
    .line 51
    .line 52
    move-result-wide v1

    .line 53
    const-wide/16 p1, 0x0

    .line 54
    .line 55
    const/4 p3, 0x1

    .line 56
    invoke-static {p1, p2, v8, p3}, LRb/a;->h(JLz0/n;I)J

    .line 57
    .line 58
    .line 59
    move-result-wide v4

    .line 60
    sget v3, LVb/p;->h:F

    .line 61
    .line 62
    const/4 p1, 0x0

    .line 63
    int-to-float v7, p1

    .line 64
    and-int/lit8 p0, p0, 0xe

    .line 65
    .line 66
    const p1, 0x30180

    .line 67
    .line 68
    .line 69
    or-int v9, p0, p1

    .line 70
    .line 71
    const/4 v10, 0x0

    .line 72
    const/4 v6, 0x1

    .line 73
    invoke-static/range {v0 .. v10}, Lw0/w3;->a(LO0/i;JFJIFLz0/n;II)V

    .line 74
    .line 75
    .line 76
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0
.end method
