.class public final LC1/a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly1/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LC1/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljc/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ly1/w;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljc/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljc/d<",
            "LB1/j;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljc/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljc/d<",
            "-",
            "LB1/j;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LC1/a$b;->a:Ljc/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LB1/j;)V
    .locals 2

    .line 1
    iget-object v0, p0, LC1/a$b;->a:Ljc/d;

    .line 2
    .line 3
    sget-object v1, Lac/e0;->b:Lac/e0$a;

    .line 4
    .line 5
    invoke-static {p1}, Lac/e0;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Ljc/d;->resumeWith(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LB1/j;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LC1/a$b;->a(LB1/j;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
