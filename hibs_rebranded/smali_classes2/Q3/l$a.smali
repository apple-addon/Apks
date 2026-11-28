.class public LQ3/l$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ3/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQ3/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:LG3/E;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LG3/E;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ3/l$a;->a:LG3/E;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;LQ3/e;LG3/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public b()LG3/E;
    .locals 1

    .line 1
    iget-object v0, p0, LQ3/l$a;->a:LG3/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Ljava/lang/String;LQ3/e;LG3/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public j(LG3/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ3/l$a;->a:LG3/E;

    .line 2
    .line 3
    return-void
.end method

.method public o(LG3/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public q(LG3/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    return-void
.end method
