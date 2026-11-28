.class public final synthetic Ls7/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ls7/z;


# direct methods
.method public synthetic constructor <init>(ZLs7/z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Ls7/B;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Ls7/B;->b:Ls7/z;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-boolean v0, p0, Ls7/B;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Ls7/B;->b:Ls7/z;

    .line 6
    .line 7
    iget-object v0, p0, Ls7/z;->d:LSb/n;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Ls7/z;->a:Ljava/lang/String;

    .line 12
    .line 13
    iget-object p0, p0, Ls7/z;->c:LK9/a;

    .line 14
    .line 15
    invoke-virtual {v0, p0, v1}, LSb/n;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method
