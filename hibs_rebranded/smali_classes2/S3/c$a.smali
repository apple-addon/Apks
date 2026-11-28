.class public abstract LS3/c$a;
.super LS3/c;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LS3/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LI3/i;LG3/j;)LS3/c$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            ")",
            "LS3/c$b;"
        }
    .end annotation

    .line 1
    sget-object p1, LS3/c$b;->c:LS3/c$b;

    .line 2
    .line 3
    return-object p1
.end method

.method public b(LI3/i;LG3/j;Ljava/lang/String;)LS3/c$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            "Ljava/lang/String;",
            ")",
            "LS3/c$b;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    sget-object p1, LS3/c$b;->c:LS3/c$b;

    .line 2
    .line 3
    return-object p1
.end method

.method public c(LI3/i;LG3/j;LG3/j;)LS3/c$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            "LG3/j;",
            ")",
            "LS3/c$b;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    sget-object p1, LS3/c$b;->c:LS3/c$b;

    .line 2
    .line 3
    return-object p1
.end method
