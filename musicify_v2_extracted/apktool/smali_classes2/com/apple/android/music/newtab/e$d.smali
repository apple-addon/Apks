.class public final Lcom/apple/android/music/newtab/e$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/newtab/e;->a(Lcom/apple/android/music/newtab/f;Loi/p;Loi/q;Loi/q;Loi/a;Loi/a;LZb/g;Lz0/n;I)V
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
.field public final synthetic a:Z

.field public final synthetic b:LU/L;


# direct methods
.method public constructor <init>(LU/L;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p2, p0, Lcom/apple/android/music/newtab/e$d;->a:Z

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/newtab/e$d;->b:LU/L;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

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
    move-result p2

    .line 9
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    iget-boolean p2, p0, Lcom/apple/android/music/newtab/e$d;->a:Z

    .line 26
    .line 27
    const/16 v0, 0x30

    .line 28
    .line 29
    if-eqz p2, :cond_2

    .line 30
    .line 31
    const p0, -0x4d86118

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 35
    .line 36
    .line 37
    sget-object p0, LBa/C;->a:LBa/C;

    .line 38
    .line 39
    const/4 p2, 0x0

    .line 40
    const/4 v1, 0x1

    .line 41
    invoke-virtual {p0, p2, p1, v0, v1}, LBa/C;->i(LH0/h;Lz0/n;II)V

    .line 42
    .line 43
    .line 44
    invoke-interface {p1}, Lz0/n;->J()V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const p2, -0x4d72377

    .line 49
    .line 50
    .line 51
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 52
    .line 53
    .line 54
    sget-object p2, LBa/C;->a:LBa/C;

    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/music/newtab/e$d;->b:LU/L;

    .line 57
    .line 58
    invoke-virtual {p2, p0, p1, v0}, LBa/C;->j(LU/L;Lz0/n;I)V

    .line 59
    .line 60
    .line 61
    invoke-interface {p1}, Lz0/n;->J()V

    .line 62
    .line 63
    .line 64
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0
.end method
