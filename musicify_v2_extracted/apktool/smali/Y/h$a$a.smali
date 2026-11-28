.class public final synthetic LY/h$a$a;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY/h$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1019
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/a<",
        "LU0/d;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LY/i;

.field public final synthetic b:Lo1/d0;

.field public final synthetic c:Lt1/b;


# direct methods
.method public constructor <init>(LY/i;Lo1/d0;Lt1/b;)V
    .locals 6

    .line 1
    iput-object p1, p0, LY/h$a$a;->a:LY/i;

    .line 2
    .line 3
    iput-object p2, p0, LY/h$a$a;->b:Lo1/d0;

    .line 4
    .line 5
    iput-object p3, p0, LY/h$a$a;->c:Lt1/b;

    .line 6
    .line 7
    const-class v2, Lkotlin/jvm/internal/l$a;

    .line 8
    .line 9
    const-string v3, "localRect"

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const-string v4, "bringIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;"

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    move-object v0, p0

    .line 16
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LY/h$a$a;->b:Lo1/d0;

    .line 2
    .line 3
    iget-object v1, p0, LY/h$a$a;->c:Lt1/b;

    .line 4
    .line 5
    iget-object p0, p0, LY/h$a$a;->a:LY/i;

    .line 6
    .line 7
    invoke-static {p0, v0, v1}, LY/i;->r2(LY/i;Lo1/d0;Lt1/b;)LU0/d;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
