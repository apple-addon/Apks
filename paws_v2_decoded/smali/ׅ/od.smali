.class public abstract Lׅ/od;
.super Landroid/view/LayoutInflater;
.source "_"


# static fields
.field public static final H:[I

.field public static final K:[Ljava/lang/Class;

.field public static final К:[Ljava/lang/String;

.field public static final Н:[I

.field public static final у:[Ljava/lang/StackTraceElement;


# instance fields
.field public A:Landroid/view/LayoutInflater$Filter;

.field public B:Landroid/util/TypedValue;

.field public final X:[Ljava/lang/Object;

.field public x:[Ljava/lang/Object;

.field public final y:Landroid/content/Context;

.field public А:Ljava/util/HashMap;

.field public final В:Lׅ/cy0;

.field public final Х:Z

.field public х:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Ljava/lang/StackTraceElement;

    .line 3
    .line 4
    sput-object v1, Lׅ/od;->у:[Ljava/lang/StackTraceElement;

    .line 5
    .line 6
    const-string v1, "android.app."

    .line 7
    .line 8
    const-string v2, "android.webkit."

    .line 9
    .line 10
    const-string v3, "com.maxmpz.widget.base."

    .line 11
    .line 12
    const-string v4, "android.widget."

    .line 13
    .line 14
    const-string v5, "android.view."

    .line 15
    .line 16
    filled-new-array {v3, v4, v5, v1, v2}, [Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    sput-object v1, Lׅ/od;->К:[Ljava/lang/String;

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    new-array v1, v1, [Ljava/lang/Class;

    .line 24
    .line 25
    const-class v2, Landroid/content/Context;

    .line 26
    .line 27
    aput-object v2, v1, v0

    .line 28
    .line 29
    const-class v0, Landroid/util/AttributeSet;

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    aput-object v0, v1, v2

    .line 33
    .line 34
    sput-object v1, Lׅ/od;->K:[Ljava/lang/Class;

    .line 35
    .line 36
    const/high16 v0, 0x1010000

    .line 37
    .line 38
    filled-new-array {v0}, [I

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sput-object v1, Lׅ/od;->Н:[I

    .line 43
    .line 44
    const v1, 0x10100f2

    .line 45
    .line 46
    .line 47
    const v2, 0x7f010208

    .line 48
    .line 49
    .line 50
    filled-new-array {v0, v1, v2}, [I

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sput-object v0, Lׅ/od;->H:[I

    .line 55
    .line 56
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 1

    .line 6
    invoke-direct {p0, p1}, Landroid/view/LayoutInflater;-><init>(Landroid/content/Context;)V

    .line 7
    new-instance v0, Lׅ/cy0;

    invoke-direct {v0}, Lׅ/cy0;-><init>()V

    iput-object v0, p0, Lׅ/od;->В:Lׅ/cy0;

    const/4 v0, 0x2

    .line 8
    new-array v0, v0, [Ljava/lang/Object;

    iput-object v0, p0, Lׅ/od;->X:[Ljava/lang/Object;

    .line 9
    iput-object p1, p0, Lׅ/od;->y:Landroid/content/Context;

    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p0, Lׅ/od;->Х:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/ContextWrapper;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroid/view/LayoutInflater;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance v0, Lׅ/cy0;

    invoke-direct {v0}, Lׅ/cy0;-><init>()V

    iput-object v0, p0, Lׅ/od;->В:Lׅ/cy0;

    const/4 v0, 0x2

    .line 3
    new-array v0, v0, [Ljava/lang/Object;

    iput-object v0, p0, Lׅ/od;->X:[Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Lׅ/od;->y:Landroid/content/Context;

    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lׅ/od;->Х:Z

    return-void
.end method

.method public constructor <init>(Lׅ/v81;Landroid/content/Context;)V
    .locals 1

    .line 11
    invoke-direct {p0, p1, p2}, Landroid/view/LayoutInflater;-><init>(Landroid/view/LayoutInflater;Landroid/content/Context;)V

    .line 12
    new-instance v0, Lׅ/cy0;

    invoke-direct {v0}, Lׅ/cy0;-><init>()V

    iput-object v0, p0, Lׅ/od;->В:Lׅ/cy0;

    const/4 v0, 0x2

    .line 13
    new-array v0, v0, [Ljava/lang/Object;

    iput-object v0, p0, Lׅ/od;->X:[Ljava/lang/Object;

    .line 14
    iget-boolean v0, p1, Lׅ/od;->Х:Z

    iput-boolean v0, p0, Lׅ/od;->Х:Z

    .line 15
    iput-object p2, p0, Lׅ/od;->y:Landroid/content/Context;

    .line 16
    iget-object p1, p1, Lׅ/od;->A:Landroid/view/LayoutInflater$Filter;

    .line 17
    invoke-virtual {p0, p1}, Lׅ/od;->setFilter(Landroid/view/LayoutInflater$Filter;)V

    return-void
.end method

.method public static A(Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/InflateException;
    .locals 2

    .line 1
    new-instance v0, Landroid/view/InflateException;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-interface {p2}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string p2, ": Class not allowed to be inflated "

    .line 16
    .line 17
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-static {p1, p0}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :cond_0
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-direct {v0, p0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public static В(Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 3

    .line 1
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    :goto_0
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x3

    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-le v2, v0, :cond_1

    .line 17
    .line 18
    :cond_0
    const/4 v2, 0x1

    .line 19
    if-eq v1, v2, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    return-void
.end method


# virtual methods
.method public final B(Landroid/view/View;ILjava/lang/String;Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;ZLjava/lang/Object;)Landroid/view/View;
    .locals 8

    .line 1
    const-string p5, "view"

    .line 2
    .line 3
    invoke-virtual {p3, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p5

    .line 7
    if-eqz p5, :cond_0

    .line 8
    .line 9
    const/4 p3, 0x0

    .line 10
    const-string p5, "class"

    .line 11
    .line 12
    invoke-interface {p6, p3, p5}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    :cond_0
    move-object v4, p3

    .line 17
    if-nez p7, :cond_2

    .line 18
    .line 19
    sget-object p3, Lׅ/od;->Н:[I

    .line 20
    .line 21
    invoke-virtual {p4, p6, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    const/4 p5, 0x0

    .line 26
    invoke-virtual {p3, p5, p5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 27
    .line 28
    .line 29
    move-result p5

    .line 30
    if-eqz p5, :cond_1

    .line 31
    .line 32
    new-instance p7, Landroid/view/ContextThemeWrapper;

    .line 33
    .line 34
    invoke-direct {p7, p4, p5}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 35
    .line 36
    .line 37
    move-object p4, p7

    .line 38
    :cond_1
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 39
    .line 40
    .line 41
    :cond_2
    move-object v1, p0

    .line 42
    move-object v2, p1

    .line 43
    move v3, p2

    .line 44
    move-object v5, p4

    .line 45
    move-object v6, p6

    .line 46
    move-object/from16 v7, p8

    .line 47
    .line 48
    :try_start_0
    invoke-virtual/range {v1 .. v7}, Lׅ/od;->y(Landroid/view/View;ILjava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/Object;)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    return-object p1

    .line 53
    :catch_0
    move-exception v0

    .line 54
    move-object p1, v0

    .line 55
    new-instance p2, Landroid/view/InflateException;

    .line 56
    .line 57
    new-instance p3, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-interface {p6}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p4

    .line 66
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string p4, ": Error inflating view "

    .line 70
    .line 71
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    invoke-direct {p2, p3, p1}, Landroid/view/InflateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    sget-object p1, Lׅ/od;->у:[Ljava/lang/StackTraceElement;

    .line 85
    .line 86
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    .line 87
    .line 88
    .line 89
    throw p2
.end method

.method public abstract X(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/View;Landroid/util/AttributeSet;Ljava/lang/Object;Lׅ/nd;)V
.end method

.method public final getFilter()Landroid/view/LayoutInflater$Filter;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/od;->A:Landroid/view/LayoutInflater$Filter;

    .line 2
    .line 3
    return-object v0
.end method

.method public final inflate(ILandroid/view/ViewGroup;)Landroid/view/View;
    .locals 1

    if-eqz p2, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 1
    :goto_0
    invoke-virtual {p0, p1, p2, v0}, Lׅ/od;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public final inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;
    .locals 7

    .line 4
    invoke-virtual {p0}, Landroid/view/LayoutInflater;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    .line 5
    iput p1, p0, Lׅ/od;->х:I

    .line 6
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getLayout(I)Landroid/content/res/XmlResourceParser;

    move-result-object v2

    const/4 v5, -0x1

    const/4 v6, 0x0

    move-object v1, p0

    move-object v3, p2

    move v4, p3

    .line 7
    :try_start_0
    invoke-virtual/range {v1 .. v6}, Lׅ/od;->Х(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/ViewGroup;ZILׅ/nd;)Landroid/view/View;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    invoke-interface {v2}, Landroid/content/res/XmlResourceParser;->close()V

    return-object p1

    :catchall_0
    move-exception v0

    move-object p1, v0

    if-eqz v2, :cond_0

    .line 9
    :try_start_1
    invoke-interface {v2}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    move-object p2, v0

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    throw p1
.end method

.method public final inflate(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 7

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lׅ/od;->х:I

    if-eqz p2, :cond_0

    const/4 v0, 0x1

    const/4 v4, 0x1

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    const/4 v5, -0x1

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    .line 3
    invoke-virtual/range {v1 .. v6}, Lׅ/od;->Х(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/ViewGroup;ZILׅ/nd;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public final inflate(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/ViewGroup;Z)Landroid/view/View;
    .locals 7

    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lׅ/od;->х:I

    const/4 v5, -0x1

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    .line 11
    invoke-virtual/range {v1 .. v6}, Lׅ/od;->Х(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/ViewGroup;ZILׅ/nd;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public final onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 2

    .line 1
    iget-object p1, p0, Lׅ/od;->X:[Ljava/lang/Object;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    aget-object p1, p1, v0

    .line 5
    .line 6
    check-cast p1, Landroid/content/Context;

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lׅ/od;->y:Landroid/content/Context;

    .line 11
    .line 12
    :cond_0
    const-string v1, "View"

    .line 13
    .line 14
    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    const-string v1, "android.view."

    .line 21
    .line 22
    invoke-virtual {p0, p1, p2, v1, p3}, Lׅ/od;->А(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    return-object v1

    .line 29
    :cond_1
    :goto_0
    const/4 v1, 0x5

    .line 30
    if-ge v0, v1, :cond_3

    .line 31
    .line 32
    sget-object v1, Lׅ/od;->К:[Ljava/lang/String;

    .line 33
    .line 34
    aget-object v1, v1, v0

    .line 35
    .line 36
    :try_start_0
    invoke-virtual {p0, p1, p2, v1, p3}, Lׅ/od;->А(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    return-object v1

    .line 43
    :catch_0
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    new-instance p1, Ljava/lang/RuntimeException;

    .line 47
    .line 48
    const-string p3, "No tag implementation found for "

    .line 49
    .line 50
    invoke-static {p3, p2}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1
.end method

.method public final setFilter(Landroid/view/LayoutInflater$Filter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/od;->A:Landroid/view/LayoutInflater$Filter;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lׅ/od;->А:Ljava/util/HashMap;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final x(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/View;ILandroid/content/Context;Landroid/util/AttributeSet;ZLjava/lang/Object;Lׅ/nd;)V
    .locals 17

    .line 1
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 2
    .line 3
    .line 4
    move-result v10

    .line 5
    move/from16 v3, p3

    .line 6
    .line 7
    :goto_0
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x3

    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-le v2, v10, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    move-object/from16 v7, p2

    .line 22
    .line 23
    goto/16 :goto_11

    .line 24
    .line 25
    :cond_1
    :goto_1
    const/4 v11, 0x1

    .line 26
    if-eq v0, v11, :cond_0

    .line 27
    .line 28
    const/4 v12, 0x2

    .line 29
    if-eq v0, v12, :cond_2

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    const-string v2, "merge"

    .line 44
    .line 45
    const/4 v13, 0x0

    .line 46
    const/4 v14, -0x1

    .line 47
    sparse-switch v0, :sswitch_data_0

    .line 48
    .line 49
    .line 50
    :goto_2
    const/4 v1, -0x1

    .line 51
    goto :goto_3

    .line 52
    :sswitch_0
    const-string v0, "include"

    .line 53
    .line 54
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_6

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :sswitch_1
    const-string v0, "requestFocus"

    .line 62
    .line 63
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_3

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    const/4 v1, 0x2

    .line 71
    goto :goto_3

    .line 72
    :sswitch_2
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_4

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_4
    const/4 v1, 0x1

    .line 80
    goto :goto_3

    .line 81
    :sswitch_3
    const-string v0, "tag"

    .line 82
    .line 83
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-nez v0, :cond_5

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_5
    const/4 v1, 0x0

    .line 91
    :cond_6
    :goto_3
    packed-switch v1, :pswitch_data_0

    .line 92
    .line 93
    .line 94
    const/4 v8, 0x0

    .line 95
    move-object/from16 v1, p0

    .line 96
    .line 97
    move-object/from16 v6, p1

    .line 98
    .line 99
    move-object/from16 v2, p2

    .line 100
    .line 101
    move-object/from16 v5, p4

    .line 102
    .line 103
    move-object/from16 v7, p5

    .line 104
    .line 105
    move-object/from16 v9, p7

    .line 106
    .line 107
    invoke-virtual/range {v1 .. v9}, Lׅ/od;->B(Landroid/view/View;ILjava/lang/String;Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;ZLjava/lang/Object;)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    move v8, v3

    .line 112
    move-object v15, v5

    .line 113
    move-object v4, v7

    .line 114
    move-object v7, v2

    .line 115
    if-eqz v0, :cond_a

    .line 116
    .line 117
    instance-of v1, v7, Landroid/view/ViewGroup;

    .line 118
    .line 119
    if-eqz v1, :cond_7

    .line 120
    .line 121
    move-object v9, v7

    .line 122
    check-cast v9, Landroid/view/ViewGroup;

    .line 123
    .line 124
    invoke-virtual {v9, v4}, Landroid/view/ViewGroup;->generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;

    .line 125
    .line 126
    .line 127
    move-result-object v11

    .line 128
    move-object/from16 v1, p0

    .line 129
    .line 130
    move-object/from16 v2, p1

    .line 131
    .line 132
    move-object/from16 v5, p7

    .line 133
    .line 134
    move-object/from16 v6, p8

    .line 135
    .line 136
    move-object v3, v0

    .line 137
    invoke-virtual/range {v1 .. v6}, Lׅ/od;->X(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/View;Landroid/util/AttributeSet;Ljava/lang/Object;Lׅ/nd;)V

    .line 138
    .line 139
    .line 140
    move-object v3, v4

    .line 141
    invoke-virtual {v9, v0, v8, v11}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 142
    .line 143
    .line 144
    if-eqz v6, :cond_8

    .line 145
    .line 146
    invoke-interface {v6, v0, v9}, Lׅ/nd;->p0(Landroid/view/View;Landroid/view/ViewGroup;)V

    .line 147
    .line 148
    .line 149
    goto :goto_4

    .line 150
    :cond_7
    move-object/from16 v1, p0

    .line 151
    .line 152
    move-object/from16 v6, p8

    .line 153
    .line 154
    move-object v3, v4

    .line 155
    :cond_8
    :goto_4
    if-eq v8, v14, :cond_9

    .line 156
    .line 157
    add-int/lit8 v0, v8, 0x1

    .line 158
    .line 159
    move-object v12, v3

    .line 160
    move v3, v0

    .line 161
    goto/16 :goto_0

    .line 162
    .line 163
    :cond_9
    move-object v12, v3

    .line 164
    goto/16 :goto_10

    .line 165
    .line 166
    :cond_a
    move-object/from16 v1, p0

    .line 167
    .line 168
    move-object/from16 v6, p8

    .line 169
    .line 170
    move-object v12, v4

    .line 171
    goto/16 :goto_10

    .line 172
    .line 173
    :pswitch_0
    move-object/from16 v1, p0

    .line 174
    .line 175
    move-object/from16 v7, p2

    .line 176
    .line 177
    move-object/from16 v15, p4

    .line 178
    .line 179
    move-object/from16 v6, p8

    .line 180
    .line 181
    move v8, v3

    .line 182
    move-object/from16 v3, p5

    .line 183
    .line 184
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    if-eqz v0, :cond_21

    .line 189
    .line 190
    instance-of v0, v7, Landroid/view/ViewGroup;

    .line 191
    .line 192
    if-eqz v0, :cond_20

    .line 193
    .line 194
    sget-object v0, Lׅ/od;->H:[I

    .line 195
    .line 196
    invoke-virtual {v15, v3, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-virtual {v0, v13, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 201
    .line 202
    .line 203
    move-result v4

    .line 204
    invoke-virtual {v0, v11, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 205
    .line 206
    .line 207
    move-result v5

    .line 208
    invoke-virtual {v0, v12, v13}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 209
    .line 210
    .line 211
    move-result v9

    .line 212
    move/from16 v16, v8

    .line 213
    .line 214
    if-eqz v4, :cond_b

    .line 215
    .line 216
    const/4 v8, 0x1

    .line 217
    goto :goto_5

    .line 218
    :cond_b
    const/4 v8, 0x0

    .line 219
    :goto_5
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 220
    .line 221
    .line 222
    iget-boolean v0, v1, Lׅ/od;->Х:Z

    .line 223
    .line 224
    const-string v14, "layout"

    .line 225
    .line 226
    const/4 v12, 0x0

    .line 227
    if-eqz v0, :cond_f

    .line 228
    .line 229
    if-nez v5, :cond_f

    .line 230
    .line 231
    invoke-interface {v3, v12, v14, v13}, Landroid/util/AttributeSet;->getAttributeResourceValue(Ljava/lang/String;Ljava/lang/String;I)I

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    if-nez v0, :cond_c

    .line 236
    .line 237
    invoke-interface {v3, v12, v14}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    if-eqz v0, :cond_d

    .line 242
    .line 243
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 244
    .line 245
    .line 246
    move-result v5

    .line 247
    if-lez v5, :cond_d

    .line 248
    .line 249
    invoke-virtual {v15}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 250
    .line 251
    .line 252
    move-result-object v5

    .line 253
    invoke-virtual {v0, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    const-string v13, "attr"

    .line 258
    .line 259
    invoke-virtual {v15}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v12

    .line 263
    invoke-virtual {v5, v0, v13, v12}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    :cond_c
    move v5, v0

    .line 268
    goto :goto_6

    .line 269
    :cond_d
    new-instance v0, Landroid/view/InflateException;

    .line 270
    .line 271
    const-string v2, "You must specify a layout in the include tag: <include layout=\"@layout/layoutID\" />"

    .line 272
    .line 273
    invoke-direct {v0, v2}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    throw v0

    .line 277
    :goto_6
    iget-object v0, v1, Lׅ/od;->B:Landroid/util/TypedValue;

    .line 278
    .line 279
    if-nez v0, :cond_e

    .line 280
    .line 281
    new-instance v0, Landroid/util/TypedValue;

    .line 282
    .line 283
    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 284
    .line 285
    .line 286
    iput-object v0, v1, Lׅ/od;->B:Landroid/util/TypedValue;

    .line 287
    .line 288
    :cond_e
    if-eqz v5, :cond_f

    .line 289
    .line 290
    invoke-virtual {v15}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    iget-object v12, v1, Lׅ/od;->B:Landroid/util/TypedValue;

    .line 295
    .line 296
    invoke-virtual {v0, v5, v12, v11}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    if-eqz v0, :cond_f

    .line 301
    .line 302
    iget-object v0, v1, Lׅ/od;->B:Landroid/util/TypedValue;

    .line 303
    .line 304
    iget v5, v0, Landroid/util/TypedValue;->resourceId:I

    .line 305
    .line 306
    :cond_f
    if-nez v5, :cond_11

    .line 307
    .line 308
    if-eqz v9, :cond_10

    .line 309
    .line 310
    move-object v12, v3

    .line 311
    move/from16 v8, v16

    .line 312
    .line 313
    goto/16 :goto_e

    .line 314
    .line 315
    :cond_10
    const/4 v0, 0x0

    .line 316
    invoke-interface {v3, v0, v14}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    new-instance v2, Landroid/view/InflateException;

    .line 321
    .line 322
    const-string v3, "You must specify a valid layout reference. The layout ID "

    .line 323
    .line 324
    const-string v4, " is not valid."

    .line 325
    .line 326
    invoke-static {v3, v0, v4}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    invoke-direct {v2, v0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    throw v2

    .line 334
    :cond_11
    const/4 v0, 0x0

    .line 335
    if-eqz v8, :cond_12

    .line 336
    .line 337
    new-instance v12, Landroid/view/ContextThemeWrapper;

    .line 338
    .line 339
    invoke-direct {v12, v15, v4}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 340
    .line 341
    .line 342
    goto :goto_7

    .line 343
    :cond_12
    move-object v12, v15

    .line 344
    :goto_7
    :try_start_0
    invoke-virtual {v12}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 345
    .line 346
    .line 347
    move-result-object v4

    .line 348
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getLayout(I)Landroid/content/res/XmlResourceParser;

    .line 349
    .line 350
    .line 351
    move-result-object v4
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_1

    .line 352
    :try_start_1
    invoke-static {v4}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 353
    .line 354
    .line 355
    move-result-object v6

    .line 356
    :goto_8
    invoke-interface {v4}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 357
    .line 358
    .line 359
    move-result v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 360
    const/4 v9, 0x2

    .line 361
    if-eq v5, v9, :cond_13

    .line 362
    .line 363
    if-eq v5, v11, :cond_13

    .line 364
    .line 365
    goto :goto_8

    .line 366
    :cond_13
    if-ne v5, v9, :cond_1d

    .line 367
    .line 368
    move-object v5, v4

    .line 369
    :try_start_2
    invoke-interface {v5}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v4

    .line 373
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    move-result v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 377
    if-eqz v2, :cond_14

    .line 378
    .line 379
    const/4 v0, 0x0

    .line 380
    move-object/from16 v8, p7

    .line 381
    .line 382
    move-object/from16 v9, p8

    .line 383
    .line 384
    move-object v2, v5

    .line 385
    move-object v5, v12

    .line 386
    move/from16 v4, v16

    .line 387
    .line 388
    move-object v12, v3

    .line 389
    move-object v3, v7

    .line 390
    const/4 v7, 0x0

    .line 391
    :try_start_3
    invoke-virtual/range {v1 .. v9}, Lׅ/od;->x(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/View;ILandroid/content/Context;Landroid/util/AttributeSet;ZLjava/lang/Object;Lׅ/nd;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 392
    .line 393
    .line 394
    move-object v13, v2

    .line 395
    move v3, v4

    .line 396
    move-object/from16 v7, p2

    .line 397
    .line 398
    move-object/from16 v6, p8

    .line 399
    .line 400
    move v8, v3

    .line 401
    :goto_9
    move-object v2, v13

    .line 402
    goto/16 :goto_d

    .line 403
    .line 404
    :catchall_0
    move-exception v0

    .line 405
    move-object v13, v2

    .line 406
    goto/16 :goto_f

    .line 407
    .line 408
    :cond_14
    move-object/from16 v9, p7

    .line 409
    .line 410
    move-object v13, v5

    .line 411
    move-object v2, v7

    .line 412
    move-object v5, v12

    .line 413
    move-object v12, v3

    .line 414
    move-object v7, v6

    .line 415
    move/from16 v3, v16

    .line 416
    .line 417
    move-object/from16 v6, p1

    .line 418
    .line 419
    :try_start_4
    invoke-virtual/range {v1 .. v9}, Lׅ/od;->B(Landroid/view/View;ILjava/lang/String;Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;ZLjava/lang/Object;)Landroid/view/View;

    .line 420
    .line 421
    .line 422
    move-result-object v4

    .line 423
    move v8, v3

    .line 424
    move-object v6, v7

    .line 425
    move-object v7, v2

    .line 426
    if-eqz v4, :cond_1b

    .line 427
    .line 428
    move-object v9, v7

    .line 429
    check-cast v9, Landroid/view/ViewGroup;

    .line 430
    .line 431
    sget-object v1, Lׅ/m91;->F:[I

    .line 432
    .line 433
    invoke-virtual {v5, v12, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    const/4 v2, 0x0

    .line 438
    const/4 v3, -0x1

    .line 439
    invoke-virtual {v1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 440
    .line 441
    .line 442
    move-result v14

    .line 443
    invoke-virtual {v1, v11, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 444
    .line 445
    .line 446
    move-result v2

    .line 447
    const/4 v3, 0x2

    .line 448
    invoke-virtual {v1, v3}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 449
    .line 450
    .line 451
    move-result v5

    .line 452
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 453
    .line 454
    .line 455
    if-eqz v5, :cond_15

    .line 456
    .line 457
    :try_start_5
    invoke-virtual {v9, v12}, Landroid/view/ViewGroup;->generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;

    .line 458
    .line 459
    .line 460
    move-result-object v0
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 461
    goto :goto_a

    .line 462
    :catchall_1
    move-exception v0

    .line 463
    move-object v2, v13

    .line 464
    goto/16 :goto_f

    .line 465
    .line 466
    :catch_0
    nop

    .line 467
    :cond_15
    :goto_a
    if-nez v0, :cond_16

    .line 468
    .line 469
    :try_start_6
    invoke-virtual {v9, v6}, Landroid/view/ViewGroup;->generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;

    .line 470
    .line 471
    .line 472
    move-result-object v0

    .line 473
    :cond_16
    invoke-virtual {v4, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 474
    .line 475
    .line 476
    move-object/from16 v1, p0

    .line 477
    .line 478
    move-object/from16 v5, p7

    .line 479
    .line 480
    move v0, v2

    .line 481
    move-object v3, v4

    .line 482
    move-object v4, v6

    .line 483
    move-object v2, v13

    .line 484
    move-object/from16 v6, p8

    .line 485
    .line 486
    :try_start_7
    invoke-virtual/range {v1 .. v6}, Lׅ/od;->X(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/View;Landroid/util/AttributeSet;Ljava/lang/Object;Lׅ/nd;)V

    .line 487
    .line 488
    .line 489
    const/4 v1, -0x1

    .line 490
    if-eq v14, v1, :cond_17

    .line 491
    .line 492
    invoke-virtual {v3, v14}, Landroid/view/View;->setId(I)V

    .line 493
    .line 494
    .line 495
    goto :goto_b

    .line 496
    :catchall_2
    move-exception v0

    .line 497
    goto :goto_f

    .line 498
    :cond_17
    :goto_b
    if-eqz v0, :cond_1a

    .line 499
    .line 500
    if-eq v0, v11, :cond_19

    .line 501
    .line 502
    const/4 v1, 0x2

    .line 503
    if-eq v0, v1, :cond_18

    .line 504
    .line 505
    goto :goto_c

    .line 506
    :cond_18
    const/16 v0, 0x8

    .line 507
    .line 508
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 509
    .line 510
    .line 511
    goto :goto_c

    .line 512
    :cond_19
    const/4 v0, 0x4

    .line 513
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 514
    .line 515
    .line 516
    goto :goto_c

    .line 517
    :cond_1a
    const/4 v0, 0x0

    .line 518
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 519
    .line 520
    .line 521
    :goto_c
    invoke-virtual {v9, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 522
    .line 523
    .line 524
    if-eqz v6, :cond_1c

    .line 525
    .line 526
    invoke-interface {v6, v3, v9}, Lׅ/nd;->p0(Landroid/view/View;Landroid/view/ViewGroup;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 527
    .line 528
    .line 529
    goto :goto_d

    .line 530
    :cond_1b
    move-object/from16 v6, p8

    .line 531
    .line 532
    goto/16 :goto_9

    .line 533
    .line 534
    :cond_1c
    :goto_d
    invoke-interface {v2}, Landroid/content/res/XmlResourceParser;->close()V

    .line 535
    .line 536
    .line 537
    :goto_e
    invoke-static/range {p1 .. p1}, Lׅ/od;->В(Lorg/xmlpull/v1/XmlPullParser;)V

    .line 538
    .line 539
    .line 540
    goto/16 :goto_10

    .line 541
    .line 542
    :catchall_3
    move-exception v0

    .line 543
    move-object v2, v5

    .line 544
    goto :goto_f

    .line 545
    :cond_1d
    move-object v2, v4

    .line 546
    :try_start_8
    new-instance v0, Landroid/view/InflateException;

    .line 547
    .line 548
    new-instance v1, Ljava/lang/StringBuilder;

    .line 549
    .line 550
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 551
    .line 552
    .line 553
    invoke-interface {v2}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v3

    .line 557
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 558
    .line 559
    .line 560
    const-string v3, ": No start tag found!"

    .line 561
    .line 562
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 563
    .line 564
    .line 565
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v1

    .line 569
    invoke-direct {v0, v1}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 570
    .line 571
    .line 572
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 573
    :catchall_4
    move-exception v0

    .line 574
    move-object v2, v4

    .line 575
    :goto_f
    if-eqz v2, :cond_1e

    .line 576
    .line 577
    invoke-interface {v2}, Landroid/content/res/XmlResourceParser;->close()V

    .line 578
    .line 579
    .line 580
    :cond_1e
    throw v0

    .line 581
    :catch_1
    move-exception v0

    .line 582
    move-object v12, v3

    .line 583
    move/from16 v8, v16

    .line 584
    .line 585
    if-eqz v9, :cond_1f

    .line 586
    .line 587
    goto/16 :goto_10

    .line 588
    .line 589
    :cond_1f
    new-instance v1, Landroid/view/InflateException;

    .line 590
    .line 591
    new-instance v2, Ljava/lang/StringBuilder;

    .line 592
    .line 593
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 594
    .line 595
    .line 596
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getPositionDescription()Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object v3

    .line 600
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 601
    .line 602
    .line 603
    const-string v3, ": "

    .line 604
    .line 605
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 606
    .line 607
    .line 608
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 609
    .line 610
    .line 611
    move-result-object v0

    .line 612
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 613
    .line 614
    .line 615
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 616
    .line 617
    .line 618
    move-result-object v0

    .line 619
    invoke-direct {v1, v0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 620
    .line 621
    .line 622
    throw v1

    .line 623
    :cond_20
    new-instance v0, Landroid/view/InflateException;

    .line 624
    .line 625
    const-string v1, "<include /> can only be used inside of a ViewGroup"

    .line 626
    .line 627
    invoke-direct {v0, v1}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 628
    .line 629
    .line 630
    throw v0

    .line 631
    :cond_21
    new-instance v0, Landroid/view/InflateException;

    .line 632
    .line 633
    const-string v1, "<include /> cannot be the root element"

    .line 634
    .line 635
    invoke-direct {v0, v1}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 636
    .line 637
    .line 638
    throw v0

    .line 639
    :pswitch_1
    move-object/from16 v7, p2

    .line 640
    .line 641
    move-object/from16 v15, p4

    .line 642
    .line 643
    move-object/from16 v12, p5

    .line 644
    .line 645
    move-object/from16 v6, p8

    .line 646
    .line 647
    move v8, v3

    .line 648
    invoke-virtual {v7}, Landroid/view/View;->requestFocus()Z

    .line 649
    .line 650
    .line 651
    invoke-static/range {p1 .. p1}, Lׅ/od;->В(Lorg/xmlpull/v1/XmlPullParser;)V

    .line 652
    .line 653
    .line 654
    goto :goto_10

    .line 655
    :pswitch_2
    new-instance v0, Landroid/view/InflateException;

    .line 656
    .line 657
    const-string v1, "<merge /> must be the root element"

    .line 658
    .line 659
    invoke-direct {v0, v1}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 660
    .line 661
    .line 662
    throw v0

    .line 663
    :pswitch_3
    move-object/from16 v7, p2

    .line 664
    .line 665
    move-object/from16 v15, p4

    .line 666
    .line 667
    move-object/from16 v12, p5

    .line 668
    .line 669
    move-object/from16 v6, p8

    .line 670
    .line 671
    move v8, v3

    .line 672
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 673
    .line 674
    .line 675
    move-result-object v0

    .line 676
    sget-object v1, Lׅ/m91;->S0:[I

    .line 677
    .line 678
    invoke-virtual {v0, v12, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 679
    .line 680
    .line 681
    move-result-object v0

    .line 682
    const/4 v2, 0x0

    .line 683
    invoke-virtual {v0, v11, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 684
    .line 685
    .line 686
    move-result v1

    .line 687
    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 688
    .line 689
    .line 690
    move-result-object v2

    .line 691
    invoke-virtual {v7, v1, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 692
    .line 693
    .line 694
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    .line 695
    .line 696
    .line 697
    invoke-static/range {p1 .. p1}, Lׅ/od;->В(Lorg/xmlpull/v1/XmlPullParser;)V

    .line 698
    .line 699
    .line 700
    :goto_10
    move v3, v8

    .line 701
    goto/16 :goto_0

    .line 702
    .line 703
    :goto_11
    if-eqz p6, :cond_22

    .line 704
    .line 705
    invoke-static {v7}, Landroid/view/PowerUIViewWrapper;->callOnFinishInflate(Landroid/view/View;)V

    .line 706
    .line 707
    .line 708
    :cond_22
    return-void

    .line 709
    :sswitch_data_0
    .sparse-switch
        0x1bf9a -> :sswitch_3
        0x62fa438 -> :sswitch_2
        0x4c4bb389 -> :sswitch_1
        0x73c954a8 -> :sswitch_0
    .end sparse-switch

    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public abstract y(Landroid/view/View;ILjava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/Object;)Landroid/view/View;
.end method

.method public final А(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v4, p4

    .line 8
    .line 9
    const-string v5, ": Error inflating view "

    .line 10
    .line 11
    const-string v6, ""

    .line 12
    .line 13
    iget-object v0, v1, Lׅ/od;->В:Lׅ/cy0;

    .line 14
    .line 15
    sget-object v7, Lׅ/od;->у:[Ljava/lang/StackTraceElement;

    .line 16
    .line 17
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    .line 19
    const/16 v9, 0x1d

    .line 20
    .line 21
    if-lt v8, v9, :cond_0

    .line 22
    .line 23
    invoke-super/range {p0 .. p4}, Landroid/view/LayoutInflater;->createView(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0

    .line 28
    :cond_0
    iget-object v8, v1, Lׅ/od;->X:[Ljava/lang/Object;

    .line 29
    .line 30
    :try_start_0
    invoke-virtual {v0, v2}, Lׅ/cy0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v10

    .line 34
    check-cast v10, Ljava/lang/reflect/Constructor;

    .line 35
    .line 36
    iget-object v11, v1, Lׅ/od;->A:Landroid/view/LayoutInflater$Filter;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    const-class v12, Landroid/view/View;

    .line 39
    .line 40
    const/4 v13, 0x0

    .line 41
    const/4 v14, 0x1

    .line 42
    if-nez v10, :cond_6

    .line 43
    .line 44
    :try_start_1
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 45
    .line 46
    .line 47
    move-result-object v10

    .line 48
    if-eqz v3, :cond_1

    .line 49
    .line 50
    new-instance v15, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v15

    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    goto/16 :goto_7

    .line 68
    .line 69
    :catch_0
    move-exception v0

    .line 70
    goto/16 :goto_8

    .line 71
    .line 72
    :catch_1
    move-exception v0

    .line 73
    goto/16 :goto_9

    .line 74
    .line 75
    :catch_2
    move-exception v0

    .line 76
    goto/16 :goto_a

    .line 77
    .line 78
    :catch_3
    move-exception v0

    .line 79
    goto/16 :goto_b

    .line 80
    .line 81
    :cond_1
    move-object v15, v2

    .line 82
    :goto_0
    invoke-virtual {v10, v15}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    move-result-object v10

    .line 86
    invoke-virtual {v10, v12}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    move-result-object v10

    .line 90
    if-eqz v11, :cond_3

    .line 91
    .line 92
    invoke-interface {v11, v10}, Landroid/view/LayoutInflater$Filter;->onLoadClass(Ljava/lang/Class;)Z

    .line 93
    .line 94
    .line 95
    move-result v11

    .line 96
    if-eqz v11, :cond_2

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_2
    invoke-static/range {p2 .. p4}, Lׅ/od;->A(Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/InflateException;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    throw v0
    :try_end_1
    .catch Ljava/lang/ClassCastException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 104
    :cond_3
    :goto_1
    :try_start_2
    sget-object v11, Lׅ/od;->K:[Ljava/lang/Class;

    .line 105
    .line 106
    invoke-virtual {v10, v11}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 107
    .line 108
    .line 109
    move-result-object v10

    .line 110
    invoke-virtual {v10, v14}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_2 .. :try_end_2} :catch_4
    .catch Ljava/lang/ClassCastException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 111
    .line 112
    .line 113
    :try_start_3
    invoke-virtual {v0, v2, v10}, Lׅ/cy0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    goto/16 :goto_6

    .line 117
    .line 118
    :catch_4
    iget-object v8, v1, Lׅ/od;->x:[Ljava/lang/Object;

    .line 119
    .line 120
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I
    :try_end_3
    .catch Ljava/lang/ClassCastException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 121
    .line 122
    if-ge v0, v9, :cond_4

    .line 123
    .line 124
    if-nez v8, :cond_4

    .line 125
    .line 126
    :try_start_4
    const-class v0, Landroid/view/LayoutInflater;

    .line 127
    .line 128
    const-string v9, "mConstructorArgs"

    .line 129
    .line 130
    invoke-virtual {v0, v9}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {v0, v14}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    move-object v9, v0

    .line 142
    check-cast v9, [Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 143
    .line 144
    :try_start_5
    iput-object v9, v1, Lׅ/od;->x:[Ljava/lang/Object;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 145
    .line 146
    move-object v8, v9

    .line 147
    goto :goto_3

    .line 148
    :catchall_1
    move-exception v0

    .line 149
    move-object v8, v9

    .line 150
    goto :goto_2

    .line 151
    :catchall_2
    move-exception v0

    .line 152
    :goto_2
    :try_start_6
    const-string v9, "BaseLayoutInflater"

    .line 153
    .line 154
    invoke-static {v9, v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 155
    .line 156
    .line 157
    :cond_4
    :goto_3
    if-nez v8, :cond_5

    .line 158
    .line 159
    const/4 v0, 0x2

    .line 160
    new-array v8, v0, [Ljava/lang/Object;

    .line 161
    .line 162
    iput-object v8, v1, Lׅ/od;->x:[Ljava/lang/Object;

    .line 163
    .line 164
    :cond_5
    aput-object p1, v8, v13

    .line 165
    .line 166
    invoke-super {v1, v2, v3, v4}, Landroid/view/LayoutInflater;->createView(Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/View;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    const/4 v9, 0x0

    .line 171
    aput-object v9, v8, v13

    .line 172
    .line 173
    return-object v0

    .line 174
    :cond_6
    if-eqz v11, :cond_c

    .line 175
    .line 176
    iget-object v0, v1, Lׅ/od;->А:Ljava/util/HashMap;

    .line 177
    .line 178
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    check-cast v0, Ljava/lang/Boolean;

    .line 183
    .line 184
    if-nez v0, :cond_a

    .line 185
    .line 186
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    if-eqz v3, :cond_7

    .line 191
    .line 192
    new-instance v9, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v9

    .line 207
    goto :goto_4

    .line 208
    :cond_7
    move-object v9, v2

    .line 209
    :goto_4
    invoke-virtual {v0, v9}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {v0, v12}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    invoke-interface {v11, v0}, Landroid/view/LayoutInflater$Filter;->onLoadClass(Ljava/lang/Class;)Z

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    iget-object v9, v1, Lׅ/od;->А:Ljava/util/HashMap;

    .line 222
    .line 223
    if-eqz v0, :cond_8

    .line 224
    .line 225
    sget-object v11, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 226
    .line 227
    goto :goto_5

    .line 228
    :cond_8
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 229
    .line 230
    :goto_5
    invoke-virtual {v9, v2, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    if-eqz v0, :cond_9

    .line 234
    .line 235
    goto :goto_6

    .line 236
    :cond_9
    invoke-static/range {p2 .. p4}, Lׅ/od;->A(Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/InflateException;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    throw v0

    .line 241
    :cond_a
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 242
    .line 243
    invoke-virtual {v0, v9}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v0

    .line 247
    if-nez v0, :cond_b

    .line 248
    .line 249
    goto :goto_6

    .line 250
    :cond_b
    invoke-static/range {p2 .. p4}, Lׅ/od;->A(Ljava/lang/String;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/InflateException;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    throw v0

    .line 255
    :cond_c
    :goto_6
    aput-object v4, v8, v14

    .line 256
    .line 257
    invoke-virtual {v10, v8}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    check-cast v0, Landroid/view/View;

    .line 262
    .line 263
    instance-of v9, v0, Landroid/view/ViewStub;

    .line 264
    .line 265
    if-eqz v9, :cond_d

    .line 266
    .line 267
    move-object v9, v0

    .line 268
    check-cast v9, Landroid/view/ViewStub;

    .line 269
    .line 270
    aget-object v8, v8, v13

    .line 271
    .line 272
    check-cast v8, Landroid/content/Context;

    .line 273
    .line 274
    invoke-virtual {v1, v8}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 275
    .line 276
    .line 277
    move-result-object v8

    .line 278
    invoke-virtual {v9, v8}, Landroid/view/ViewStub;->setLayoutInflater(Landroid/view/LayoutInflater;)V
    :try_end_6
    .catch Ljava/lang/ClassCastException; {:try_start_6 .. :try_end_6} :catch_3
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_6 .. :try_end_6} :catch_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 279
    .line 280
    .line 281
    :cond_d
    return-object v0

    .line 282
    :goto_7
    throw v0

    .line 283
    :goto_8
    new-instance v6, Landroid/view/InflateException;

    .line 284
    .line 285
    new-instance v8, Ljava/lang/StringBuilder;

    .line 286
    .line 287
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 288
    .line 289
    .line 290
    invoke-interface {v4}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v4

    .line 294
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    if-eqz v3, :cond_e

    .line 301
    .line 302
    invoke-static {v3, v2}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    :cond_e
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 307
    .line 308
    .line 309
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    invoke-direct {v6, v2, v0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v6, v7}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    .line 317
    .line 318
    .line 319
    throw v6

    .line 320
    :goto_9
    throw v0

    .line 321
    :goto_a
    new-instance v8, Landroid/view/InflateException;

    .line 322
    .line 323
    new-instance v9, Ljava/lang/StringBuilder;

    .line 324
    .line 325
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 326
    .line 327
    .line 328
    invoke-interface {v4}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v4

    .line 332
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 336
    .line 337
    .line 338
    if-eqz v3, :cond_f

    .line 339
    .line 340
    invoke-static {v3, v2}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    :cond_f
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    const-string v2, " "

    .line 348
    .line 349
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    invoke-virtual {v0}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    if-eqz v2, :cond_10

    .line 357
    .line 358
    invoke-virtual {v0}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    .line 359
    .line 360
    .line 361
    move-result-object v2

    .line 362
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v6

    .line 366
    :cond_10
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 367
    .line 368
    .line 369
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    invoke-direct {v8, v2, v0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v8, v7}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    .line 377
    .line 378
    .line 379
    throw v8

    .line 380
    :goto_b
    new-instance v5, Landroid/view/InflateException;

    .line 381
    .line 382
    new-instance v6, Ljava/lang/StringBuilder;

    .line 383
    .line 384
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 385
    .line 386
    .line 387
    invoke-interface {v4}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v4

    .line 391
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    const-string v4, ": Class is not a View "

    .line 395
    .line 396
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 397
    .line 398
    .line 399
    if-eqz v3, :cond_11

    .line 400
    .line 401
    invoke-static {v3, v2}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v2

    .line 405
    :cond_11
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 406
    .line 407
    .line 408
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v2

    .line 412
    invoke-direct {v5, v2, v0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v5, v7}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    .line 416
    .line 417
    .line 418
    throw v5
.end method

.method public abstract Х(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/ViewGroup;ZILׅ/nd;)Landroid/view/View;
.end method

.method public final х(ILandroid/view/ViewGroup;ILׅ/nd;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/LayoutInflater;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getLayout(I)Landroid/content/res/XmlResourceParser;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    :try_start_0
    iput p1, p0, Lׅ/od;->х:I

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    move-object v1, p0

    .line 17
    move-object v3, p2

    .line 18
    move v5, p3

    .line 19
    move-object v6, p4

    .line 20
    invoke-virtual/range {v1 .. v6}, Lׅ/od;->Х(Lorg/xmlpull/v1/XmlPullParser;Landroid/view/ViewGroup;ZILׅ/nd;)Landroid/view/View;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    invoke-interface {v2}, Landroid/content/res/XmlResourceParser;->close()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    move-object p1, v0

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    :try_start_1
    invoke-interface {v2}, Landroid/content/res/XmlResourceParser;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_1
    move-exception v0

    .line 36
    move-object p2, v0

    .line 37
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    :goto_0
    throw p1
.end method
