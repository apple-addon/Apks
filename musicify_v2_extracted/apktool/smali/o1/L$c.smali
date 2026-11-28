.class public final Lo1/L$c;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo1/L;->l0(Lo1/C0;JJ)V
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
.field public final synthetic a:Lo1/L;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:Lo1/C0;


# direct methods
.method public constructor <init>(Lo1/L;JJLo1/C0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo1/L$c;->a:Lo1/L;

    .line 2
    .line 3
    iput-wide p2, p0, Lo1/L$c;->b:J

    .line 4
    .line 5
    iput-wide p4, p0, Lo1/L$c;->c:J

    .line 6
    .line 7
    iput-object p6, p0, Lo1/L$c;->d:Lo1/C0;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lo1/L$c;->a:Lo1/L;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo1/L;->I0()Lo1/L$b;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    iput-boolean v2, v1, Lo1/L$b;->a:Z

    .line 9
    .line 10
    invoke-virtual {v0}, Lo1/L;->I0()Lo1/L$b;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-wide v2, p0, Lo1/L$c;->b:J

    .line 15
    .line 16
    iput-wide v2, v1, Lo1/L$b;->b:J

    .line 17
    .line 18
    invoke-virtual {v0}, Lo1/L;->I0()Lo1/L$b;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-wide v2, p0, Lo1/L$c;->c:J

    .line 23
    .line 24
    iput-wide v2, v1, Lo1/L$b;->c:J

    .line 25
    .line 26
    iget-object p0, p0, Lo1/L$c;->d:Lo1/C0;

    .line 27
    .line 28
    iget-object p0, p0, Lo1/C0;->a:Lm1/b0;

    .line 29
    .line 30
    invoke-interface {p0}, Lm1/b0;->o()Loi/l;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0}, Lo1/L;->I0()Lo1/L$b;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0
.end method
