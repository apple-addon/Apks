.class public final LJc/d;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final f:LJc/a;


# instance fields
.field public final a:LJc/a;

.field public final b:LJc/c;

.field public final c:LLc/g;

.field public final d:Landroid/content/ContentResolver;

.field public final e:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LJc/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LJc/a;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LJc/d;->f:LJc/a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;LJc/c;LLc/g;Landroid/content/ContentResolver;)V
    .locals 1

    .line 1
    sget-object v0, LJc/d;->f:LJc/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LJc/d;->a:LJc/a;

    .line 7
    .line 8
    iput-object p2, p0, LJc/d;->b:LJc/c;

    .line 9
    .line 10
    iput-object p3, p0, LJc/d;->c:LLc/g;

    .line 11
    .line 12
    iput-object p4, p0, LJc/d;->d:Landroid/content/ContentResolver;

    .line 13
    .line 14
    iput-object p1, p0, LJc/d;->e:Ljava/util/ArrayList;

    .line 15
    .line 16
    return-void
.end method
