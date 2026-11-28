.class public final Lcom/airbnb/epoxy/w$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/r$f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/airbnb/epoxy/w;->e(Lcom/airbnb/epoxy/r;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/airbnb/epoxy/w;


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/airbnb/epoxy/w$a;->a:Lcom/airbnb/epoxy/w;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/w$a;->a:Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput v0, p0, Lcom/airbnb/epoxy/w;->f:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/airbnb/epoxy/w;->e:Z

    .line 11
    .line 12
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/w$a;->a:Lcom/airbnb/epoxy/w;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lcom/airbnb/epoxy/w;->e:Z

    .line 5
    .line 6
    return-void
.end method
