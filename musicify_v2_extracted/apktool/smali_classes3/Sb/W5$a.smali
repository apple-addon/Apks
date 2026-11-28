.class public final LSb/W5$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LSb/W5;->b(LO0/i;LO0/i;ZJLSb/X5;LSb/X5;ZLz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LSb/X5;

.field public final synthetic c:J

.field public final synthetic d:Z


# direct methods
.method public constructor <init>(LO0/i;LSb/X5;JZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/W5$a;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/W5$a;->b:LSb/X5;

    .line 7
    .line 8
    iput-wide p3, p0, LSb/W5$a;->c:J

    .line 9
    .line 10
    iput-boolean p5, p0, LSb/W5$a;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v7}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    iget-object v1, p0, LSb/W5$a;->b:LSb/X5;

    .line 27
    .line 28
    iget-object v0, p0, LSb/W5$a;->a:LO0/i;

    .line 29
    .line 30
    const/4 v8, 0x0

    .line 31
    iget-wide v2, v1, LSb/X5;->b:J

    .line 32
    .line 33
    iget-wide v4, p0, LSb/W5$a;->c:J

    .line 34
    .line 35
    iget-boolean v6, p0, LSb/W5$a;->d:Z

    .line 36
    .line 37
    invoke-static/range {v0 .. v8}, LSb/W5;->c(LO0/i;LSb/X5;JJZLz0/n;I)V

    .line 38
    .line 39
    .line 40
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0
.end method
