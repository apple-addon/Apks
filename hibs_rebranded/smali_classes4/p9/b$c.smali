.class public Lp9/b$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp9/b;->m(Lja/B;[Ljava/lang/String;)Lja/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Ljava/lang/Object;",
        "Lja/B<",
        "Lp9/a;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:[Ljava/lang/String;

.field public final synthetic b:Lp9/b;


# direct methods
.method public constructor <init>(Lp9/b;[Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp9/b$c;->b:Lp9/b;

    .line 2
    .line 3
    iput-object p2, p0, Lp9/b$c;->a:[Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Lja/B;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lja/B<",
            "Lp9/a;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lp9/b$c;->b:Lp9/b;

    .line 2
    .line 3
    iget-object v0, p0, Lp9/b$c;->a:[Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lp9/b;->b(Lp9/b;[Ljava/lang/String;)Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lp9/b$c;->a(Ljava/lang/Object;)Lja/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
