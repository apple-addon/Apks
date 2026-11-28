.class public final synthetic Lׅ/cs1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:Ljava/lang/Runnable;

.field public final synthetic B:Lׅ/js1;

.field public final synthetic K:I

.field public final synthetic X:Z

.field public final synthetic x:I

.field public final synthetic y:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Lׅ/js1;Ljava/lang/Runnable;ZILjava/lang/Runnable;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/cs1;->B:Lׅ/js1;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/cs1;->A:Ljava/lang/Runnable;

    .line 7
    .line 8
    iput-boolean p3, p0, Lׅ/cs1;->X:Z

    .line 9
    .line 10
    iput p4, p0, Lׅ/cs1;->x:I

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/cs1;->y:Ljava/lang/Runnable;

    .line 13
    .line 14
    iput p6, p0, Lׅ/cs1;->K:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 6

    .line 1
    iget-object p2, p0, Lׅ/cs1;->A:Ljava/lang/Runnable;

    .line 2
    .line 3
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/cs1;->B:Lׅ/js1;

    .line 7
    .line 8
    iget-object p2, v1, Lׅ/js1;->B:Landroid/os/Handler;

    .line 9
    .line 10
    new-instance v0, Lׅ/es1;

    .line 11
    .line 12
    iget-boolean v2, p0, Lׅ/cs1;->X:Z

    .line 13
    .line 14
    iget v3, p0, Lׅ/cs1;->x:I

    .line 15
    .line 16
    iget-object v4, p0, Lׅ/cs1;->y:Ljava/lang/Runnable;

    .line 17
    .line 18
    move-object v5, p1

    .line 19
    invoke-direct/range {v0 .. v5}, Lׅ/es1;-><init>(Lׅ/js1;ZILjava/lang/Runnable;Landroid/content/DialogInterface;)V

    .line 20
    .line 21
    .line 22
    iget p1, p0, Lׅ/cs1;->K:I

    .line 23
    .line 24
    int-to-long v1, p1

    .line 25
    invoke-virtual {p2, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 26
    .line 27
    .line 28
    return-void
.end method
