.class public final Lo1/d0$g;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo1/d0;->P1(LO0/i$c;Lo1/d0$e;JLo1/u;IZFZ)V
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
.field public final synthetic a:Lo1/d0;

.field public final synthetic b:LO0/i$c;

.field public final synthetic c:Lo1/d0$e;

.field public final synthetic d:J

.field public final synthetic e:Lo1/u;

.field public final synthetic f:I

.field public final synthetic g:Z

.field public final synthetic h:F

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(Lo1/d0;LO0/i$c;Lo1/d0$e;JLo1/u;IZFZ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo1/d0$g;->a:Lo1/d0;

    .line 2
    .line 3
    iput-object p2, p0, Lo1/d0$g;->b:LO0/i$c;

    .line 4
    .line 5
    iput-object p3, p0, Lo1/d0$g;->c:Lo1/d0$e;

    .line 6
    .line 7
    iput-wide p4, p0, Lo1/d0$g;->d:J

    .line 8
    .line 9
    iput-object p6, p0, Lo1/d0$g;->e:Lo1/u;

    .line 10
    .line 11
    iput p7, p0, Lo1/d0$g;->f:I

    .line 12
    .line 13
    iput-boolean p8, p0, Lo1/d0$g;->g:Z

    .line 14
    .line 15
    iput p9, p0, Lo1/d0$g;->h:F

    .line 16
    .line 17
    iput-boolean p10, p0, Lo1/d0$g;->j:Z

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    .line 1
    iget-object v0, p0, Lo1/d0$g;->c:Lo1/d0$e;

    .line 2
    .line 3
    invoke-interface {v0}, Lo1/d0$e;->a()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lo1/d0$g;->b:LO0/i$c;

    .line 8
    .line 9
    invoke-static {v1, v0}, Lo1/g0;->a(Lo1/j;I)LO0/i$c;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iget-object v2, p0, Lo1/d0$g;->a:Lo1/d0;

    .line 14
    .line 15
    iget v8, p0, Lo1/d0$g;->f:I

    .line 16
    .line 17
    iget-boolean v9, p0, Lo1/d0$g;->g:Z

    .line 18
    .line 19
    iget-object v4, p0, Lo1/d0$g;->c:Lo1/d0$e;

    .line 20
    .line 21
    iget-wide v5, p0, Lo1/d0$g;->d:J

    .line 22
    .line 23
    iget-object v7, p0, Lo1/d0$g;->e:Lo1/u;

    .line 24
    .line 25
    iget v10, p0, Lo1/d0$g;->h:F

    .line 26
    .line 27
    iget-boolean v11, p0, Lo1/d0$g;->j:Z

    .line 28
    .line 29
    invoke-virtual/range {v2 .. v11}, Lo1/d0;->P1(LO0/i$c;Lo1/d0$e;JLo1/u;IZFZ)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method
