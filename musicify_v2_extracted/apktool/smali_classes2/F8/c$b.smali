.class public final LF8/c$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF8/c;->subscribe(Lzh/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:LNj/J0;


# direct methods
.method public constructor <init>(LNj/J0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF8/c$b;->a:LNj/J0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final cancel()V
    .locals 1

    .line 1
    iget-object p0, p0, LF8/c$b;->a:LNj/J0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
