.class public final Lz8/f$d;
.super Lz8/f$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz8/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final d:Lz8/f$c;


# direct methods
.method public constructor <init>(Ljava/lang/String;LH8/b;Lz8/f$c;Lz8/f$c;)V
    .locals 1

    .line 1
    const-string v0, "prevState"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p3, "currentState"

    .line 7
    .line 8
    invoke-static {p4, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p3, Lz8/f$a$a;->STATE_CHANGE_EVENT:Lz8/f$a$a;

    .line 12
    .line 13
    invoke-direct {p0, p3, p2, p1}, Lz8/f$a;-><init>(Lz8/f$a$a;LH8/b;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p4, p0, Lz8/f$d;->d:Lz8/f$c;

    .line 17
    .line 18
    return-void
.end method
