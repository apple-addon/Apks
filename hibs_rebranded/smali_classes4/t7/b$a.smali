.class public final Lt7/b$a;
.super Lu7/Y;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt7/b;->f(Lr7/y;Ljava/lang/String;ZLu7/C;)Lu7/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lu7/Y<",
        "Lt7/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic k:Lr7/a;


# direct methods
.method public constructor <init>(Lr7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt7/b$a;->k:Lr7/a;

    .line 2
    .line 3
    invoke-direct {p0}, Lu7/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public e()V
    .locals 1

    .line 1
    invoke-super {p0}, Lu7/M;->e()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lt7/b$a;->k:Lr7/a;

    .line 5
    .line 6
    invoke-virtual {v0}, Lr7/b;->close()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
