.class public Lr7/P$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/P;->j(Lr7/I;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/P;


# direct methods
.method public constructor <init>(Lr7/P;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/P$a;->a:Lr7/P;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/P$a;->a:Lr7/P;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lr7/J;->N(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
