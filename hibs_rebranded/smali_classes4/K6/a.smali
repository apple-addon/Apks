.class public abstract LK6/a;
.super LK6/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LK6/b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public e:Landroid/content/Context;

.field public f:I

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation
.end field

.field public h:Landroid/view/LayoutInflater;


# direct methods
.method public constructor <init>(Landroid/content/Context;ILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "I",
            "Ljava/util/List<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p3}, LK6/b;-><init>(Landroid/content/Context;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK6/a;->e:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, LK6/a;->h:Landroid/view/LayoutInflater;

    .line 11
    .line 12
    iput p2, p0, LK6/a;->f:I

    .line 13
    .line 14
    iput-object p3, p0, LK6/a;->g:Ljava/util/List;

    .line 15
    .line 16
    new-instance p1, LK6/a$a;

    .line 17
    .line 18
    invoke-direct {p1, p0, p2}, LK6/a$a;-><init>(LK6/a;I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, LK6/b;->d(LL6/a;)LK6/b;

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public abstract l(LL6/c;Ljava/lang/Object;I)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL6/c;",
            "TT;I)V"
        }
    .end annotation
.end method
