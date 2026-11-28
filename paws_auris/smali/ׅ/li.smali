.class public final synthetic Lׅ/li;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Ljava/lang/String;

.field public final synthetic B:Lׅ/mi;

.field public final synthetic X:Z

.field public final synthetic x:I


# direct methods
.method public synthetic constructor <init>(Lׅ/mi;Ljava/lang/String;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/li;->B:Lׅ/mi;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/li;->A:Ljava/lang/String;

    .line 7
    .line 8
    iput-boolean p3, p0, Lׅ/li;->X:Z

    .line 9
    .line 10
    iput p4, p0, Lׅ/li;->x:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lׅ/li;->X:Z

    .line 2
    .line 3
    iget v1, p0, Lׅ/li;->x:I

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/li;->B:Lׅ/mi;

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/li;->A:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v2, v3, v1, v0}, Lׅ/mi;->А(Ljava/lang/String;IZ)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
