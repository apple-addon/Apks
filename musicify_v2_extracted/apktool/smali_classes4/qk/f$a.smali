.class public final Lqk/f$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lqk/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Lmk/d;

.field public b:Ljava/net/Socket;

.field public c:Ljava/lang/String;

.field public d:Lwk/C;

.field public e:Lwk/B;

.field public f:Lqk/f$b;

.field public final g:Lqk/u;


# direct methods
.method public constructor <init>(Lmk/d;)V
    .locals 1

    .line 1
    const-string v0, "taskRunner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lqk/f$a;->a:Lmk/d;

    .line 10
    .line 11
    sget-object p1, Lqk/f$b;->a:Lqk/f$b$a;

    .line 12
    .line 13
    iput-object p1, p0, Lqk/f$a;->f:Lqk/f$b;

    .line 14
    .line 15
    sget-object p1, Lqk/u;->a:Lqk/u;

    .line 16
    .line 17
    iput-object p1, p0, Lqk/f$a;->g:Lqk/u;

    .line 18
    .line 19
    return-void
.end method
