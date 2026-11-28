.class public final LS1/L$d;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS1/L;->o()V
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
.field public final synthetic a:Lkotlin/jvm/internal/E;

.field public final synthetic b:LS1/L;

.field public final synthetic c:LO1/k;

.field public final synthetic d:J

.field public final synthetic e:J


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/E;LS1/L;LO1/k;JJ)V
    .locals 0

    .line 1
    iput-object p1, p0, LS1/L$d;->a:Lkotlin/jvm/internal/E;

    .line 2
    .line 3
    iput-object p2, p0, LS1/L$d;->b:LS1/L;

    .line 4
    .line 5
    iput-object p3, p0, LS1/L$d;->c:LO1/k;

    .line 6
    .line 7
    iput-wide p4, p0, LS1/L$d;->d:J

    .line 8
    .line 9
    iput-wide p6, p0, LS1/L$d;->e:J

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, LS1/L$d;->b:LS1/L;

    .line 2
    .line 3
    invoke-virtual {v0}, LS1/L;->getPositionProvider()LS1/S;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, LS1/L;->getParentLayoutDirection()LO1/n;

    .line 8
    .line 9
    .line 10
    move-result-object v5

    .line 11
    iget-wide v3, p0, LS1/L$d;->d:J

    .line 12
    .line 13
    iget-wide v6, p0, LS1/L$d;->e:J

    .line 14
    .line 15
    iget-object v2, p0, LS1/L$d;->c:LO1/k;

    .line 16
    .line 17
    invoke-interface/range {v1 .. v7}, LS1/S;->a(LO1/k;JLO1/n;J)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    iget-object p0, p0, LS1/L$d;->a:Lkotlin/jvm/internal/E;

    .line 22
    .line 23
    iput-wide v0, p0, Lkotlin/jvm/internal/E;->a:J

    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
