.class public final synthetic Lׅ/sc;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/util/function/Supplier;


# instance fields
.field public final synthetic B:Landroid/content/Context;

.field public final synthetic В:Lcom/maxmpz/audioplayer/widgetpackcommon/В;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/widgetpackcommon/В;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lׅ/sc;->В:Lcom/maxmpz/audioplayer/widgetpackcommon/В;

    .line 5
    .line 6
    iput-object p1, p0, Lׅ/sc;->B:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/sc;->В:Lcom/maxmpz/audioplayer/widgetpackcommon/В;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/sc;->B:Landroid/content/Context;

    .line 7
    .line 8
    invoke-static {v1}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    new-instance v3, Landroid/content/ComponentName;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-direct {v3, v1, v0}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, v3}, Landroid/appwidget/AppWidgetManager;->getAppWidgetIds(Landroid/content/ComponentName;)[I

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method
