.class public final LN8/j$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN8/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/g<",
        "Lcom/apple/android/music/figarometrics/events/Event;",
        "Lcom/apple/android/music/figarometrics/events/Event;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LN8/j;


# direct methods
.method public constructor <init>(LN8/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN8/j$e;->a:LN8/j;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/figarometrics/events/Event;

    .line 2
    .line 3
    :try_start_0
    sget-object v0, LN8/j;->h:LHd/b;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/Event;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LN8/j$e;->a:LN8/j;

    .line 9
    .line 10
    iget-object p0, p0, LN8/j;->b:LN8/n;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LN8/n;->c(Lcom/apple/android/music/figarometrics/events/Event;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    return-object p1

    .line 16
    :catch_0
    sget-object p0, LN8/j;->h:LHd/b;

    .line 17
    .line 18
    return-object p1
.end method
