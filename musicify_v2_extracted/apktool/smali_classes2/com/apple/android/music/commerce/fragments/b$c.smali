.class public Lcom/apple/android/music/commerce/fragments/b$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/commerce/fragments/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/commerce/fragments/b$d;",
            ">;"
        }
    .end annotation
.end field

.field public d:Z

.field public e:Landroid/content/DialogInterface$OnDismissListener;

.field public f:Lcom/apple/android/music/commerce/fragments/b$e;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 6
    .line 7
    sget-object v0, Lcom/apple/android/music/commerce/fragments/b$e;->HORIZONTAL:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/b$c;->f:Lcom/apple/android/music/commerce/fragments/b$e;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()Lcom/apple/android/music/commerce/fragments/b;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/commerce/fragments/b;->e1(Lcom/apple/android/music/commerce/fragments/b$c;)Lcom/apple/android/music/commerce/fragments/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
