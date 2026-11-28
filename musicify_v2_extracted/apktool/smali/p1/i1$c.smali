.class public final Lp1/i1$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp1/i1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp1/i1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field public static final a:Lp1/i1$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lp1/i1$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lp1/i1$c;->a:Lp1/i1$c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lp1/a;)Loi/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/a;",
            ")",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    invoke-static {p1}, LJc/a;->b(Landroid/view/View;)Landroidx/lifecycle/C;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-interface {p0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p1, p0}, Lp1/o1;->a(Lp1/a;Landroidx/lifecycle/u;)Lp1/n1;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v0, "View tree for "

    .line 25
    .line 26
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p1, " has no ViewTreeLifecycleOwner"

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p0}, Ll1/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 42
    .line 43
    .line 44
    new-instance p0, Lai/h;

    .line 45
    .line 46
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_1
    new-instance p0, Lkotlin/jvm/internal/F;

    .line 51
    .line 52
    invoke-direct {p0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 53
    .line 54
    .line 55
    new-instance v0, Lp1/i1$c$c;

    .line 56
    .line 57
    invoke-direct {v0, p1, p0}, Lp1/i1$c$c;-><init>(Lp1/a;Lkotlin/jvm/internal/F;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 61
    .line 62
    .line 63
    new-instance v1, Lp1/i1$c$a;

    .line 64
    .line 65
    invoke-direct {v1, p1, v0}, Lp1/i1$c$a;-><init>(Lp1/a;Lp1/i1$c$c;)V

    .line 66
    .line 67
    .line 68
    iput-object v1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 69
    .line 70
    new-instance p1, Lp1/i1$c$b;

    .line 71
    .line 72
    invoke-direct {p1, p0}, Lp1/i1$c$b;-><init>(Lkotlin/jvm/internal/F;)V

    .line 73
    .line 74
    .line 75
    return-object p1
.end method
