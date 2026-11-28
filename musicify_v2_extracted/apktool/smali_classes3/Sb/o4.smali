.class public final synthetic LSb/o4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:LO1/c;

.field public final synthetic b:F

.field public final synthetic c:LSb/n4;


# direct methods
.method public synthetic constructor <init>(LO1/c;FLSb/n4;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/o4;->a:LO1/c;

    .line 5
    .line 6
    iput p2, p0, LSb/o4;->b:F

    .line 7
    .line 8
    iput-object p3, p0, LSb/o4;->c:LSb/n4;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LSb/o4;->c:LSb/n4;

    .line 2
    .line 3
    iget v0, v0, LSb/n4;->c:F

    .line 4
    .line 5
    iget v1, p0, LSb/o4;->b:F

    .line 6
    .line 7
    mul-float/2addr v1, v0

    .line 8
    iget-object p0, p0, LSb/o4;->a:LO1/c;

    .line 9
    .line 10
    invoke-interface {p0, v1}, LO1/c;->A1(F)F

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
