.class public final La8/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Z

.field public final b:Ljava/lang/String;

.field public c:Ljava/util/ArrayList;

.field public d:I

.field public final e:I

.field public f:Z

.field public g:Z


# direct methods
.method public constructor <init>(II)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object v0

    .line 2
    invoke-virtual {v0, p2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p2

    invoke-interface {p2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p1, p2}, La8/a;-><init>(ILjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(III)V
    .locals 0

    .line 3
    sget-object p3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object p3

    .line 4
    invoke-virtual {p3, p2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object p2

    invoke-interface {p2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p1, p2}, La8/a;-><init>(ILjava/lang/String;)V

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, La8/a;->g:Z

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;)V
    .locals 1

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, La8/a;->g:Z

    .line 8
    iput p1, p0, La8/a;->e:I

    .line 9
    iput-object p2, p0, La8/a;->b:Ljava/lang/String;

    return-void
.end method
