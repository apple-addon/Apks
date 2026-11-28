.class public final LI2/q$g;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LT2/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/l<",
            "TT;",
            "Landroid/os/ParcelFileDescriptor;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LI2/q;


# direct methods
.method public constructor <init>(LI2/q;LT2/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/l<",
            "TT;",
            "Landroid/os/ParcelFileDescriptor;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/q$g;->b:LI2/q;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LI2/q$g;->a:LT2/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)LI2/g;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "LI2/g<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/q$g;->b:LI2/q;

    .line 2
    .line 3
    invoke-static {v0}, LI2/q;->f(LI2/q;)LI2/q$e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v10, LI2/g;

    .line 8
    .line 9
    invoke-static {p1}, LI2/q;->a(Ljava/lang/Object;)Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget-object v4, p0, LI2/q$g;->a:LT2/l;

    .line 14
    .line 15
    iget-object v1, p0, LI2/q$g;->b:LI2/q;

    .line 16
    .line 17
    invoke-static {v1}, LI2/q;->b(LI2/q;)Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    iget-object v1, p0, LI2/q$g;->b:LI2/q;

    .line 22
    .line 23
    invoke-static {v1}, LI2/q;->c(LI2/q;)LI2/l;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    iget-object v1, p0, LI2/q$g;->b:LI2/q;

    .line 28
    .line 29
    invoke-static {v1}, LI2/q;->d(LI2/q;)Le3/m;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    iget-object v1, p0, LI2/q$g;->b:LI2/q;

    .line 34
    .line 35
    invoke-static {v1}, LI2/q;->e(LI2/q;)Le3/g;

    .line 36
    .line 37
    .line 38
    move-result-object v8

    .line 39
    iget-object v1, p0, LI2/q$g;->b:LI2/q;

    .line 40
    .line 41
    invoke-static {v1}, LI2/q;->f(LI2/q;)LI2/q$e;

    .line 42
    .line 43
    .line 44
    move-result-object v9

    .line 45
    const/4 v3, 0x0

    .line 46
    move-object v1, v10

    .line 47
    invoke-direct/range {v1 .. v9}, LI2/g;-><init>(Ljava/lang/Class;LT2/l;LT2/l;Landroid/content/Context;LI2/l;Le3/m;Le3/g;LI2/q$e;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v10}, LI2/q$e;->a(LI2/h;)LI2/h;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, LI2/g;

    .line 55
    .line 56
    invoke-virtual {v0, p1}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, LI2/g;

    .line 61
    .line 62
    return-object p1
.end method
