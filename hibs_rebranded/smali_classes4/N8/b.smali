.class public final LN8/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN8/b$a;
    }
.end annotation


# instance fields
.field public a:LN8/a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, LN8/b;->a:LN8/a;

    .line 4
    new-instance v0, LN8/a;

    invoke-direct {v0}, LN8/a;-><init>()V

    iput-object v0, p0, LN8/b;->a:LN8/a;

    return-void
.end method

.method public synthetic constructor <init>(B)V
    .locals 0

    .line 1
    invoke-direct {p0}, LN8/b;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LN8/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LN8/b;->a:LN8/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LN8/a;->a(LN8/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
