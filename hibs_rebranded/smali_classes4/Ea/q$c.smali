.class public LEa/q$c;
.super LEa/q$f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LEa/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public final a:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LEa/q$f;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LEa/q$c;->a:Ljava/lang/Runnable;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b(Lja/J$c;Lja/f;)Loa/c;
    .locals 2

    .line 1
    new-instance v0, LEa/q$d;

    .line 2
    .line 3
    iget-object v1, p0, LEa/q$c;->a:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, LEa/q$d;-><init>(Ljava/lang/Runnable;Lja/f;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lja/J$c;->b(Ljava/lang/Runnable;)Loa/c;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method
