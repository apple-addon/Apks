.class public final LEa/q$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LEa/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LEa/q$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "LEa/q$f;",
        "Lja/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lja/J$c;


# direct methods
.method public constructor <init>(Lja/J$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LEa/q$a;->a:Lja/J$c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LEa/q$f;)Lja/c;
    .locals 1

    .line 1
    new-instance v0, LEa/q$a$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LEa/q$a$a;-><init>(LEa/q$a;LEa/q$f;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, LEa/q$f;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LEa/q$a;->a(LEa/q$f;)Lja/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
