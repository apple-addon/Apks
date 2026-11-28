.class public LI2/n$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LI2/n$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/n;-><init>(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LI2/n$d<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LI2/n;


# direct methods
.method public constructor <init>(LI2/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/n$b;->a:LI2/n;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;II)[I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II)[I"
        }
    .end annotation

    .line 1
    iget-object p2, p0, LI2/n$b;->a:LI2/n;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, LI2/n;->b(Ljava/lang/Object;)[I

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
