.class public LB7/b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LB7/b;->c(Lr7/I;)Lu7/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/G;

.field public final synthetic b:LB7/b;


# direct methods
.method public constructor <init>(LB7/b;Lr7/G;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB7/b$b;->b:LB7/b;

    .line 2
    .line 3
    iput-object p2, p0, LB7/b$b;->a:Lr7/G;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public w(Lr7/I;Lr7/G;)V
    .locals 0

    .line 1
    iget-object p1, p0, LB7/b$b;->a:Lr7/G;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lr7/G;->j(Lr7/G;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
