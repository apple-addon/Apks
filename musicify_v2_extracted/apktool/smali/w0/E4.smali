.class public final Lw0/E4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lw0/M4;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LQ/k;

.field public final synthetic b:Lw0/r4;

.field public final synthetic c:Z


# direct methods
.method public constructor <init>(LQ/k;Lw0/r4;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/E4;->a:LQ/k;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/E4;->b:Lw0/r4;

    .line 7
    .line 8
    iput-boolean p3, p0, Lw0/E4;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lw0/M4;

    .line 2
    .line 3
    move-object v7, p2

    .line 4
    check-cast v7, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    sget-object v0, Lw0/y4;->a:Lw0/y4;

    .line 12
    .line 13
    const/high16 v8, 0x30000

    .line 14
    .line 15
    const/16 v9, 0x12

    .line 16
    .line 17
    iget-object v1, p0, Lw0/E4;->a:LQ/k;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    iget-object v3, p0, Lw0/E4;->b:Lw0/r4;

    .line 21
    .line 22
    iget-boolean v4, p0, Lw0/E4;->c:Z

    .line 23
    .line 24
    const-wide/16 v5, 0x0

    .line 25
    .line 26
    invoke-virtual/range {v0 .. v9}, Lw0/y4;->a(LQ/k;LO0/i;Lw0/r4;ZJLz0/n;II)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0
.end method
