.class public final synthetic LN4/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LN4/i$b;

.field public final synthetic b:LN4/a$a;

.field public final synthetic c:LN4/g;

.field public final synthetic d:Ljava/util/ArrayList;


# direct methods
.method public synthetic constructor <init>(LN4/i$b;LN4/a$a;LN4/g;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN4/j;->a:LN4/i$b;

    .line 5
    .line 6
    iput-object p2, p0, LN4/j;->b:LN4/a$a;

    .line 7
    .line 8
    iput-object p3, p0, LN4/j;->c:LN4/g;

    .line 9
    .line 10
    iput-object p4, p0, LN4/j;->d:Ljava/util/ArrayList;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LN4/j;->a:LN4/i$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LN4/j;->d:Ljava/util/ArrayList;

    .line 7
    .line 8
    iget-object v2, p0, LN4/j;->b:LN4/a$a;

    .line 9
    .line 10
    iget-object p0, p0, LN4/j;->c:LN4/g;

    .line 11
    .line 12
    invoke-virtual {v2, v0, p0, v1}, LN4/a$a;->a(LN4/i$b;LN4/g;Ljava/util/ArrayList;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
