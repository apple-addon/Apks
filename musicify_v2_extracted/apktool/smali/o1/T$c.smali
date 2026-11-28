.class public final Lo1/T$c;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo1/T;-><init>(Lo1/J;)V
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
.field public final synthetic a:Lo1/T;


# direct methods
.method public constructor <init>(Lo1/T;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo1/T$c;->a:Lo1/T;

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
    .locals 3

    .line 1
    iget-object p0, p0, Lo1/T$c;->a:Lo1/T;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/T;->f:Lo1/J;

    .line 4
    .line 5
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-wide v1, p0, Lo1/T;->e0:J

    .line 10
    .line 11
    invoke-interface {v0, v1, v2}, Lm1/Z;->z(J)Lm1/y0;

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
