.class public final LD1/A$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LD1/A;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD1/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Z


# direct methods
.method public constructor <init>(Landroid/graphics/Typeface;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LD1/A$a;->a:Ljava/lang/Object;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, LD1/A$a;->b:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final c()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LD1/A$a;->b:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/A$a;->a:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method
