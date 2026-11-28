.class public final LKc/m$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfd/a$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKc/m$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfd/a$b<",
        "LKc/j<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LKc/m$a;


# direct methods
.method public constructor <init>(LKc/m$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKc/m$a$a;->a:LKc/m$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LKc/j;

    .line 2
    .line 3
    iget-object p0, p0, LKc/m$a$a;->a:LKc/m$a;

    .line 4
    .line 5
    iget-object v1, p0, LKc/m$a;->a:LKc/m$c;

    .line 6
    .line 7
    iget-object p0, p0, LKc/m$a;->b:Lfd/a$c;

    .line 8
    .line 9
    invoke-direct {v0, v1, p0}, LKc/j;-><init>(LKc/m$c;Lfd/a$c;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
