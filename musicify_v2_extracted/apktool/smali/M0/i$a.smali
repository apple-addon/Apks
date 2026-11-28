.class public final LM0/i$a;
.super LM0/i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM0/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LM0/b;


# direct methods
.method public constructor <init>(LM0/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM0/i;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM0/i$a;->a:LM0/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    iget-object p0, p0, LM0/i$a;->a:LM0/b;

    .line 2
    .line 3
    invoke-virtual {p0}, LM0/b;->c()V

    .line 4
    .line 5
    .line 6
    new-instance p0, LM0/h;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 9
    .line 10
    .line 11
    throw p0
.end method
