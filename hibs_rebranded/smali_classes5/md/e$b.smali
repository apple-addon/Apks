.class public Lmd/e$b;
.super Lmd/a$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lmd/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lmd/a$a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 5
    invoke-direct {p0}, Lmd/a$a;-><init>()V

    .line 6
    iput-object p1, p0, Lmd/e$b;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Lmd/a$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lmd/a$a<",
            "TT;>;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p2}, Lmd/a$a;-><init>(Lmd/a$a;)V

    .line 4
    iput-object p1, p0, Lmd/e$b;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lmd/a$a;Lmd/e$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lmd/e$b;-><init>(Ljava/lang/Object;Lmd/a$a;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lmd/e$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lmd/e$b;-><init>(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public getValue()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lmd/e$b;->c:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method
