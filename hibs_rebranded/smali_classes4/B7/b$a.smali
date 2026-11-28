.class public LB7/b$a;
.super Lu7/Y;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LB7/b;->c(Lr7/I;)Lu7/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lu7/Y<",
        "Lr7/G;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic k:Lr7/I;

.field public final synthetic l:LB7/b;


# direct methods
.method public constructor <init>(LB7/b;Lr7/I;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB7/b$a;->l:LB7/b;

    .line 2
    .line 3
    iput-object p2, p0, LB7/b$a;->k:Lr7/I;

    .line 4
    .line 5
    invoke-direct {p0}, Lu7/Y;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public d()V
    .locals 1

    .line 1
    iget-object v0, p0, LB7/b$a;->k:Lr7/I;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
