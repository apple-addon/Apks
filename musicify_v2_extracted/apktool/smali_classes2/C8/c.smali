.class public LC8/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC8/c$a;
    }
.end annotation


# instance fields
.field public final a:LC8/c$a;

.field public final b:LH8/b;


# direct methods
.method public constructor <init>(LC8/c$a;LH8/b;)V
    .locals 1

    .line 1
    const-string v0, "type"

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
    iput-object p1, p0, LC8/c;->a:LC8/c$a;

    .line 10
    .line 11
    iput-object p2, p0, LC8/c;->b:LH8/b;

    .line 12
    .line 13
    return-void
.end method
