.class public abstract LTf/q$b;
.super LTf/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LTf/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LTf/b<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field public final c:Ljava/lang/CharSequence;

.field public final d:LTf/c$m;

.field public e:I

.field public f:I


# direct methods
.method public constructor <init>(LTf/q;Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LTf/b$b;->NOT_READY:LTf/b$b;

    .line 5
    .line 6
    iput-object v0, p0, LTf/b;->a:LTf/b$b;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, LTf/q$b;->e:I

    .line 10
    .line 11
    iget-object v0, p1, LTf/q;->a:LTf/c$m;

    .line 12
    .line 13
    iput-object v0, p0, LTf/q$b;->d:LTf/c$m;

    .line 14
    .line 15
    iget p1, p1, LTf/q;->c:I

    .line 16
    .line 17
    iput p1, p0, LTf/q$b;->f:I

    .line 18
    .line 19
    iput-object p2, p0, LTf/q$b;->c:Ljava/lang/CharSequence;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public abstract a(I)I
.end method

.method public abstract b(I)I
.end method
