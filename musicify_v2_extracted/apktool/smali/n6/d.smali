.class public final Ln6/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/h;


# instance fields
.field public final synthetic a:LNj/l;


# direct methods
.method public constructor <init>(LNj/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln6/d;->a:LNj/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onStart(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    iget-object p0, p0, Ln6/d;->a:LNj/l;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
