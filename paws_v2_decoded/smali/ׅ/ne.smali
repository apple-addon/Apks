.class public final synthetic Lׅ/ne;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic A:Z

.field public final synthetic B:Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

.field public final synthetic X:[Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;Z[Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ne;->B:Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

    .line 5
    .line 6
    iput-boolean p2, p0, Lׅ/ne;->A:Z

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/ne;->X:[Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 2

    .line 1
    iget-boolean p1, p0, Lׅ/ne;->A:Z

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/ne;->X:[Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/ne;->B:Lcom/maxmpz/audioplayer/common/BaseStartupActivity;

    .line 6
    .line 7
    invoke-static {v1, p1, v0}, Lcom/maxmpz/audioplayer/common/BaseStartupActivity;->y(Lcom/maxmpz/audioplayer/common/BaseStartupActivity;Z[Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
