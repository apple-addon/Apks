.class public final Lo1/E$h;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo1/E;-><init>(ZI)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lo1/E;


# direct methods
.method public constructor <init>(Lo1/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo1/E$h;->a:Lo1/E;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p0, p0, Lo1/E$h;->a:Lo1/E;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 4
    .line 5
    iget-object v0, p0, Lo1/J;->p:Lo1/T;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, v0, Lo1/T;->c0:Z

    .line 9
    .line 10
    iget-object p0, p0, Lo1/J;->q:Lo1/O;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    iput-boolean v1, p0, Lo1/O;->W:Z

    .line 15
    .line 16
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method
