.class public LI2/q$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:LI2/q;


# direct methods
.method public constructor <init>(LI2/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/q$e;->a:LI2/q;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LI2/h;)LI2/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A:",
            "Ljava/lang/Object;",
            "X:",
            "LI2/h<",
            "TA;***>;>(TX;)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/q$e;->a:LI2/q;

    .line 2
    .line 3
    invoke-static {v0}, LI2/q;->g(LI2/q;)LI2/q$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LI2/q$e;->a:LI2/q;

    .line 10
    .line 11
    invoke-static {v0}, LI2/q;->g(LI2/q;)LI2/q$b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p1}, LI2/q$b;->a(LI2/h;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-object p1
.end method
