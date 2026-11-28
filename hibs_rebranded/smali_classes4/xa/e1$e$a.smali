.class public final Lxa/e1$e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxa/e1$e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Loa/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LFa/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LFa/v<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final synthetic b:Lxa/e1$e;


# direct methods
.method public constructor <init>(Lxa/e1$e;LFa/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LFa/v<",
            "TR;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lxa/e1$e$a;->b:Lxa/e1$e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lxa/e1$e$a;->a:LFa/v;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lxa/e1$e$a;->a:LFa/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LFa/v;->a(Loa/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Loa/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lxa/e1$e$a;->a(Loa/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
