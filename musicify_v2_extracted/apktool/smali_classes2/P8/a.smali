.class public final LP8/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static d:Lg7/d;

.field public static e:Lee/j;

.field public static f:LP8/a;


# instance fields
.field public final a:Lg7/d;

.field public final b:Lee/j;

.field public final c:Lai/t;


# direct methods
.method public constructor <init>(Lg7/d;Lee/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP8/a;->a:Lg7/d;

    .line 5
    .line 6
    iput-object p2, p0, LP8/a;->b:Lee/j;

    .line 7
    .line 8
    new-instance p1, LCk/e0;

    .line 9
    .line 10
    const/4 p2, 0x2

    .line 11
    invoke-direct {p1, p0, p2}, LCk/e0;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, LP8/a;->c:Lai/t;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a()Lcom/apple/android/music/foothill/impl/d;
    .locals 1

    .line 1
    iget-object p0, p0, LP8/a;->c:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LQ8/a;

    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/foothill/impl/d;

    .line 10
    .line 11
    iget-object p0, p0, LQ8/a;->a:Lg7/d;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/apple/android/music/foothill/impl/d;-><init>(Lg7/d;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final b(Ljava/lang/String;)Lcom/apple/android/music/foothill/impl/e;
    .locals 1

    .line 1
    iget-object p0, p0, LP8/a;->c:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LQ8/a;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/foothill/impl/e;

    .line 13
    .line 14
    iget-object p0, p0, LQ8/a;->a:Lg7/d;

    .line 15
    .line 16
    invoke-direct {v0, p1, p0}, Lcom/apple/android/music/foothill/impl/e;-><init>(Ljava/lang/String;Lg7/d;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
