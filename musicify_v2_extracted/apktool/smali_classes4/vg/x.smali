.class public final synthetic Lvg/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lvg/z;

.field public final synthetic b:J

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lvg/z;JLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lvg/x;->a:Lvg/z;

    .line 5
    .line 6
    iput-wide p2, p0, Lvg/x;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lvg/x;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lvg/x;->a:Lvg/z;

    .line 2
    .line 3
    iget-object v1, v0, Lvg/z;->p:Lwg/i;

    .line 4
    .line 5
    iget-object v1, v1, Lwg/i;->b:Lwg/b;

    .line 6
    .line 7
    new-instance v2, LX3/A;

    .line 8
    .line 9
    iget-wide v3, p0, Lvg/x;->b:J

    .line 10
    .line 11
    iget-object p0, p0, Lvg/x;->c:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {v2, v0, v3, v4, p0}, LX3/A;-><init>(Lvg/z;JLjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Lwg/b;->a(Ljava/lang/Runnable;)LVe/k;

    .line 17
    .line 18
    .line 19
    return-void
.end method
