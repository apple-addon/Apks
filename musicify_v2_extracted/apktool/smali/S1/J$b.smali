.class public final LS1/J$b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS1/J;-><init>(Loi/a;LS1/H;Landroid/view/View;LO1/n;LO1/c;Ljava/util/UUID;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Le/t;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LS1/J;


# direct methods
.method public constructor <init>(LS1/J;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS1/J$b;->a:LS1/J;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Le/t;

    .line 2
    .line 3
    iget-object p0, p0, LS1/J$b;->a:LS1/J;

    .line 4
    .line 5
    iget-object p1, p0, LS1/J;->e:LS1/H;

    .line 6
    .line 7
    iget-boolean p1, p1, LS1/H;->a:Z

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, LS1/J;->d:Loi/a;

    .line 12
    .line 13
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method
