.class public final Ljk/c$a;
.super Ljk/F;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ljk/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Llk/d$c;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Lwk/C;


# direct methods
.method public constructor <init>(Llk/d$c;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljk/F;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljk/c$a;->a:Llk/d$c;

    .line 5
    .line 6
    iput-object p2, p0, Ljk/c$a;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Ljk/c$a;->c:Ljava/lang/String;

    .line 9
    .line 10
    iget-object p1, p1, Llk/d$c;->c:Ljava/util/ArrayList;

    .line 11
    .line 12
    const/4 p2, 0x1

    .line 13
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lwk/I;

    .line 18
    .line 19
    new-instance p2, Ljk/c$a$a;

    .line 20
    .line 21
    invoke-direct {p2, p1, p0}, Ljk/c$a$a;-><init>(Lwk/I;Ljk/c$a;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p2}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Ljk/c$a;->d:Lwk/C;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final b()J
    .locals 3

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    iget-object p0, p0, Ljk/c$a;->c:Ljava/lang/String;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    sget-object v2, Lkk/b;->a:[B

    .line 8
    .line 9
    :try_start_0
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    :catch_0
    :cond_0
    return-wide v0
.end method

.method public final c()Ljk/w;
    .locals 1

    .line 1
    iget-object p0, p0, Ljk/c$a;->b:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljk/w;->e:Ljava/util/regex/Pattern;

    .line 6
    .line 7
    invoke-static {p0}, Ljk/w$a;->b(Ljava/lang/String;)Ljk/w;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final h()Lwk/h;
    .locals 0

    .line 1
    iget-object p0, p0, Ljk/c$a;->d:Lwk/C;

    .line 2
    .line 3
    return-object p0
.end method
