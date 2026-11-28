.class public Ll3/e$j;
.super Ll3/e$i;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll3/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "j"
.end annotation


# instance fields
.field public b:F

.field public final synthetic c:Ll3/e;


# direct methods
.method public constructor <init>(Ll3/e;)V
    .locals 1

    .line 1
    iput-object p1, p0, Ll3/e$j;->c:Ll3/e;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Ll3/e$i;-><init>(Ll3/e;Ll3/e$i;)V

    const/4 p1, 0x0

    .line 2
    iput p1, p0, Ll3/e$j;->b:F

    return-void
.end method

.method public synthetic constructor <init>(Ll3/e;Ll3/e$j;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Ll3/e$j;-><init>(Ll3/e;)V

    return-void
.end method


# virtual methods
.method public b(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget v0, p0, Ll3/e$j;->b:F

    .line 2
    .line 3
    iget-object v1, p0, Ll3/e$j;->c:Ll3/e;

    .line 4
    .line 5
    invoke-static {v1}, Ll3/e;->g(Ll3/e;)Ll3/e$g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v1, v1, Ll3/e$g;->d:Landroid/graphics/Paint;

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    add-float/2addr v0, p1

    .line 16
    iput v0, p0, Ll3/e$j;->b:F

    .line 17
    .line 18
    return-void
.end method
