.class public final Lcom/apple/android/music/player2/G$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player2/G;->a(LO0/i;ILcom/apple/android/music/player2/H$a;Loi/a;ZLjava/lang/String;Lz0/n;II)V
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
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/player2/H$a;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(IZLcom/apple/android/music/player2/H$a;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/player2/G$a;->a:I

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/player2/G$a;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player2/G$a;->c:Lcom/apple/android/music/player2/H$a;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player2/G$a;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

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
    invoke-interface {v5}, Lz0/n;->j()Z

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
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_3

    .line 26
    :cond_1
    :goto_0
    iget p1, p0, Lcom/apple/android/music/player2/G$a;->a:I

    .line 27
    .line 28
    const/4 p2, 0x6

    .line 29
    invoke-static {p1, v5, p2}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object p1, p0, Lcom/apple/android/music/player2/G$a;->c:Lcom/apple/android/music/player2/H$a;

    .line 34
    .line 35
    iget-boolean p2, p0, Lcom/apple/android/music/player2/G$a;->b:Z

    .line 36
    .line 37
    if-eqz p2, :cond_2

    .line 38
    .line 39
    iget-wide v1, p1, Lcom/apple/android/music/player2/H$a;->c:J

    .line 40
    .line 41
    :goto_1
    move-wide v3, v1

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    iget-wide v1, p1, Lcom/apple/android/music/player2/H$a;->d:J

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :goto_2
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 47
    .line 48
    iget p1, p1, Lcom/apple/android/music/player2/H$a;->b:F

    .line 49
    .line 50
    invoke-static {p2, p1}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    iget-object v1, p0, Lcom/apple/android/music/player2/G$a;->d:Ljava/lang/String;

    .line 55
    .line 56
    const/4 v6, 0x0

    .line 57
    const/4 v7, 0x0

    .line 58
    invoke-static/range {v0 .. v7}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 59
    .line 60
    .line 61
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0
.end method
