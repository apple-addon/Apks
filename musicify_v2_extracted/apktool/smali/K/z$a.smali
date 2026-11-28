.class public final LK/z$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LK/v1;
.implements LK/w1;
.implements LNj/G;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK/z;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:LK/m;

.field public final synthetic b:LNj/G;


# direct methods
.method public constructor <init>(LK/m;LNj/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK/z$a;->a:LK/m;

    .line 5
    .line 6
    iput-object p2, p0, LK/z$a;->b:LNj/G;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(LCk/d;)V
    .locals 0

    .line 1
    iget-object p0, p0, LK/z$a;->a:LK/m;

    .line 2
    .line 3
    iput-object p1, p0, LK/A;->c:LCk/d;

    .line 4
    .line 5
    return-void
.end method

.method public final getCoroutineContext()Lei/e;
    .locals 0

    .line 1
    iget-object p0, p0, LK/z$a;->b:LNj/G;

    .line 2
    .line 3
    invoke-interface {p0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
