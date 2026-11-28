.class public Lcom/auraudio/music/plugin/atrender/NewSaRender$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/plugin/atrender/NewSaRender;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public a:I

.field public b:Lcom/auraudio/music/plugin/atrender/NewSaRender$e;

.field public c:Z

.field public d:I

.field public final synthetic e:Lcom/auraudio/music/plugin/atrender/NewSaRender;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/plugin/atrender/NewSaRender;Lcom/auraudio/music/plugin/atrender/NewSaRender$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->e:Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$e;

    .line 7
    .line 8
    sget p1, Lcom/auraudio/music/plugin/atrender/NewSaRender;->g:I

    .line 9
    .line 10
    add-int/lit8 p2, p1, 0x1

    .line 11
    .line 12
    sput p2, Lcom/auraudio/music/plugin/atrender/NewSaRender;->g:I

    .line 13
    .line 14
    iput p1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender$d;->a:I

    .line 15
    .line 16
    return-void
.end method
