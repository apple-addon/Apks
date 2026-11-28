.class public final LI9/d$i$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI9/d$i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:LI9/d;

.field public final synthetic b:LNj/l;


# direct methods
.method public constructor <init>(LI9/d;LNj/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI9/d$i$b;->a:LI9/d;

    .line 5
    .line 6
    iput-object p2, p0, LI9/d$i$b;->b:LNj/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LI9/d$i$b;->a:LI9/d;

    .line 2
    .line 3
    iget-object v0, v0, LI9/d;->g:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object p0, p0, LI9/d$i$b;->b:LNj/l;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
