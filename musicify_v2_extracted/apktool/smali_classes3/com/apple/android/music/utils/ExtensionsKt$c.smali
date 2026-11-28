.class public final Lcom/apple/android/music/utils/ExtensionsKt$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/utils/ExtensionsKt;->u(LO0/i;)LO0/i;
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
        "LO0/i;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/utils/ExtensionsKt$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/utils/ExtensionsKt$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/utils/ExtensionsKt$c;->a:Lcom/apple/android/music/utils/ExtensionsKt$c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LO0/i;

    .line 3
    .line 4
    check-cast p2, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    const-string p0, "$this$composed"

    .line 12
    .line 13
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const p0, 0x3485758d

    .line 17
    .line 18
    .line 19
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 20
    .line 21
    .line 22
    sget-object p0, LRb/n;->c:Lz0/E1;

    .line 23
    .line 24
    invoke-interface {p2, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lbc/l;

    .line 29
    .line 30
    iget v1, p0, Lbc/l;->v:F

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    const/16 v5, 0xa

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    move v3, v1

    .line 37
    invoke-static/range {v0 .. v5}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 38
    .line 39
    .line 40
    invoke-interface {p2}, Lz0/n;->J()V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method
