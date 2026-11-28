.class public final synthetic Lvg/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lug/a;


# instance fields
.field public final synthetic a:Lvg/z;


# direct methods
.method public synthetic constructor <init>(Lvg/z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lvg/y;->a:Lvg/z;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object p0, p0, Lvg/y;->a:Lvg/z;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    iget-wide v2, p0, Lvg/z;->d:J

    .line 11
    .line 12
    sub-long/2addr v0, v2

    .line 13
    iget-object v2, p0, Lvg/z;->p:Lwg/i;

    .line 14
    .line 15
    iget-object v2, v2, Lwg/i;->a:Lwg/b;

    .line 16
    .line 17
    new-instance v3, Lvg/x;

    .line 18
    .line 19
    invoke-direct {v3, p0, v0, v1, p1}, Lvg/x;-><init>(Lvg/z;JLjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v3}, Lwg/b;->a(Ljava/lang/Runnable;)LVe/k;

    .line 23
    .line 24
    .line 25
    return-void
.end method
