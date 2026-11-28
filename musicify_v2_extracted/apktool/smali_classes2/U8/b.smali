.class public final LU8/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU8/b$a;
    }
.end annotation


# instance fields
.field public final a:LU8/b$a;

.field public final b:I


# direct methods
.method public constructor <init>(LU8/b$a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU8/b;->a:LU8/b$a;

    .line 5
    .line 6
    iput p2, p0, LU8/b;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, LU8/b;->a:LU8/b$a;

    .line 2
    .line 3
    iget p0, p0, LU8/b;->b:I

    .line 4
    .line 5
    invoke-interface {v0, p1, p0}, LU8/b$a;->a(Landroid/view/View;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
