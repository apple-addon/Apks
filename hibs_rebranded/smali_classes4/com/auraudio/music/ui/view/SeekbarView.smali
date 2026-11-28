.class public Lcom/auraudio/music/ui/view/SeekbarView;
.super Landroid/view/View;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/view/SeekbarView$a;
    }
.end annotation


# static fields
.field public static final E:[I

.field public static final H:[I


# instance fields
.field public C:[I

.field public D:Lcom/auraudio/music/ui/view/SeekBarGroup;

.field public a:Landroid/content/Context;

.field public b:F

.field public c:F

.field public d:I

.field public e:Lcom/auraudio/music/ui/view/SeekbarView$a;

.field public f:Landroid/widget/ScrollView;

.field public g:I

.field public h:I

.field public i:F

.field public j:Z

.field public k:Z

.field public l:Z

.field public m:Z

.field public n:F

.field public o:F

.field public p:F

.field public q:F

.field public r:Landroid/graphics/SweepGradient;

.field public s:Z

.field public t:F

.field public u:Landroid/graphics/Bitmap;

.field public final v:I

.field public w:Landroid/view/MotionEvent;

.field public x:Landroid/view/MotionEvent;

.field public y:J

.field public z:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const v0, -0xff0100

    .line 2
    .line 3
    .line 4
    const v1, -0xffff01

    .line 5
    .line 6
    .line 7
    const/high16 v2, -0x10000

    .line 8
    .line 9
    filled-new-array {v0, v0, v1, v2, v2}, [I

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/auraudio/music/ui/view/SeekbarView;->E:[I

    .line 14
    .line 15
    const/16 v0, -0x100

    .line 16
    .line 17
    filled-new-array {v0, v0, v1, v2, v0}, [I

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/auraudio/music/ui/view/SeekbarView;->H:[I

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 49

    move-object/from16 v0, p0

    .line 47
    invoke-direct/range {p0 .. p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x0

    .line 48
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->i:F

    const/4 v2, 0x1

    .line 49
    iput-boolean v2, v0, Lcom/auraudio/music/ui/view/SeekbarView;->j:Z

    const/4 v2, 0x0

    .line 50
    iput-boolean v2, v0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 51
    iput-boolean v2, v0, Lcom/auraudio/music/ui/view/SeekbarView;->l:Z

    .line 52
    iput-boolean v2, v0, Lcom/auraudio/music/ui/view/SeekbarView;->m:Z

    .line 53
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->n:F

    .line 54
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->o:F

    .line 55
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->p:F

    .line 56
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->q:F

    .line 57
    iput-boolean v2, v0, Lcom/auraudio/music/ui/view/SeekbarView;->s:Z

    .line 58
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v3, 0x7f080444

    invoke-static {v1, v3}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    const/16 v1, 0x12c

    .line 59
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->v:I

    const/16 v1, 0xd5

    const/16 v3, 0x4c

    const/16 v4, 0x39

    .line 60
    invoke-static {v4, v1, v3}, Landroid/graphics/Color;->rgb(III)I

    move-result v5

    const/16 v1, 0xd4

    const/16 v3, 0x4e

    const/16 v6, 0x38

    invoke-static {v6, v1, v3}, Landroid/graphics/Color;->rgb(III)I

    move-result v1

    const/16 v3, 0x50

    const/16 v13, 0xd3

    invoke-static {v6, v13, v3}, Landroid/graphics/Color;->rgb(III)I

    move-result v7

    const/16 v3, 0xd2

    const/16 v6, 0x53

    .line 61
    invoke-static {v4, v3, v6}, Landroid/graphics/Color;->rgb(III)I

    move-result v8

    const/16 v3, 0x35

    const/16 v4, 0xc1

    const/16 v14, 0x7c

    invoke-static {v3, v4, v14}, Landroid/graphics/Color;->rgb(III)I

    move-result v9

    const/16 v3, 0x34

    const/16 v4, 0xbc

    const/16 v15, 0x89

    invoke-static {v3, v4, v15}, Landroid/graphics/Color;->rgb(III)I

    move-result v10

    const/16 v3, 0xa2

    const/16 v6, 0x32

    const/16 v12, 0xb1

    invoke-static {v6, v12, v3}, Landroid/graphics/Color;->rgb(III)I

    move-result v11

    const/16 v3, 0x31

    const/16 v6, 0xac

    invoke-static {v3, v6, v12}, Landroid/graphics/Color;->rgb(III)I

    move-result v3

    move v6, v1

    const/16 v1, 0xb1

    move v12, v3

    filled-new-array/range {v5 .. v12}, [I

    move-result-object v3

    iput-object v3, v0, Lcom/auraudio/music/ui/view/SeekbarView;->z:[I

    const/16 v3, 0xff

    .line 62
    invoke-static {v3, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v16

    const/16 v5, 0xfb

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v17

    const/16 v5, 0xf8

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v18

    const/16 v5, 0xf5

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v19

    const/16 v5, 0xf1

    .line 63
    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v20

    const/16 v5, 0xeb

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v21

    const/16 v5, 0xe7

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v22

    const/16 v5, 0xe3

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v23

    const/16 v5, 0xde

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v24

    const/16 v5, 0xd9

    .line 64
    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v25

    invoke-static {v3, v13, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v26

    const/16 v5, 0xcd

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v27

    const/16 v5, 0xc8

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v28

    const/16 v5, 0xc2

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v29

    .line 65
    invoke-static {v3, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v30

    const/16 v4, 0xb7

    invoke-static {v3, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v31

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v32

    const/16 v1, 0xab

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v33

    const/16 v1, 0xa7

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v34

    const/16 v1, 0xa1

    .line 66
    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v35

    const/16 v1, 0x9c

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v36

    const/16 v1, 0x96

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v37

    const/16 v1, 0x93

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v38

    const/16 v1, 0x8e

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v39

    .line 67
    invoke-static {v3, v15, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v40

    const/16 v1, 0x85

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v41

    const/16 v1, 0x81

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v42

    invoke-static {v3, v14, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v43

    const/16 v1, 0x79

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v44

    const/16 v1, 0x76

    .line 68
    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v45

    const/16 v1, 0x73

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v46

    const/16 v1, 0x71

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v47

    const/16 v1, 0x6e

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v48

    filled-new-array/range {v16 .. v48}, [I

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->C:[I

    move-object/from16 v1, p1

    .line 69
    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->a:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 49

    move-object/from16 v0, p0

    .line 24
    invoke-direct/range {p0 .. p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v1, 0x0

    .line 25
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->i:F

    const/4 v2, 0x1

    .line 26
    iput-boolean v2, v0, Lcom/auraudio/music/ui/view/SeekbarView;->j:Z

    const/4 v2, 0x0

    .line 27
    iput-boolean v2, v0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 28
    iput-boolean v2, v0, Lcom/auraudio/music/ui/view/SeekbarView;->l:Z

    .line 29
    iput-boolean v2, v0, Lcom/auraudio/music/ui/view/SeekbarView;->m:Z

    .line 30
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->n:F

    .line 31
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->o:F

    .line 32
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->p:F

    .line 33
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->q:F

    .line 34
    iput-boolean v2, v0, Lcom/auraudio/music/ui/view/SeekbarView;->s:Z

    .line 35
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v3, 0x7f080444

    invoke-static {v1, v3}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    const/16 v1, 0x12c

    .line 36
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->v:I

    const/16 v1, 0xd5

    const/16 v3, 0x4c

    const/16 v4, 0x39

    .line 37
    invoke-static {v4, v1, v3}, Landroid/graphics/Color;->rgb(III)I

    move-result v5

    const/16 v1, 0xd4

    const/16 v3, 0x4e

    const/16 v6, 0x38

    invoke-static {v6, v1, v3}, Landroid/graphics/Color;->rgb(III)I

    move-result v1

    const/16 v3, 0x50

    const/16 v13, 0xd3

    invoke-static {v6, v13, v3}, Landroid/graphics/Color;->rgb(III)I

    move-result v7

    const/16 v3, 0xd2

    const/16 v6, 0x53

    .line 38
    invoke-static {v4, v3, v6}, Landroid/graphics/Color;->rgb(III)I

    move-result v8

    const/16 v3, 0x35

    const/16 v4, 0xc1

    const/16 v14, 0x7c

    invoke-static {v3, v4, v14}, Landroid/graphics/Color;->rgb(III)I

    move-result v9

    const/16 v3, 0x34

    const/16 v4, 0xbc

    const/16 v15, 0x89

    invoke-static {v3, v4, v15}, Landroid/graphics/Color;->rgb(III)I

    move-result v10

    const/16 v3, 0xa2

    const/16 v6, 0x32

    const/16 v12, 0xb1

    invoke-static {v6, v12, v3}, Landroid/graphics/Color;->rgb(III)I

    move-result v11

    const/16 v3, 0x31

    const/16 v6, 0xac

    invoke-static {v3, v6, v12}, Landroid/graphics/Color;->rgb(III)I

    move-result v3

    move v6, v1

    const/16 v1, 0xb1

    move v12, v3

    filled-new-array/range {v5 .. v12}, [I

    move-result-object v3

    iput-object v3, v0, Lcom/auraudio/music/ui/view/SeekbarView;->z:[I

    const/16 v3, 0xff

    .line 39
    invoke-static {v3, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v16

    const/16 v5, 0xfb

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v17

    const/16 v5, 0xf8

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v18

    const/16 v5, 0xf5

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v19

    const/16 v5, 0xf1

    .line 40
    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v20

    const/16 v5, 0xeb

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v21

    const/16 v5, 0xe7

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v22

    const/16 v5, 0xe3

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v23

    const/16 v5, 0xde

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v24

    const/16 v5, 0xd9

    .line 41
    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v25

    invoke-static {v3, v13, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v26

    const/16 v5, 0xcd

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v27

    const/16 v5, 0xc8

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v28

    const/16 v5, 0xc2

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v29

    .line 42
    invoke-static {v3, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v30

    const/16 v4, 0xb7

    invoke-static {v3, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v31

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v32

    const/16 v1, 0xab

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v33

    const/16 v1, 0xa7

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v34

    const/16 v1, 0xa1

    .line 43
    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v35

    const/16 v1, 0x9c

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v36

    const/16 v1, 0x96

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v37

    const/16 v1, 0x93

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v38

    const/16 v1, 0x8e

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v39

    .line 44
    invoke-static {v3, v15, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v40

    const/16 v1, 0x85

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v41

    const/16 v1, 0x81

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v42

    invoke-static {v3, v14, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v43

    const/16 v1, 0x79

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v44

    const/16 v1, 0x76

    .line 45
    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v45

    const/16 v1, 0x73

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v46

    const/16 v1, 0x71

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v47

    const/16 v1, 0x6e

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v48

    filled-new-array/range {v16 .. v48}, [I

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->C:[I

    move-object/from16 v1, p1

    .line 46
    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->a:Landroid/content/Context;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 49

    move-object/from16 v0, p0

    .line 1
    invoke-direct/range {p0 .. p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 v1, 0x0

    .line 2
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->i:F

    const/4 v2, 0x1

    .line 3
    iput-boolean v2, v0, Lcom/auraudio/music/ui/view/SeekbarView;->j:Z

    const/4 v2, 0x0

    .line 4
    iput-boolean v2, v0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 5
    iput-boolean v2, v0, Lcom/auraudio/music/ui/view/SeekbarView;->l:Z

    .line 6
    iput-boolean v2, v0, Lcom/auraudio/music/ui/view/SeekbarView;->m:Z

    .line 7
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->n:F

    .line 8
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->o:F

    .line 9
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->p:F

    .line 10
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->q:F

    .line 11
    iput-boolean v2, v0, Lcom/auraudio/music/ui/view/SeekbarView;->s:Z

    .line 12
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v3, 0x7f080444

    invoke-static {v1, v3}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    const/16 v1, 0x12c

    .line 13
    iput v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->v:I

    const/16 v1, 0xd5

    const/16 v3, 0x4c

    const/16 v4, 0x39

    .line 14
    invoke-static {v4, v1, v3}, Landroid/graphics/Color;->rgb(III)I

    move-result v5

    const/16 v1, 0xd4

    const/16 v3, 0x4e

    const/16 v6, 0x38

    invoke-static {v6, v1, v3}, Landroid/graphics/Color;->rgb(III)I

    move-result v1

    const/16 v3, 0x50

    const/16 v13, 0xd3

    invoke-static {v6, v13, v3}, Landroid/graphics/Color;->rgb(III)I

    move-result v7

    const/16 v3, 0xd2

    const/16 v6, 0x53

    .line 15
    invoke-static {v4, v3, v6}, Landroid/graphics/Color;->rgb(III)I

    move-result v8

    const/16 v3, 0x35

    const/16 v4, 0xc1

    const/16 v14, 0x7c

    invoke-static {v3, v4, v14}, Landroid/graphics/Color;->rgb(III)I

    move-result v9

    const/16 v3, 0x34

    const/16 v4, 0xbc

    const/16 v15, 0x89

    invoke-static {v3, v4, v15}, Landroid/graphics/Color;->rgb(III)I

    move-result v10

    const/16 v3, 0xa2

    const/16 v6, 0x32

    const/16 v12, 0xb1

    invoke-static {v6, v12, v3}, Landroid/graphics/Color;->rgb(III)I

    move-result v11

    const/16 v3, 0x31

    const/16 v6, 0xac

    invoke-static {v3, v6, v12}, Landroid/graphics/Color;->rgb(III)I

    move-result v3

    move v6, v1

    const/16 v1, 0xb1

    move v12, v3

    filled-new-array/range {v5 .. v12}, [I

    move-result-object v3

    iput-object v3, v0, Lcom/auraudio/music/ui/view/SeekbarView;->z:[I

    const/16 v3, 0xff

    .line 16
    invoke-static {v3, v3, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v16

    const/16 v5, 0xfb

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v17

    const/16 v5, 0xf8

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v18

    const/16 v5, 0xf5

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v19

    const/16 v5, 0xf1

    .line 17
    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v20

    const/16 v5, 0xeb

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v21

    const/16 v5, 0xe7

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v22

    const/16 v5, 0xe3

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v23

    const/16 v5, 0xde

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v24

    const/16 v5, 0xd9

    .line 18
    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v25

    invoke-static {v3, v13, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v26

    const/16 v5, 0xcd

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v27

    const/16 v5, 0xc8

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v28

    const/16 v5, 0xc2

    invoke-static {v3, v5, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v29

    .line 19
    invoke-static {v3, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v30

    const/16 v4, 0xb7

    invoke-static {v3, v4, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v31

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v32

    const/16 v1, 0xab

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v33

    const/16 v1, 0xa7

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v34

    const/16 v1, 0xa1

    .line 20
    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v35

    const/16 v1, 0x9c

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v36

    const/16 v1, 0x96

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v37

    const/16 v1, 0x93

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v38

    const/16 v1, 0x8e

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v39

    .line 21
    invoke-static {v3, v15, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v40

    const/16 v1, 0x85

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v41

    const/16 v1, 0x81

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v42

    invoke-static {v3, v14, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v43

    const/16 v1, 0x79

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v44

    const/16 v1, 0x76

    .line 22
    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v45

    const/16 v1, 0x73

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v46

    const/16 v1, 0x71

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v47

    const/16 v1, 0x6e

    invoke-static {v3, v1, v2}, Landroid/graphics/Color;->rgb(III)I

    move-result v48

    filled-new-array/range {v16 .. v48}, [I

    move-result-object v1

    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->C:[I

    move-object/from16 v1, p1

    .line 23
    iput-object v1, v0, Lcom/auraudio/music/ui/view/SeekbarView;->a:Landroid/content/Context;

    return-void
.end method

.method public static r(Landroid/content/Context;F)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    .line 10
    .line 11
    div-float/2addr p1, p0

    .line 12
    const/high16 p0, 0x3f000000    # 0.5f

    .line 13
    .line 14
    add-float/2addr p1, p0

    .line 15
    float-to-int p0, p1

    .line 16
    return p0
.end method


# virtual methods
.method public final a()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->o:F

    .line 6
    .line 7
    iget v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->n:F

    .line 8
    .line 9
    sub-float/2addr v1, v2

    .line 10
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/high16 v2, 0x40000000    # 2.0f

    .line 15
    .line 16
    cmpg-float v1, v1, v2

    .line 17
    .line 18
    if-gez v1, :cond_0

    .line 19
    .line 20
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->o:F

    .line 21
    .line 22
    div-int/lit8 v0, v0, 0x3

    .line 23
    .line 24
    int-to-float v2, v0

    .line 25
    cmpl-float v2, v1, v2

    .line 26
    .line 27
    if-lez v2, :cond_0

    .line 28
    .line 29
    mul-int/lit8 v0, v0, 0x2

    .line 30
    .line 31
    int-to-float v0, v0

    .line 32
    cmpg-float v0, v1, v0

    .line 33
    .line 34
    if-gtz v0, :cond_0

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    :goto_0
    return v0
.end method

.method public final b()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->o:F

    .line 6
    .line 7
    iget v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->n:F

    .line 8
    .line 9
    sub-float/2addr v1, v2

    .line 10
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/high16 v2, 0x40000000    # 2.0f

    .line 15
    .line 16
    cmpg-float v1, v1, v2

    .line 17
    .line 18
    if-gez v1, :cond_0

    .line 19
    .line 20
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->o:F

    .line 21
    .line 22
    div-int/lit8 v0, v0, 0x3

    .line 23
    .line 24
    int-to-float v0, v0

    .line 25
    cmpg-float v0, v1, v0

    .line 26
    .line 27
    if-gtz v0, :cond_0

    .line 28
    .line 29
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->n:F

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/view/SeekbarView;->n(F)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v0, 0x0

    .line 40
    :goto_0
    return v0
.end method

.method public final c()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->o:F

    .line 6
    .line 7
    iget v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->n:F

    .line 8
    .line 9
    sub-float/2addr v1, v2

    .line 10
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/high16 v2, 0x40000000    # 2.0f

    .line 15
    .line 16
    cmpg-float v1, v1, v2

    .line 17
    .line 18
    if-gez v1, :cond_0

    .line 19
    .line 20
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->o:F

    .line 21
    .line 22
    div-int/lit8 v2, v0, 0x3

    .line 23
    .line 24
    mul-int/lit8 v2, v2, 0x2

    .line 25
    .line 26
    int-to-float v2, v2

    .line 27
    cmpl-float v2, v1, v2

    .line 28
    .line 29
    if-lez v2, :cond_0

    .line 30
    .line 31
    int-to-float v0, v0

    .line 32
    cmpg-float v0, v1, v0

    .line 33
    .line 34
    if-gez v0, :cond_0

    .line 35
    .line 36
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->n:F

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/view/SeekbarView;->n(F)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_0

    .line 43
    .line 44
    const/4 v0, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const/4 v0, 0x0

    .line 47
    :goto_0
    return v0
.end method

.method public d()D
    .locals 8

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->t:F

    .line 2
    .line 3
    float-to-double v1, v0

    .line 4
    const-wide/high16 v3, 0x3ff8000000000000L    # 1.5

    .line 5
    .line 6
    cmpg-double v5, v1, v3

    .line 7
    .line 8
    if-gtz v5, :cond_0

    .line 9
    .line 10
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 11
    .line 12
    add-int/lit8 v0, v0, -0x23

    .line 13
    .line 14
    :goto_0
    int-to-float v0, v0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    float-to-double v1, v0

    .line 17
    const-wide/high16 v5, 0x4000000000000000L    # 2.0

    .line 18
    .line 19
    cmpg-double v7, v1, v5

    .line 20
    .line 21
    if-gtz v7, :cond_1

    .line 22
    .line 23
    float-to-double v1, v0

    .line 24
    cmpl-double v7, v1, v3

    .line 25
    .line 26
    if-lez v7, :cond_1

    .line 27
    .line 28
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 29
    .line 30
    add-int/lit8 v0, v0, -0x2a

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    float-to-double v1, v0

    .line 34
    const-wide/high16 v3, 0x4008000000000000L    # 3.0

    .line 35
    .line 36
    cmpg-double v7, v1, v3

    .line 37
    .line 38
    if-gtz v7, :cond_2

    .line 39
    .line 40
    float-to-double v0, v0

    .line 41
    cmpl-double v2, v0, v5

    .line 42
    .line 43
    if-lez v2, :cond_2

    .line 44
    .line 45
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 46
    .line 47
    add-int/lit8 v0, v0, -0x46

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 51
    .line 52
    add-int/lit8 v0, v0, -0x64

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :goto_1
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->d:I

    .line 56
    .line 57
    int-to-float v1, v1

    .line 58
    new-instance v2, Ljava/math/BigDecimal;

    .line 59
    .line 60
    float-to-double v3, v0

    .line 61
    invoke-direct {v2, v3, v4}, Ljava/math/BigDecimal;-><init>(D)V

    .line 62
    .line 63
    .line 64
    new-instance v0, Ljava/math/BigDecimal;

    .line 65
    .line 66
    float-to-double v3, v1

    .line 67
    invoke-direct {v0, v3, v4}, Ljava/math/BigDecimal;-><init>(D)V

    .line 68
    .line 69
    .line 70
    const/16 v1, 0xa

    .line 71
    .line 72
    const/4 v3, 0x4

    .line 73
    invoke-virtual {v2, v0, v1, v3}, Ljava/math/BigDecimal;->divide(Ljava/math/BigDecimal;II)Ljava/math/BigDecimal;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, Ljava/math/BigDecimal;->doubleValue()D

    .line 78
    .line 79
    .line 80
    move-result-wide v0

    .line 81
    return-wide v0
.end method

.method public e()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public final f()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->p:F

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->q:F

    .line 4
    .line 5
    sub-float v2, v0, v1

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/high16 v4, 0x41f00000    # 30.0f

    .line 9
    .line 10
    cmpl-float v2, v2, v4

    .line 11
    .line 12
    if-lez v2, :cond_0

    .line 13
    .line 14
    iput-boolean v3, p0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sub-float/2addr v1, v0

    .line 18
    cmpl-float v0, v1, v4

    .line 19
    .line 20
    if-lez v0, :cond_1

    .line 21
    .line 22
    iput-boolean v3, p0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->n:F

    .line 26
    .line 27
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->o:F

    .line 28
    .line 29
    sub-float v2, v0, v1

    .line 30
    .line 31
    cmpl-float v2, v2, v4

    .line 32
    .line 33
    if-lez v2, :cond_2

    .line 34
    .line 35
    iput-boolean v3, p0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    sub-float/2addr v1, v0

    .line 39
    cmpl-float v0, v1, v4

    .line 40
    .line 41
    if-lez v0, :cond_3

    .line 42
    .line 43
    iput-boolean v3, p0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_3
    iput-boolean v3, p0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 47
    .line 48
    :goto_0
    return-void
.end method

.method public g()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->j:Z

    .line 3
    .line 4
    return-void
.end method

.method public getFarLeft()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->s:Z

    .line 2
    .line 3
    return v0
.end method

.method public getOneBitmapValue()D
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->d:I

    .line 2
    .line 3
    div-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    int-to-float v0, v0

    .line 6
    const/high16 v1, 0x41a00000    # 20.0f

    .line 7
    .line 8
    cmpl-float v0, v1, v0

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->d()D

    .line 14
    .line 15
    .line 16
    :goto_0
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 17
    .line 18
    div-int/lit8 v0, v0, 0x2

    .line 19
    .line 20
    int-to-double v0, v0

    .line 21
    return-wide v0
.end method

.method public getProgress()I
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->d()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->getFarLeft()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    iget v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 12
    .line 13
    const/high16 v3, 0x3f800000    # 1.0f

    .line 14
    .line 15
    cmpl-float v2, v2, v3

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    const-wide/16 v2, 0x0

    .line 20
    .line 21
    div-double/2addr v2, v0

    .line 22
    double-to-int v0, v2

    .line 23
    return v0

    .line 24
    :cond_0
    new-instance v2, Ljava/math/BigDecimal;

    .line 25
    .line 26
    iget v3, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 27
    .line 28
    float-to-double v3, v3

    .line 29
    invoke-direct {v2, v3, v4}, Ljava/math/BigDecimal;-><init>(D)V

    .line 30
    .line 31
    .line 32
    new-instance v3, Ljava/math/BigDecimal;

    .line 33
    .line 34
    invoke-direct {v3, v0, v1}, Ljava/math/BigDecimal;-><init>(D)V

    .line 35
    .line 36
    .line 37
    const/16 v0, 0xa

    .line 38
    .line 39
    const/4 v1, 0x4

    .line 40
    invoke-virtual {v2, v3, v0, v1}, Ljava/math/BigDecimal;->divide(Ljava/math/BigDecimal;II)Ljava/math/BigDecimal;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Ljava/math/BigDecimal;->doubleValue()D

    .line 45
    .line 46
    .line 47
    move-result-wide v2

    .line 48
    new-instance v0, Ljava/math/BigDecimal;

    .line 49
    .line 50
    invoke-direct {v0, v2, v3}, Ljava/math/BigDecimal;-><init>(D)V

    .line 51
    .line 52
    .line 53
    const/4 v2, 0x2

    .line 54
    invoke-virtual {v0, v2, v1}, Ljava/math/BigDecimal;->setScale(II)Ljava/math/BigDecimal;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Ljava/math/BigDecimal;->floatValue()F

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    float-to-int v0, v0

    .line 63
    return v0
.end method

.method public final h(Landroid/graphics/Canvas;FFFF)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    const p5, 0x7f080440

    .line 6
    .line 7
    .line 8
    invoke-static {p4, p5}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 9
    .line 10
    .line 11
    move-result-object p4

    .line 12
    new-instance p5, Landroid/graphics/Paint;

    .line 13
    .line 14
    invoke-direct {p5}, Landroid/graphics/Paint;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p5}, Landroid/graphics/Paint;->reset()V

    .line 18
    .line 19
    .line 20
    sget-object v0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 21
    .line 22
    invoke-virtual {p5, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 23
    .line 24
    .line 25
    const/high16 v0, 0x41200000    # 10.0f

    .line 26
    .line 27
    invoke-virtual {p5, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-virtual {p5, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p4, p2, p3, p5}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final i(Landroid/graphics/Canvas;FFFF)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    const p5, 0x7f080440

    .line 6
    .line 7
    .line 8
    invoke-static {p4, p5}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 9
    .line 10
    .line 11
    move-result-object p4

    .line 12
    new-instance p5, Landroid/graphics/Paint;

    .line 13
    .line 14
    invoke-direct {p5}, Landroid/graphics/Paint;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p5}, Landroid/graphics/Paint;->reset()V

    .line 18
    .line 19
    .line 20
    sget-object v0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 21
    .line 22
    invoke-virtual {p5, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 23
    .line 24
    .line 25
    const/high16 v0, 0x41200000    # 10.0f

    .line 26
    .line 27
    invoke-virtual {p5, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-virtual {p5, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, p4, p2, p3, p5}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final j(Landroid/graphics/Canvas;FFFF)V
    .locals 6

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/graphics/Paint;->reset()V

    .line 7
    .line 8
    .line 9
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 12
    .line 13
    .line 14
    const/high16 v1, 0x41200000    # 10.0f

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 17
    .line 18
    .line 19
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 20
    .line 21
    iget v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 22
    .line 23
    const/4 v3, 0x2

    .line 24
    div-int/2addr v2, v3

    .line 25
    int-to-float v2, v2

    .line 26
    const/4 v4, 0x0

    .line 27
    cmpg-float v1, v1, v2

    .line 28
    .line 29
    if-gez v1, :cond_0

    .line 30
    .line 31
    new-instance v1, Landroid/graphics/SweepGradient;

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    div-int/2addr v2, v3

    .line 38
    add-int/lit8 v2, v2, 0x14

    .line 39
    .line 40
    int-to-float v2, v2

    .line 41
    iget-object v5, p0, Lcom/auraudio/music/ui/view/SeekbarView;->z:[I

    .line 42
    .line 43
    invoke-direct {v1, p2, v2, v5, v4}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    .line 44
    .line 45
    .line 46
    iput-object v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->r:Landroid/graphics/SweepGradient;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    new-instance v1, Landroid/graphics/SweepGradient;

    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    div-int/2addr v2, v3

    .line 56
    add-int/lit8 v2, v2, 0x14

    .line 57
    .line 58
    int-to-float v2, v2

    .line 59
    iget-object v5, p0, Lcom/auraudio/music/ui/view/SeekbarView;->C:[I

    .line 60
    .line 61
    invoke-direct {v1, p2, v2, v5, v4}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    .line 62
    .line 63
    .line 64
    iput-object v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->r:Landroid/graphics/SweepGradient;

    .line 65
    .line 66
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->r:Landroid/graphics/SweepGradient;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 69
    .line 70
    .line 71
    const/4 v1, 0x1

    .line 72
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 73
    .line 74
    .line 75
    new-instance v1, Landroid/graphics/DashPathEffect;

    .line 76
    .line 77
    new-array v2, v3, [F

    .line 78
    .line 79
    fill-array-data v2, :array_0

    .line 80
    .line 81
    .line 82
    const/4 v3, 0x0

    .line 83
    invoke-direct {v1, v2, v3}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 87
    .line 88
    .line 89
    new-instance v1, Landroid/graphics/Path;

    .line 90
    .line 91
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1, p2, p3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1, p4, p5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    nop

    .line 105
    :array_0
    .array-data 4
        0x41200000    # 10.0f
        0x40a00000    # 5.0f
    .end array-data
.end method

.method public k(Landroid/graphics/Canvas;FFLandroid/graphics/Bitmap;)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, p4, p2, p3, v0}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public l(Landroid/graphics/Canvas;FF)V
    .locals 3

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 9
    .line 10
    .line 11
    const/high16 v1, 0x41c80000    # 25.0f

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 14
    .line 15
    .line 16
    const/high16 v2, -0x10000

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 19
    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p2, p3, v1, v0}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final m()V
    .locals 7

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->t:F

    .line 2
    .line 3
    float-to-double v0, v0

    .line 4
    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    .line 5
    .line 6
    cmpg-double v4, v0, v2

    .line 7
    .line 8
    if-gtz v4, :cond_0

    .line 9
    .line 10
    const/16 v0, 0x14

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/16 v0, 0xa

    .line 14
    .line 15
    :goto_0
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->p:F

    .line 16
    .line 17
    iget v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->q:F

    .line 18
    .line 19
    sub-float v3, v1, v2

    .line 20
    .line 21
    const/high16 v4, 0x42c80000    # 100.0f

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x1

    .line 25
    cmpl-float v3, v3, v4

    .line 26
    .line 27
    if-lez v3, :cond_2

    .line 28
    .line 29
    iget-boolean v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->m:Z

    .line 30
    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->f:Landroid/widget/ScrollView;

    .line 34
    .line 35
    if-eqz v0, :cond_7

    .line 36
    .line 37
    invoke-virtual {v0, v6}, Landroid/widget/ScrollView;->requestDisallowInterceptTouchEvent(Z)V

    .line 38
    .line 39
    .line 40
    iput-boolean v6, p0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 41
    .line 42
    iput-boolean v6, p0, Lcom/auraudio/music/ui/view/SeekbarView;->l:Z

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->f:Landroid/widget/ScrollView;

    .line 46
    .line 47
    if-eqz v0, :cond_7

    .line 48
    .line 49
    invoke-virtual {v0, v5}, Landroid/widget/ScrollView;->requestDisallowInterceptTouchEvent(Z)V

    .line 50
    .line 51
    .line 52
    iput-boolean v5, p0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 53
    .line 54
    iput-boolean v5, p0, Lcom/auraudio/music/ui/view/SeekbarView;->l:Z

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    sub-float/2addr v2, v1

    .line 58
    cmpl-float v1, v2, v4

    .line 59
    .line 60
    if-lez v1, :cond_4

    .line 61
    .line 62
    iget-boolean v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->m:Z

    .line 63
    .line 64
    if-nez v0, :cond_3

    .line 65
    .line 66
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->f:Landroid/widget/ScrollView;

    .line 67
    .line 68
    if-eqz v0, :cond_7

    .line 69
    .line 70
    invoke-virtual {v0, v6}, Landroid/widget/ScrollView;->requestDisallowInterceptTouchEvent(Z)V

    .line 71
    .line 72
    .line 73
    iput-boolean v6, p0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 74
    .line 75
    iput-boolean v6, p0, Lcom/auraudio/music/ui/view/SeekbarView;->l:Z

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->f:Landroid/widget/ScrollView;

    .line 79
    .line 80
    if-eqz v0, :cond_7

    .line 81
    .line 82
    invoke-virtual {v0, v5}, Landroid/widget/ScrollView;->requestDisallowInterceptTouchEvent(Z)V

    .line 83
    .line 84
    .line 85
    iput-boolean v5, p0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 86
    .line 87
    iput-boolean v5, p0, Lcom/auraudio/music/ui/view/SeekbarView;->l:Z

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->n:F

    .line 91
    .line 92
    iget v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->o:F

    .line 93
    .line 94
    sub-float v3, v1, v2

    .line 95
    .line 96
    int-to-float v0, v0

    .line 97
    cmpl-float v3, v3, v0

    .line 98
    .line 99
    if-lez v3, :cond_5

    .line 100
    .line 101
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->f:Landroid/widget/ScrollView;

    .line 102
    .line 103
    if-eqz v0, :cond_7

    .line 104
    .line 105
    invoke-virtual {v0, v6}, Landroid/widget/ScrollView;->requestDisallowInterceptTouchEvent(Z)V

    .line 106
    .line 107
    .line 108
    iput-boolean v6, p0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 109
    .line 110
    iput-boolean v6, p0, Lcom/auraudio/music/ui/view/SeekbarView;->l:Z

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_5
    sub-float/2addr v2, v1

    .line 114
    cmpl-float v0, v2, v0

    .line 115
    .line 116
    if-lez v0, :cond_6

    .line 117
    .line 118
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->f:Landroid/widget/ScrollView;

    .line 119
    .line 120
    if-eqz v0, :cond_7

    .line 121
    .line 122
    invoke-virtual {v0, v6}, Landroid/widget/ScrollView;->requestDisallowInterceptTouchEvent(Z)V

    .line 123
    .line 124
    .line 125
    iput-boolean v6, p0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 126
    .line 127
    iput-boolean v6, p0, Lcom/auraudio/music/ui/view/SeekbarView;->l:Z

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_6
    iput-boolean v5, p0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 131
    .line 132
    :cond_7
    :goto_1
    return-void
.end method

.method public final n(F)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 2
    .line 3
    sub-float/2addr v0, p1

    .line 4
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    const/high16 v0, 0x41c80000    # 25.0f

    .line 9
    .line 10
    cmpg-float p1, p1, v0

    .line 11
    .line 12
    if-gez p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    return p1
.end method

.method public final o(Landroid/view/MotionEvent;Landroid/view/MotionEvent;Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getEventTime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getEventTime()J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    sub-long/2addr v0, v2

    .line 10
    const-wide/16 v2, 0x12c

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    cmp-long v4, v0, v2

    .line 14
    .line 15
    if-lez v4, :cond_0

    .line 16
    .line 17
    return p1

    .line 18
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    float-to-int v0, v0

    .line 23
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getX()F

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    float-to-int v1, v1

    .line 28
    sub-int/2addr v0, v1

    .line 29
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    float-to-int p2, p2

    .line 34
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getY()F

    .line 35
    .line 36
    .line 37
    move-result p3

    .line 38
    float-to-int p3, p3

    .line 39
    sub-int/2addr p2, p3

    .line 40
    mul-int v0, v0, v0

    .line 41
    .line 42
    mul-int p2, p2, p2

    .line 43
    .line 44
    add-int/2addr v0, p2

    .line 45
    const/16 p2, 0x2710

    .line 46
    .line 47
    if-ge v0, p2, :cond_1

    .line 48
    .line 49
    const/4 p1, 0x1

    .line 50
    :cond_1
    return p1
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->h:I

    .line 12
    .line 13
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    cmpl-float v0, v0, v1

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 21
    .line 22
    div-int/lit8 v0, v0, 0x2

    .line 23
    .line 24
    add-int/lit8 v0, v0, 0xa

    .line 25
    .line 26
    int-to-float v0, v0

    .line 27
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 28
    .line 29
    :cond_0
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 30
    .line 31
    cmpl-float v1, v0, v1

    .line 32
    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 36
    .line 37
    div-int/lit8 v2, v1, 0x2

    .line 38
    .line 39
    int-to-float v2, v2

    .line 40
    cmpl-float v2, v0, v2

    .line 41
    .line 42
    if-nez v2, :cond_1

    .line 43
    .line 44
    div-int/lit8 v1, v1, 0x2

    .line 45
    .line 46
    int-to-float v0, v1

    .line 47
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    div-int/lit8 v1, v1, 0x2

    .line 52
    .line 53
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 54
    .line 55
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    div-int/lit8 v2, v2, 0x2

    .line 60
    .line 61
    sub-int/2addr v1, v2

    .line 62
    int-to-float v1, v1

    .line 63
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 64
    .line 65
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/auraudio/music/ui/view/SeekbarView;->k(Landroid/graphics/Canvas;FFLandroid/graphics/Bitmap;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    div-int/lit8 v2, v1, 0x2

    .line 70
    .line 71
    int-to-float v2, v2

    .line 72
    cmpg-float v0, v0, v2

    .line 73
    .line 74
    if-gez v0, :cond_2

    .line 75
    .line 76
    div-int/lit8 v1, v1, 0x2

    .line 77
    .line 78
    int-to-float v4, v1

    .line 79
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    div-int/lit8 v0, v0, 0x2

    .line 84
    .line 85
    int-to-float v5, v0

    .line 86
    iget v6, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 87
    .line 88
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    div-int/lit8 v0, v0, 0x2

    .line 93
    .line 94
    int-to-float v7, v0

    .line 95
    move-object v2, p0

    .line 96
    move-object v3, p1

    .line 97
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/ui/view/SeekbarView;->j(Landroid/graphics/Canvas;FFFF)V

    .line 98
    .line 99
    .line 100
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 101
    .line 102
    iget-object v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->a:Landroid/content/Context;

    .line 103
    .line 104
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 105
    .line 106
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    div-int/lit8 v2, v2, 0x2

    .line 111
    .line 112
    add-int/lit8 v2, v2, -0xa

    .line 113
    .line 114
    int-to-float v2, v2

    .line 115
    invoke-static {v1, v2}, Lcom/auraudio/music/ui/view/SeekbarView;->r(Landroid/content/Context;F)I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    int-to-float v1, v1

    .line 120
    sub-float/2addr v0, v1

    .line 121
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    div-int/lit8 v1, v1, 0x2

    .line 126
    .line 127
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 128
    .line 129
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    div-int/lit8 v2, v2, 0x2

    .line 134
    .line 135
    sub-int/2addr v1, v2

    .line 136
    int-to-float v1, v1

    .line 137
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 138
    .line 139
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/auraudio/music/ui/view/SeekbarView;->k(Landroid/graphics/Canvas;FFLandroid/graphics/Bitmap;)V

    .line 140
    .line 141
    .line 142
    :cond_2
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 143
    .line 144
    iget v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 145
    .line 146
    div-int/lit8 v2, v1, 0x2

    .line 147
    .line 148
    int-to-float v2, v2

    .line 149
    cmpl-float v0, v0, v2

    .line 150
    .line 151
    if-lez v0, :cond_3

    .line 152
    .line 153
    div-int/lit8 v1, v1, 0x2

    .line 154
    .line 155
    int-to-float v4, v1

    .line 156
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    div-int/lit8 v0, v0, 0x2

    .line 161
    .line 162
    int-to-float v5, v0

    .line 163
    iget v6, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 164
    .line 165
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    div-int/lit8 v0, v0, 0x2

    .line 170
    .line 171
    int-to-float v7, v0

    .line 172
    move-object v2, p0

    .line 173
    move-object v3, p1

    .line 174
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/ui/view/SeekbarView;->j(Landroid/graphics/Canvas;FFFF)V

    .line 175
    .line 176
    .line 177
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 178
    .line 179
    iget-object v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->a:Landroid/content/Context;

    .line 180
    .line 181
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 182
    .line 183
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    div-int/lit8 v2, v2, 0x2

    .line 188
    .line 189
    add-int/lit8 v2, v2, -0xa

    .line 190
    .line 191
    int-to-float v2, v2

    .line 192
    invoke-static {v1, v2}, Lcom/auraudio/music/ui/view/SeekbarView;->r(Landroid/content/Context;F)I

    .line 193
    .line 194
    .line 195
    move-result v1

    .line 196
    int-to-float v1, v1

    .line 197
    sub-float/2addr v0, v1

    .line 198
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    div-int/lit8 v1, v1, 0x2

    .line 203
    .line 204
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 205
    .line 206
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    div-int/lit8 v2, v2, 0x2

    .line 211
    .line 212
    sub-int/2addr v1, v2

    .line 213
    int-to-float v1, v1

    .line 214
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 215
    .line 216
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/auraudio/music/ui/view/SeekbarView;->k(Landroid/graphics/Canvas;FFLandroid/graphics/Bitmap;)V

    .line 217
    .line 218
    .line 219
    :cond_3
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 220
    .line 221
    .line 222
    return-void
.end method

.method public onMeasure(II)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->t:F

    .line 12
    .line 13
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 6

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->b()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->a()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->c()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    iget-object v4, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 21
    .line 22
    if-eqz v4, :cond_2

    .line 23
    .line 24
    iget-object v5, p0, Lcom/auraudio/music/ui/view/SeekbarView;->D:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 25
    .line 26
    invoke-interface {v4, v5}, Lcom/auraudio/music/ui/view/SeekbarView$a;->b(Lcom/auraudio/music/ui/view/SeekBarGroup;)V

    .line 27
    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 32
    .line 33
    invoke-interface {v0, p0}, Lcom/auraudio/music/ui/view/SeekbarView$a;->d(Lcom/auraudio/music/ui/view/SeekbarView;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    if-eqz v3, :cond_1

    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 39
    .line 40
    invoke-interface {v0, p0}, Lcom/auraudio/music/ui/view/SeekbarView$a;->e(Lcom/auraudio/music/ui/view/SeekbarView;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->x:Landroid/view/MotionEvent;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    iget-object v3, p0, Lcom/auraudio/music/ui/view/SeekbarView;->w:Landroid/view/MotionEvent;

    .line 48
    .line 49
    if-eqz v3, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0, v3, v0, p1}, Lcom/auraudio/music/ui/view/SeekbarView;->o(Landroid/view/MotionEvent;Landroid/view/MotionEvent;Landroid/view/MotionEvent;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    if-eqz v2, :cond_2

    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 60
    .line 61
    invoke-interface {v0, p0}, Lcom/auraudio/music/ui/view/SeekbarView$a;->a(Lcom/auraudio/music/ui/view/SeekbarView;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->o:F

    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->q:F

    .line 75
    .line 76
    iput-boolean v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->m:Z

    .line 77
    .line 78
    invoke-static {p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->x:Landroid/view/MotionEvent;

    .line 83
    .line 84
    goto/16 :goto_2

    .line 85
    .line 86
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    const/4 v2, 0x0

    .line 91
    if-nez v0, :cond_6

    .line 92
    .line 93
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->n:F

    .line 104
    .line 105
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->p:F

    .line 110
    .line 111
    iput-boolean v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->m:Z

    .line 112
    .line 113
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 114
    .line 115
    if-eqz v0, :cond_4

    .line 116
    .line 117
    iget-boolean v3, p0, Lcom/auraudio/music/ui/view/SeekbarView;->j:Z

    .line 118
    .line 119
    invoke-interface {v0, v3}, Lcom/auraudio/music/ui/view/SeekbarView$a;->c(Z)V

    .line 120
    .line 121
    .line 122
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->x:Landroid/view/MotionEvent;

    .line 123
    .line 124
    if-eqz v0, :cond_5

    .line 125
    .line 126
    iget-object v3, p0, Lcom/auraudio/music/ui/view/SeekbarView;->w:Landroid/view/MotionEvent;

    .line 127
    .line 128
    if-eqz v3, :cond_5

    .line 129
    .line 130
    invoke-virtual {p0, v3, v0, p1}, Lcom/auraudio/music/ui/view/SeekbarView;->o(Landroid/view/MotionEvent;Landroid/view/MotionEvent;Landroid/view/MotionEvent;)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_5

    .line 135
    .line 136
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 137
    .line 138
    if-eqz v0, :cond_5

    .line 139
    .line 140
    invoke-interface {v0, v1}, Lcom/auraudio/music/ui/view/SeekbarView$a;->f(Z)V

    .line 141
    .line 142
    .line 143
    iput-boolean v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 144
    .line 145
    :cond_5
    invoke-static {p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->w:Landroid/view/MotionEvent;

    .line 150
    .line 151
    goto/16 :goto_2

    .line 152
    .line 153
    :cond_6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    const/4 v1, 0x2

    .line 158
    if-ne v0, v1, :cond_f

    .line 159
    .line 160
    iput-boolean v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->m:Z

    .line 161
    .line 162
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->o:F

    .line 167
    .line 168
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->q:F

    .line 173
    .line 174
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->m()V

    .line 175
    .line 176
    .line 177
    iget-boolean v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->k:Z

    .line 178
    .line 179
    if-eqz v0, :cond_f

    .line 180
    .line 181
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 182
    .line 183
    iget v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 184
    .line 185
    div-int/2addr v2, v1

    .line 186
    int-to-float v2, v2

    .line 187
    const/4 v3, 0x0

    .line 188
    cmpg-float v0, v0, v2

    .line 189
    .line 190
    if-gez v0, :cond_8

    .line 191
    .line 192
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    cmpg-float v0, v0, v3

    .line 197
    .line 198
    if-gtz v0, :cond_7

    .line 199
    .line 200
    goto :goto_0

    .line 201
    :cond_7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 206
    .line 207
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->c:F

    .line 208
    .line 209
    :cond_8
    :goto_0
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 210
    .line 211
    iget v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 212
    .line 213
    div-int/2addr v2, v1

    .line 214
    int-to-float v2, v2

    .line 215
    cmpl-float v0, v0, v2

    .line 216
    .line 217
    if-lez v0, :cond_a

    .line 218
    .line 219
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    iget v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 224
    .line 225
    iget-object v4, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 226
    .line 227
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    .line 228
    .line 229
    .line 230
    move-result v4

    .line 231
    div-int/2addr v4, v1

    .line 232
    sub-int/2addr v2, v4

    .line 233
    add-int/lit8 v2, v2, -0xa

    .line 234
    .line 235
    int-to-float v2, v2

    .line 236
    cmpg-float v0, v0, v2

    .line 237
    .line 238
    if-gez v0, :cond_9

    .line 239
    .line 240
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 245
    .line 246
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->c:F

    .line 247
    .line 248
    goto :goto_1

    .line 249
    :cond_9
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 250
    .line 251
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 252
    .line 253
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 254
    .line 255
    .line 256
    move-result v2

    .line 257
    div-int/2addr v2, v1

    .line 258
    sub-int/2addr v0, v2

    .line 259
    add-int/lit8 v0, v0, -0xa

    .line 260
    .line 261
    int-to-float v0, v0

    .line 262
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 263
    .line 264
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->c:F

    .line 265
    .line 266
    :cond_a
    :goto_1
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 267
    .line 268
    iget v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 269
    .line 270
    div-int/2addr v2, v1

    .line 271
    int-to-float v2, v2

    .line 272
    cmpl-float v0, v0, v2

    .line 273
    .line 274
    if-nez v0, :cond_b

    .line 275
    .line 276
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 277
    .line 278
    .line 279
    move-result v0

    .line 280
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 281
    .line 282
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->c:F

    .line 283
    .line 284
    :cond_b
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 285
    .line 286
    cmpg-float v0, v0, v3

    .line 287
    .line 288
    if-gtz v0, :cond_c

    .line 289
    .line 290
    const/high16 v0, 0x3f800000    # 1.0f

    .line 291
    .line 292
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 293
    .line 294
    :cond_c
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 295
    .line 296
    .line 297
    move-result p1

    .line 298
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 299
    .line 300
    iget-object v2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 301
    .line 302
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 303
    .line 304
    .line 305
    move-result v2

    .line 306
    div-int/2addr v2, v1

    .line 307
    sub-int/2addr v0, v2

    .line 308
    add-int/lit8 v0, v0, -0xa

    .line 309
    .line 310
    int-to-float v0, v0

    .line 311
    cmpl-float p1, p1, v0

    .line 312
    .line 313
    if-lez p1, :cond_d

    .line 314
    .line 315
    iget p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 316
    .line 317
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 318
    .line 319
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 320
    .line 321
    .line 322
    move-result v0

    .line 323
    div-int/2addr v0, v1

    .line 324
    sub-int/2addr p1, v0

    .line 325
    add-int/lit8 p1, p1, -0xa

    .line 326
    .line 327
    int-to-float p1, p1

    .line 328
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 329
    .line 330
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->c:F

    .line 331
    .line 332
    :cond_d
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 333
    .line 334
    if-eqz p1, :cond_e

    .line 335
    .line 336
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 337
    .line 338
    const v0, 0x7f0a0424

    .line 339
    .line 340
    .line 341
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 342
    .line 343
    .line 344
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 345
    .line 346
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->getProgress()I

    .line 347
    .line 348
    .line 349
    move-result v0

    .line 350
    invoke-interface {p1, p0, v0}, Lcom/auraudio/music/ui/view/SeekbarView$a;->g(Lcom/auraudio/music/ui/view/SeekbarView;I)V

    .line 351
    .line 352
    .line 353
    :cond_e
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 354
    .line 355
    .line 356
    :cond_f
    :goto_2
    iget-boolean p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->j:Z

    .line 357
    .line 358
    return p1
.end method

.method public final p()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public q()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->j:Z

    .line 3
    .line 4
    return-void
.end method

.method public s()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->getOneBitmapValue()D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    double-to-float v0, v0

    .line 6
    iput v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setBitmapLoc(I)V
    .locals 4

    .line 1
    int-to-double v0, p1

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->d()D

    .line 3
    .line 4
    .line 5
    move-result-wide v2

    .line 6
    mul-double v0, v0, v2

    .line 7
    .line 8
    double-to-float p1, v0

    .line 9
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 10
    .line 11
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->c:F

    .line 12
    .line 13
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    div-int/lit8 v1, v1, 0x2

    .line 22
    .line 23
    sub-int/2addr v0, v1

    .line 24
    add-int/lit8 v0, v0, -0xa

    .line 25
    .line 26
    int-to-float v0, v0

    .line 27
    cmpl-float p1, p1, v0

    .line 28
    .line 29
    if-ltz p1, :cond_0

    .line 30
    .line 31
    iget p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    div-int/lit8 v0, v0, 0x2

    .line 40
    .line 41
    sub-int/2addr p1, v0

    .line 42
    add-int/lit8 p1, p1, -0xa

    .line 43
    .line 44
    int-to-float p1, p1

    .line 45
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 46
    .line 47
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->c:F

    .line 48
    .line 49
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public setFarLeft(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->s:Z

    .line 2
    .line 3
    return-void
.end method

.method public setOnChangetListener(Lcom/auraudio/music/ui/view/SeekbarView$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 2
    .line 3
    return-void
.end method

.method public setProgress(F)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_1

    .line 12
    .line 13
    :cond_0
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 14
    .line 15
    const v1, 0x7f0a0424

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->s:Z

    .line 23
    .line 24
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->d:I

    .line 25
    .line 26
    int-to-float v0, v0

    .line 27
    const/16 v1, 0xa

    .line 28
    .line 29
    cmpl-float v0, p1, v0

    .line 30
    .line 31
    if-ltz v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    div-int/lit8 v0, v0, 0x2

    .line 44
    .line 45
    sub-int/2addr p1, v0

    .line 46
    sub-int/2addr p1, v1

    .line 47
    int-to-float p1, p1

    .line 48
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 49
    .line 50
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->c:F

    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 53
    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->getProgress()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-interface {p1, p0, v0}, Lcom/auraudio/music/ui/view/SeekbarView$a;->g(Lcom/auraudio/music/ui/view/SeekbarView;I)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    const/4 v0, 0x0

    .line 65
    cmpg-float v0, p1, v0

    .line 66
    .line 67
    if-gtz v0, :cond_2

    .line 68
    .line 69
    const/high16 p1, 0x3f800000    # 1.0f

    .line 70
    .line 71
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 72
    .line 73
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->c:F

    .line 74
    .line 75
    const/4 p1, 0x1

    .line 76
    iput-boolean p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->s:Z

    .line 77
    .line 78
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 79
    .line 80
    if-eqz p1, :cond_3

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->getProgress()I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    invoke-interface {p1, p0, v0}, Lcom/auraudio/music/ui/view/SeekbarView$a;->g(Lcom/auraudio/music/ui/view/SeekbarView;I)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    float-to-double v2, p1

    .line 91
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->d()D

    .line 92
    .line 93
    .line 94
    move-result-wide v4

    .line 95
    mul-double v4, v4, v2

    .line 96
    .line 97
    double-to-float p1, v4

    .line 98
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 99
    .line 100
    new-instance p1, Ljava/math/BigDecimal;

    .line 101
    .line 102
    invoke-direct {p1, v2, v3}, Ljava/math/BigDecimal;-><init>(D)V

    .line 103
    .line 104
    .line 105
    new-instance v0, Ljava/math/BigDecimal;

    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->d()D

    .line 108
    .line 109
    .line 110
    move-result-wide v2

    .line 111
    invoke-direct {v0, v2, v3}, Ljava/math/BigDecimal;-><init>(D)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1, v0}, Ljava/math/BigDecimal;->multiply(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const/4 v0, 0x4

    .line 119
    invoke-virtual {p1, v1, v0}, Ljava/math/BigDecimal;->setScale(II)Ljava/math/BigDecimal;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p1}, Ljava/math/BigDecimal;->doubleValue()D

    .line 124
    .line 125
    .line 126
    iget p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 127
    .line 128
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->c:F

    .line 129
    .line 130
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 131
    .line 132
    if-eqz p1, :cond_3

    .line 133
    .line 134
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->getProgress()I

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    invoke-interface {p1, p0, v0}, Lcom/auraudio/music/ui/view/SeekbarView$a;->g(Lcom/auraudio/music/ui/view/SeekbarView;I)V

    .line 139
    .line 140
    .line 141
    :cond_3
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :cond_4
    :goto_1
    const-string p1, "SeekbarView"

    .line 146
    .line 147
    const-string v0, "SeekbarView getWidth is 0 , setProgress invalid."

    .line 148
    .line 149
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method public setProgressAndCallBack(I)V
    .locals 0

    return-void
.end method

.method public setResetProgress(I)V
    .locals 4

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    const v1, 0x7f0a0424

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    int-to-double v0, p1

    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->d()D

    .line 11
    .line 12
    .line 13
    move-result-wide v2

    .line 14
    mul-double v0, v0, v2

    .line 15
    .line 16
    double-to-float p1, v0

    .line 17
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 18
    .line 19
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->c:F

    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->D:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 26
    .line 27
    invoke-interface {p1, v0}, Lcom/auraudio/music/ui/view/SeekbarView$a;->b(Lcom/auraudio/music/ui/view/SeekBarGroup;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->getProgress()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-interface {p1, p0, v0}, Lcom/auraudio/music/ui/view/SeekbarView$a;->g(Lcom/auraudio/music/ui/view/SeekbarView;I)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public setScrollView(Landroid/widget/ScrollView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->f:Landroid/widget/ScrollView;

    .line 2
    .line 3
    return-void
.end method

.method public setSeeBarGroup(Lcom/auraudio/music/ui/view/SeekBarGroup;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->D:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 2
    .line 3
    return-void
.end method

.method public setSeekbarMax(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->d:I

    .line 2
    .line 3
    return-void
.end method

.method public setWidth(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->i:F

    .line 2
    .line 3
    return-void
.end method

.method public t(IZ)V
    .locals 4

    .line 1
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    const v0, 0x7f0a0424

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    int-to-double v0, p1

    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/ui/view/SeekbarView;->d()D

    .line 11
    .line 12
    .line 13
    move-result-wide v2

    .line 14
    mul-double v0, v0, v2

    .line 15
    .line 16
    double-to-float p2, v0

    .line 17
    iput p2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 18
    .line 19
    iput p2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->c:F

    .line 20
    .line 21
    iget v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    div-int/lit8 v1, v1, 0x2

    .line 30
    .line 31
    sub-int/2addr v0, v1

    .line 32
    add-int/lit8 v0, v0, -0xa

    .line 33
    .line 34
    int-to-float v0, v0

    .line 35
    cmpl-float p2, p2, v0

    .line 36
    .line 37
    if-ltz p2, :cond_0

    .line 38
    .line 39
    iget p2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->u:Landroid/graphics/Bitmap;

    .line 42
    .line 43
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    div-int/lit8 v0, v0, 0x2

    .line 48
    .line 49
    sub-int/2addr p2, v0

    .line 50
    add-int/lit8 p2, p2, -0xa

    .line 51
    .line 52
    int-to-float p2, p2

    .line 53
    iput p2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->b:F

    .line 54
    .line 55
    iput p2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->c:F

    .line 56
    .line 57
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 58
    .line 59
    if-eqz p2, :cond_1

    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/ui/view/SeekbarView;->D:Lcom/auraudio/music/ui/view/SeekBarGroup;

    .line 62
    .line 63
    invoke-interface {p2, v0}, Lcom/auraudio/music/ui/view/SeekbarView$a;->b(Lcom/auraudio/music/ui/view/SeekBarGroup;)V

    .line 64
    .line 65
    .line 66
    iget-object p2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->e:Lcom/auraudio/music/ui/view/SeekbarView$a;

    .line 67
    .line 68
    invoke-interface {p2, p0, p1}, Lcom/auraudio/music/ui/view/SeekbarView$a;->g(Lcom/auraudio/music/ui/view/SeekbarView;I)V

    .line 69
    .line 70
    .line 71
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public u(II)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/view/SeekbarView;->g:I

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/view/SeekbarView;->h:I

    .line 4
    .line 5
    return-void
.end method
