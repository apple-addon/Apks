.class public Lcom/maxmpz/audioplayer/preference/TagsEdit;
.super Lׅ/vz1;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# static fields
.field public static final synthetic R:I


# instance fields
.field public M:Z

.field public N:Ljava/lang/String;

.field public Q:Ljava/util/regex/Pattern;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    const/16 v5, 0xe

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/preference/TagsEdit;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 2
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/preference/TagsEdit;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 3
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/preference/TagsEdit;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/vz1;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    const-string p1, "\u001f"

    iput-object p1, p0, Lcom/maxmpz/audioplayer/preference/TagsEdit;->N:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 6
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/preference/TagsEdit;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final y1(Ljava/lang/String;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lׅ/vz1;->v1(Ljava/util/ArrayList;)V

    .line 3
    .line 4
    .line 5
    if-eqz p1, :cond_8

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_3

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/TagsEdit;->Q:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, Lcom/maxmpz/audioplayer/preference/TagsEdit;->N:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {v1}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iput-object v1, p0, Lcom/maxmpz/audioplayer/preference/TagsEdit;->Q:Ljava/util/regex/Pattern;

    .line 29
    .line 30
    :cond_1
    iget-boolean v2, p0, Lׅ/vz1;->E:Z

    .line 31
    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    iget v2, p0, Lׅ/vz1;->w:I

    .line 35
    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    iget v2, p0, Lׅ/vz1;->w:I

    .line 40
    .line 41
    :goto_0
    invoke-virtual {v1, p1, v2}, Ljava/util/regex/Pattern;->split(Ljava/lang/CharSequence;I)[Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    array-length v2, p1

    .line 50
    iget v3, p0, Lׅ/vz1;->w:I

    .line 51
    .line 52
    if-le v2, v3, :cond_3

    .line 53
    .line 54
    move v2, v3

    .line 55
    :cond_3
    const/4 v3, 0x0

    .line 56
    const/4 v4, 0x0

    .line 57
    :goto_1
    if-ge v4, v2, :cond_6

    .line 58
    .line 59
    aget-object v5, p1, v4

    .line 60
    .line 61
    if-eqz v5, :cond_5

    .line 62
    .line 63
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    if-nez v6, :cond_4

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_4
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    if-lez v6, :cond_5

    .line 75
    .line 76
    invoke-virtual {p0, v1, v0, v5, v3}, Lׅ/vz1;->u1(Landroid/content/Context;Landroid/view/View;Ljava/lang/String;Z)Lׅ/uz1;

    .line 77
    .line 78
    .line 79
    :cond_5
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_6
    iget-boolean v2, p0, Lׅ/vz1;->E:Z

    .line 83
    .line 84
    if-eqz v2, :cond_7

    .line 85
    .line 86
    array-length p1, p1

    .line 87
    iget v2, p0, Lׅ/vz1;->w:I

    .line 88
    .line 89
    if-le p1, v2, :cond_7

    .line 90
    .line 91
    const-string p1, "..."

    .line 92
    .line 93
    invoke-virtual {p0, v1, v0, p1, v3}, Lׅ/vz1;->u1(Landroid/content/Context;Landroid/view/View;Ljava/lang/String;Z)Lׅ/uz1;

    .line 94
    .line 95
    .line 96
    :cond_7
    invoke-virtual {p0}, Lׅ/vz1;->x1()V

    .line 97
    .line 98
    .line 99
    :cond_8
    :goto_3
    return-void
.end method
