.class public final LG8/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LWc/c;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "download_queue.sqlitedb"

    iput-object v0, p0, LG8/b;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/res/Resources;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LG8/b;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public b(LKc/v;LIc/i;)LKc/v;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance p2, LRc/v;

    .line 6
    .line 7
    iget-object p0, p0, LG8/b;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Landroid/content/res/Resources;

    .line 10
    .line 11
    invoke-direct {p2, p0, p1}, LRc/v;-><init>(Landroid/content/res/Resources;LKc/v;)V

    .line 12
    .line 13
    .line 14
    return-object p2
.end method
