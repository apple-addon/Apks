.class public final LN4/v$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN4/v$a;->binderDied()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LN4/v$a;


# direct methods
.method public constructor <init>(LN4/v$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN4/v$a$a;->a:LN4/v$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object p0, p0, LN4/v$a$a;->a:LN4/v$a;

    .line 2
    .line 3
    iget-object v0, p0, LN4/v$a;->i:LN4/v;

    .line 4
    .line 5
    iget-object v1, v0, LN4/v;->H:LN4/v$a;

    .line 6
    .line 7
    if-ne v1, p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, LN4/v;->j()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
