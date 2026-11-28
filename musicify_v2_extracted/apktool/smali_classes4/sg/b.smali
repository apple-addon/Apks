.class public final synthetic Lsg/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LPg/a$a;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:J

.field public final synthetic c:Lyg/B;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;JLyg/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsg/b;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-wide p2, p0, Lsg/b;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lsg/b;->c:Lyg/B;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final d(LPg/b;)V
    .locals 4

    .line 1
    invoke-interface {p1}, LPg/b;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lsg/a;

    .line 6
    .line 7
    iget-object v0, p0, Lsg/b;->c:Lyg/B;

    .line 8
    .line 9
    iget-object v1, p0, Lsg/b;->a:Ljava/lang/String;

    .line 10
    .line 11
    iget-wide v2, p0, Lsg/b;->b:J

    .line 12
    .line 13
    invoke-interface {p1, v1, v2, v3, v0}, Lsg/a;->c(Ljava/lang/String;JLyg/B;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
