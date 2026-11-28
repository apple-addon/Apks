.class public Lp9/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/H;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp9/b;->c([Ljava/lang/String;)Lja/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/H<",
        "TT;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:[Ljava/lang/String;

.field public final synthetic b:Lp9/b;


# direct methods
.method public constructor <init>(Lp9/b;[Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp9/b$a;->b:Lp9/b;

    .line 2
    .line 3
    iput-object p2, p0, Lp9/b$a;->a:[Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lja/B;)Lja/G;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/B<",
            "TT;>;)",
            "Lja/G<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lp9/b$a;->b:Lp9/b;

    .line 2
    .line 3
    iget-object v1, p0, Lp9/b$a;->a:[Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, p1, v1}, Lp9/b;->a(Lp9/b;Lja/B;[Ljava/lang/String;)Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, Lp9/b$a;->a:[Ljava/lang/String;

    .line 10
    .line 11
    array-length v0, v0

    .line 12
    invoke-virtual {p1, v0}, Lja/B;->buffer(I)Lja/B;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    new-instance v0, Lp9/b$a$a;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lp9/b$a$a;-><init>(Lp9/b$a;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lja/B;->flatMap(Lra/o;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method
