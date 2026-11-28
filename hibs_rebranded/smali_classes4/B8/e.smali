.class public LB8/e;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg8/f<",
        "Lg8/d;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:S = 0xfs

.field public static final f:LD8/d$b;


# instance fields
.field public final b:LD8/d$b;

.field public final c:LD8/d$b;

.field public final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-static {v0}, LD8/d$b;->l(Ljava/lang/String;)LD8/d$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LB8/e;->f:LD8/d$b;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 6
    sget-object v0, LB8/e;->f:LD8/d$b;

    const/4 v1, 0x0

    const v2, 0xf003f

    invoke-direct {p0, v0, v1, v2}, LB8/e;-><init>(LD8/d$b;LD8/d$b;I)V

    return-void
.end method

.method public constructor <init>(LD8/d$b;LD8/d$b;I)V
    .locals 1

    .line 1
    const/16 v0, 0xf

    .line 2
    invoke-direct {p0, v0}, Lg8/f;-><init>(S)V

    .line 3
    iput-object p1, p0, LB8/e;->b:LD8/d$b;

    .line 4
    iput-object p2, p0, LB8/e;->c:LD8/d$b;

    .line 5
    iput p3, p0, LB8/e;->d:I

    return-void
.end method


# virtual methods
.method public b(Ld8/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LB8/e;->b:LD8/d$b;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ld8/e;->w(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LB8/e;->b:LD8/d$b;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ld8/e;->t(Le8/c;)Le8/c;

    .line 12
    .line 13
    .line 14
    sget-object v0, Le8/a;->d:Le8/a;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ld8/g;->a(Le8/a;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, LB8/e;->c:LD8/d$b;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ld8/e;->w(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, LB8/e;->c:LD8/d$b;

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ld8/e;->t(Le8/c;)Le8/c;

    .line 30
    .line 31
    .line 32
    sget-object v0, Le8/a;->d:Le8/a;

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Ld8/g;->a(Le8/a;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    iget v0, p0, LB8/e;->d:I

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, LB8/e;->h()Lg8/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Lg8/d;
    .locals 1

    .line 1
    new-instance v0, Lg8/d;

    .line 2
    .line 3
    invoke-direct {v0}, Lg8/d;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
