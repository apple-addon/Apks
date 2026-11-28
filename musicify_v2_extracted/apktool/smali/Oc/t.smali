.class public final LOc/t;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LOc/t$a;
    }
.end annotation


# instance fields
.field public final a:LOc/v;

.field public final b:LOc/t$a;


# direct methods
.method public constructor <init>(Lfd/a$c;)V
    .locals 1

    .line 1
    new-instance v0, LOc/v;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LOc/v;-><init>(Lfd/a$c;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance p1, LOc/t$a;

    .line 10
    .line 11
    invoke-direct {p1}, LOc/t$a;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LOc/t;->b:LOc/t$a;

    .line 15
    .line 16
    iput-object v0, p0, LOc/t;->a:LOc/v;

    .line 17
    .line 18
    return-void
.end method
