.class public final Lee/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lee/a;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lee/h;->a:Ljava/lang/Object;

    .line 4
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lee/h;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lee/k;Lee/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lee/h;->a:Ljava/lang/Object;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Lee/h;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public b(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lee/h;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lee/j;

    .line 4
    .line 5
    iput-object p1, v0, Lee/j;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object p0, p0, Lee/h;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lee/k;

    .line 10
    .line 11
    iput-object v0, p0, Lee/k;->n:Lee/j;

    .line 12
    .line 13
    invoke-virtual {p0}, Lee/k;->a()V

    .line 14
    .line 15
    .line 16
    return-void
.end method
