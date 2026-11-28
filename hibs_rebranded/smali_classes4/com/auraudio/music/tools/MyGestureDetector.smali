.class public Lcom/auraudio/music/tools/MyGestureDetector;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;
    }
.end annotation


# instance fields
.field private accuracy:I

.field private activity:Landroid/app/Activity;

.field private detector:Landroid/view/GestureDetector;

.field private flag:Ljava/lang/Boolean;

.field private nextintent:Landroid/content/Intent;

.field private previousintent:Landroid/content/Intent;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Landroid/content/Intent;Landroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v0, p0, Lcom/auraudio/music/tools/MyGestureDetector;->flag:Ljava/lang/Boolean;

    const/16 v0, 0x64

    .line 3
    iput v0, p0, Lcom/auraudio/music/tools/MyGestureDetector;->accuracy:I

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/MyGestureDetector;->activity:Landroid/app/Activity;

    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/MyGestureDetector;->previousintent:Landroid/content/Intent;

    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/MyGestureDetector;->nextintent:Landroid/content/Intent;

    .line 7
    new-instance p2, Landroid/view/GestureDetector;

    new-instance p3, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;

    invoke-direct {p3, p0}, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;-><init>(Lcom/auraudio/music/tools/MyGestureDetector;)V

    invoke-direct {p2, p1, p3}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    iput-object p2, p0, Lcom/auraudio/music/tools/MyGestureDetector;->detector:Landroid/view/GestureDetector;

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;Landroid/content/Intent;Landroid/content/Intent;Ljava/lang/Boolean;)V
    .locals 1

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x64

    .line 9
    iput v0, p0, Lcom/auraudio/music/tools/MyGestureDetector;->accuracy:I

    .line 10
    iput-object p1, p0, Lcom/auraudio/music/tools/MyGestureDetector;->activity:Landroid/app/Activity;

    .line 11
    iput-object p3, p0, Lcom/auraudio/music/tools/MyGestureDetector;->previousintent:Landroid/content/Intent;

    .line 12
    iput-object p2, p0, Lcom/auraudio/music/tools/MyGestureDetector;->nextintent:Landroid/content/Intent;

    .line 13
    iput-object p4, p0, Lcom/auraudio/music/tools/MyGestureDetector;->flag:Ljava/lang/Boolean;

    .line 14
    new-instance p2, Landroid/view/GestureDetector;

    new-instance p3, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;

    invoke-direct {p3, p0}, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;-><init>(Lcom/auraudio/music/tools/MyGestureDetector;)V

    invoke-direct {p2, p1, p3}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    iput-object p2, p0, Lcom/auraudio/music/tools/MyGestureDetector;->detector:Landroid/view/GestureDetector;

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;Landroid/content/Intent;Landroid/content/Intent;Ljava/lang/Boolean;I)V
    .locals 0

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object p1, p0, Lcom/auraudio/music/tools/MyGestureDetector;->activity:Landroid/app/Activity;

    .line 17
    iput-object p3, p0, Lcom/auraudio/music/tools/MyGestureDetector;->previousintent:Landroid/content/Intent;

    .line 18
    iput-object p2, p0, Lcom/auraudio/music/tools/MyGestureDetector;->nextintent:Landroid/content/Intent;

    .line 19
    iput-object p4, p0, Lcom/auraudio/music/tools/MyGestureDetector;->flag:Ljava/lang/Boolean;

    .line 20
    iput p5, p0, Lcom/auraudio/music/tools/MyGestureDetector;->accuracy:I

    .line 21
    new-instance p2, Landroid/view/GestureDetector;

    new-instance p3, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;

    invoke-direct {p3, p0}, Lcom/auraudio/music/tools/MyGestureDetector$MySimpleOnGestureListener;-><init>(Lcom/auraudio/music/tools/MyGestureDetector;)V

    invoke-direct {p2, p1, p3}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    iput-object p2, p0, Lcom/auraudio/music/tools/MyGestureDetector;->detector:Landroid/view/GestureDetector;

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/MyGestureDetector;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/tools/MyGestureDetector;->accuracy:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/tools/MyGestureDetector;)Landroid/content/Intent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/MyGestureDetector;->previousintent:Landroid/content/Intent;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/tools/MyGestureDetector;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/MyGestureDetector;->flag:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/tools/MyGestureDetector;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/MyGestureDetector;->activity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/tools/MyGestureDetector;)Landroid/content/Intent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/MyGestureDetector;->nextintent:Landroid/content/Intent;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public getDetector()Landroid/view/GestureDetector;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/MyGestureDetector;->detector:Landroid/view/GestureDetector;

    .line 2
    .line 3
    return-object v0
.end method
