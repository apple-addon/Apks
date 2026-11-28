.class public final Landroidx/fragment/app/S$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/S;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:I

.field public b:Landroidx/fragment/app/o;

.field public c:Z

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:Landroidx/lifecycle/u$b;

.field public i:Landroidx/lifecycle/u$b;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(ILandroidx/fragment/app/o;I)V
    .locals 0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput p1, p0, Landroidx/fragment/app/S$a;->a:I

    .line 10
    iput-object p2, p0, Landroidx/fragment/app/S$a;->b:Landroidx/fragment/app/o;

    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Landroidx/fragment/app/S$a;->c:Z

    .line 12
    sget-object p1, Landroidx/lifecycle/u$b;->RESUMED:Landroidx/lifecycle/u$b;

    iput-object p1, p0, Landroidx/fragment/app/S$a;->h:Landroidx/lifecycle/u$b;

    .line 13
    iput-object p1, p0, Landroidx/fragment/app/S$a;->i:Landroidx/lifecycle/u$b;

    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/o;I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p2, p0, Landroidx/fragment/app/S$a;->a:I

    .line 4
    iput-object p1, p0, Landroidx/fragment/app/S$a;->b:Landroidx/fragment/app/o;

    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Landroidx/fragment/app/S$a;->c:Z

    .line 6
    sget-object p1, Landroidx/lifecycle/u$b;->RESUMED:Landroidx/lifecycle/u$b;

    iput-object p1, p0, Landroidx/fragment/app/S$a;->h:Landroidx/lifecycle/u$b;

    .line 7
    iput-object p1, p0, Landroidx/fragment/app/S$a;->i:Landroidx/lifecycle/u$b;

    return-void
.end method
