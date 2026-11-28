.class public final Lsj/q$b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lsj/q$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lej/b;

.field public final synthetic b:Ljava/io/ByteArrayInputStream;

.field public final synthetic c:Lsj/q;


# direct methods
.method public constructor <init>(Lej/b;Ljava/io/ByteArrayInputStream;Lsj/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsj/q$b$a;->a:Lej/b;

    .line 5
    .line 6
    iput-object p2, p0, Lsj/q$b$a;->b:Ljava/io/ByteArrayInputStream;

    .line 7
    .line 8
    iput-object p3, p0, Lsj/q$b$a;->c:Lsj/q;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lsj/q$b$a;->c:Lsj/q;

    .line 2
    .line 3
    iget-object v0, v0, Lsj/q;->b:Lqj/n;

    .line 4
    .line 5
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 6
    .line 7
    iget-object v0, v0, Lqj/l;->p:Lej/f;

    .line 8
    .line 9
    iget-object v1, p0, Lsj/q$b$a;->b:Ljava/io/ByteArrayInputStream;

    .line 10
    .line 11
    iget-object p0, p0, Lsj/q$b$a;->a:Lej/b;

    .line 12
    .line 13
    invoke-virtual {p0, v1, v0}, Lej/b;->c(Ljava/io/ByteArrayInputStream;Lej/f;)Lej/p;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
