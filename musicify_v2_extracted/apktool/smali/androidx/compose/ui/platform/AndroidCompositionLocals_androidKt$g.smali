.class public final Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$g;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a(Landroidx/compose/ui/platform/a;Loi/p;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Lz0/S;",
        "Lz0/Q;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lp1/r0;


# direct methods
.method public constructor <init>(Lp1/r0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$g;->a:Lp1/r0;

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
    .locals 1

    .line 1
    check-cast p1, Lz0/S;

    .line 2
    .line 3
    new-instance p1, Lcom/apple/android/music/ui/modal/U0;

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt$g;->a:Lp1/r0;

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/ui/modal/U0;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    return-object p1
.end method
