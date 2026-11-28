.class public final synthetic LN4/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LN4/d;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(LN4/d;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN4/c;->a:LN4/d;

    .line 5
    .line 6
    iput p2, p0, LN4/c;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LN4/c;->a:LN4/d;

    .line 2
    .line 3
    iget-object v0, v0, LN4/d;->f:LN4/a$c;

    .line 4
    .line 5
    iget-object v0, v0, LN4/a$c;->c:LN4/a;

    .line 6
    .line 7
    iget-object v0, v0, LN4/a;->d:LN4/m$g;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget p0, p0, LN4/c;->b:I

    .line 12
    .line 13
    invoke-virtual {v0, p0}, LN4/m$g;->k(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
