.class public final synthetic LE5/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic a:LE5/c;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(LE5/c;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE5/b;->a:LE5/c;

    .line 5
    .line 6
    iput p2, p0, LE5/b;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE5/b;->a:LE5/c;

    .line 2
    .line 3
    iget v1, p0, LE5/b;->b:I

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, LE5/c;->t(LE5/c;ILandroid/content/DialogInterface;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
