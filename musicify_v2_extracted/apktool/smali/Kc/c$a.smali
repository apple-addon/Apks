.class public final LKc/c$a;
.super Ljava/lang/ref/WeakReference;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKc/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/ref/WeakReference<",
        "LKc/p<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final a:LKc/o;

.field public final b:Z

.field public c:LKc/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKc/v<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LKc/o;LKc/p;Ljava/lang/ref/ReferenceQueue;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    .line 2
    .line 3
    .line 4
    const-string p3, "Argument must not be null"

    .line 5
    .line 6
    invoke-static {p1, p3}, LP0/o;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LKc/c$a;->a:LKc/o;

    .line 10
    .line 11
    iget-boolean p1, p2, LKc/p;->a:Z

    .line 12
    .line 13
    const/4 p2, 0x0

    .line 14
    iput-object p2, p0, LKc/c$a;->c:LKc/v;

    .line 15
    .line 16
    iput-boolean p1, p0, LKc/c$a;->b:Z

    .line 17
    .line 18
    return-void
.end method
