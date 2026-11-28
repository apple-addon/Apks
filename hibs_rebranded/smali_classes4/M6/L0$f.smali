.class public LM6/L0$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/L0;->g2(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LM6/L0;


# direct methods
.method public constructor <init>(LM6/L0;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM6/L0$f;->c:LM6/L0;

    .line 2
    .line 3
    iput p2, p0, LM6/L0$f;->a:I

    .line 4
    .line 5
    iput-object p3, p0, LM6/L0$f;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 3

    .line 1
    iget-object p1, p0, LM6/L0$f;->c:LM6/L0;

    .line 2
    .line 3
    invoke-static {p1}, LM6/L0;->z1(LM6/L0;)LO6/k;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget v0, p0, LM6/L0$f;->a:I

    .line 8
    .line 9
    iget-object v1, p0, LM6/L0$f;->c:LM6/L0;

    .line 10
    .line 11
    invoke-static {v1}, LM6/L0;->x1(LM6/L0;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, LM6/L0$f;->b:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p1, v0, v1, v2}, LO6/k;->A(ILjava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
