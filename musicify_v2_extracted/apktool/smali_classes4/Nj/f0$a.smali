.class public final LNj/f0$a;
.super LNj/f0$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LNj/f0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final c:LNj/l;

.field public final synthetic d:LNj/f0;


# direct methods
.method public constructor <init>(LNj/f0;JLNj/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LNj/f0$a;->d:LNj/f0;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, LNj/f0$c;-><init>(J)V

    .line 4
    .line 5
    .line 6
    iput-object p4, p0, LNj/f0$a;->c:LNj/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    iget-object v1, p0, LNj/f0$a;->c:LNj/l;

    .line 4
    .line 5
    iget-object p0, p0, LNj/f0$a;->d:LNj/f0;

    .line 6
    .line 7
    invoke-virtual {v1, p0, v0}, LNj/l;->C(LNj/C;Lkotlin/Unit;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, LNj/f0$c;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LNj/f0$a;->c:LNj/l;

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
