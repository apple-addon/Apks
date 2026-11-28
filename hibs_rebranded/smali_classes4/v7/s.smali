.class public final synthetic Lv7/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu7/b0;


# instance fields
.field public final synthetic a:Lv7/w;

.field public final synthetic b:I

.field public final synthetic c:Lv7/g$a;


# direct methods
.method public synthetic constructor <init>(Lv7/w;ILv7/g$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv7/s;->a:Lv7/w;

    .line 5
    .line 6
    iput p2, p0, Lv7/s;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lv7/s;->c:Lv7/g$a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final then(Ljava/lang/Object;)Lu7/B;
    .locals 3

    .line 1
    iget-object v0, p0, Lv7/s;->a:Lv7/w;

    .line 2
    .line 3
    iget v1, p0, Lv7/s;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lv7/s;->c:Lv7/g$a;

    .line 6
    .line 7
    check-cast p1, [Ljava/net/InetAddress;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p1}, Lv7/w;->l(Lv7/w;ILv7/g$a;[Ljava/net/InetAddress;)Lu7/B;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
