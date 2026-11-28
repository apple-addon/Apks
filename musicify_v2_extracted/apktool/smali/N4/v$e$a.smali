.class public final LN4/v$e$a;
.super LN4/m$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN4/v$e;->a(LN4/v$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LN4/v$e;


# direct methods
.method public constructor <init>(LN4/v$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN4/v$e$a;->a:LN4/v$e;

    .line 2
    .line 3
    invoke-direct {p0}, LN4/m$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final b(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "groupableTitle"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, LN4/v$e$a;->a:LN4/v$e;

    .line 8
    .line 9
    iput-object v0, p0, LN4/v$e;->h:Ljava/lang/String;

    .line 10
    .line 11
    const-string v0, "transferableTitle"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, LN4/v$e;->i:Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method
