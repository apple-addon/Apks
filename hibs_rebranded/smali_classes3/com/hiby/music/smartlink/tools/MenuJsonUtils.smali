.class public Lcom/hiby/music/smartlink/tools/MenuJsonUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final Attr_data:Ljava/lang/String; = "data"

.field public static final Attr_data_type:Ljava/lang/String; = "data_type"

.field public static final Attr_height:Ljava/lang/String; = "height"

.field public static final Attr_id:Ljava/lang/String; = "id"

.field public static final Attr_left:Ljava/lang/String; = "left"

.field public static final Attr_link_id:Ljava/lang/String; = "link_id"

.field public static final Attr_list:Ljava/lang/String; = "list"

.field public static final Attr_max:Ljava/lang/String; = "max"

.field public static final Attr_min:Ljava/lang/String; = "min"

.field public static final Attr_name:Ljava/lang/String; = "name"

.field public static final Attr_parent_id:Ljava/lang/String; = "parent_id"

.field public static final Attr_step:Ljava/lang/String; = "step"

.field public static final Attr_top:Ljava/lang/String; = "top"

.field public static final Attr_type:Ljava/lang/String; = "type"

.field public static final Attr_unit:Ljava/lang/String; = "unit"

.field public static final Attr_widgets:Ljava/lang/String; = "widgets"

.field public static final Attr_width:Ljava/lang/String; = "width"

.field public static final DataType_Bool:Ljava/lang/String; = "bool"

.field public static final DataType_Double:Ljava/lang/String; = "double"

.field public static final DataType_Float:Ljava/lang/String; = "float"

.field public static final DataType_Int32:Ljava/lang/String; = "int32"

.field public static final DataType_String:Ljava/lang/String; = "string"

.field public static final W_Button:Ljava/lang/String; = "Button"

.field public static final W_CheckBox:Ljava/lang/String; = "CheckBox"

.field public static final W_Container:Ljava/lang/String; = "Container"

.field public static final W_EditText:Ljava/lang/String; = "EditText"

.field public static final W_ListBox:Ljava/lang/String; = "ListBox"

.field public static final W_Menu:Ljava/lang/String; = "Menu"

.field public static final W_SeekBarH:Ljava/lang/String; = "SeekBarH"

.field public static final W_SeekBarV:Ljava/lang/String; = "SeekBarV"

.field public static final W_Static:Ljava/lang/String; = "Static"

.field public static final W_Switch:Ljava/lang/String; = "Switch"

.field public static menuMap:Ljava/util/HashMap; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;",
            ">;"
        }
    .end annotation
.end field

.field public static final rootId:Ljava/lang/String; = "0x1001"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/hiby/music/smartlink/tools/MenuJsonUtils;->menuMap:Ljava/util/HashMap;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getMenuItem(Ljava/lang/String;)Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 2
    invoke-static {v0}, Lcom/hiby/music/smartlink/tools/MenuJsonUtils;->getMenuItem(Lorg/json/JSONObject;)Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;

    move-result-object p0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    .line 3
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    const/4 p0, 0x0

    :goto_0
    return-object p0
.end method

.method public static getMenuItem(Lorg/json/JSONObject;)Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;
    .locals 14

    if-eqz p0, :cond_a

    .line 4
    const-string v0, "id"

    invoke-static {p0, v0}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getString(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 5
    const-string v0, "parent_id"

    invoke-static {p0, v0}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getString(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 6
    const-string v0, "name"

    invoke-static {p0, v0}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getString(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 7
    const-string v0, "type"

    invoke-static {p0, v0}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getString(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 8
    const-string v0, "Menu"

    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    const-string v0, "Container"

    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    const-string v0, "Static"

    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_2

    .line 9
    :cond_0
    const-string v0, "Button"

    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 10
    const-string v0, "link_id"

    invoke-static {p0, v0}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getString(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 11
    new-instance p0, Lcom/hiby/music/smartlink/source/menu/MenuLinkItem;

    move-object v1, p0

    invoke-direct/range {v1 .. v6}, Lcom/hiby/music/smartlink/source/menu/MenuLinkItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_3

    .line 12
    :cond_1
    const-string v0, "data_type"

    invoke-static {p0, v0}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getString(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 13
    const-string v0, "Switch"

    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "data"

    if-nez v0, :cond_8

    const-string v0, "CheckBox"

    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto/16 :goto_1

    .line 14
    :cond_2
    const-string v0, "EditText"

    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 15
    invoke-static {p0, v1}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getString(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 16
    new-instance p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;

    move-object v1, p0

    invoke-direct/range {v1 .. v7}, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto/16 :goto_3

    .line 17
    :cond_3
    const-string v0, "ListBox"

    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 18
    invoke-static {p0, v1}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getString(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 19
    const-string v0, "list"

    invoke-static {p0, v0}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getArrayList(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/List;

    move-result-object v8

    .line 20
    new-instance p0, Lcom/hiby/music/smartlink/source/menu/MenuListDataItem;

    move-object v1, p0

    invoke-direct/range {v1 .. v8}, Lcom/hiby/music/smartlink/source/menu/MenuListDataItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/util/List;)V

    goto/16 :goto_3

    .line 21
    :cond_4
    const-string v0, "SeekBarH"

    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    const-string v0, "SeekBarV"

    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    .line 22
    :cond_5
    const-string v0, "unit"

    invoke-static {p0, v0}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getString(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    .line 23
    const-string v0, "float"

    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v7, "step"

    const-string v8, "min"

    const-string v9, "max"

    if-eqz v0, :cond_6

    .line 24
    invoke-static {p0, v1}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getFloat(Lorg/json/JSONObject;Ljava/lang/String;)F

    move-result v0

    .line 25
    invoke-static {p0, v9}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getFloat(Lorg/json/JSONObject;Ljava/lang/String;)F

    move-result v1

    .line 26
    invoke-static {p0, v8}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getFloat(Lorg/json/JSONObject;Ljava/lang/String;)F

    move-result v8

    .line 27
    invoke-static {p0, v7}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getFloat(Lorg/json/JSONObject;Ljava/lang/String;)F

    move-result p0

    .line 28
    new-instance v12, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;

    .line 29
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v10

    move-object v1, v12

    move-object v8, v0

    invoke-direct/range {v1 .. v11}, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    move-object p0, v12

    goto/16 :goto_3

    .line 30
    :cond_6
    const-string v0, "int32"

    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    .line 31
    invoke-static {p0, v1}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getInt(Lorg/json/JSONObject;Ljava/lang/String;)I

    move-result v0

    .line 32
    invoke-static {p0, v9}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getInt(Lorg/json/JSONObject;Ljava/lang/String;)I

    move-result v1

    .line 33
    invoke-static {p0, v8}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getInt(Lorg/json/JSONObject;Ljava/lang/String;)I

    move-result v8

    .line 34
    invoke-static {p0, v7}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getInt(Lorg/json/JSONObject;Ljava/lang/String;)I

    move-result p0

    .line 35
    new-instance v12, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;

    .line 36
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    move-object v1, v12

    move-object v8, v0

    invoke-direct/range {v1 .. v11}, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    .line 37
    :cond_7
    const-string v0, "double"

    invoke-virtual {v6, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    .line 38
    invoke-static {p0, v1}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getDouble(Lorg/json/JSONObject;Ljava/lang/String;)D

    move-result-wide v0

    .line 39
    invoke-static {p0, v9}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getDouble(Lorg/json/JSONObject;Ljava/lang/String;)D

    move-result-wide v9

    .line 40
    invoke-static {p0, v8}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getDouble(Lorg/json/JSONObject;Ljava/lang/String;)D

    move-result-wide v12

    .line 41
    invoke-static {p0, v7}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getDouble(Lorg/json/JSONObject;Ljava/lang/String;)D

    move-result-wide v7

    .line 42
    new-instance p0, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;

    .line 43
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-static {v9, v10}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v9

    invoke-static {v12, v13}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v10

    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v12

    move-object v1, p0

    move-object v7, v0

    move-object v8, v9

    move-object v9, v10

    move-object v10, v12

    invoke-direct/range {v1 .. v11}, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_3

    .line 44
    :cond_8
    :goto_1
    invoke-static {p0, v1}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getBoolean(Lorg/json/JSONObject;Ljava/lang/String;)Z

    move-result p0

    .line 45
    new-instance v0, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    move-object v1, v0

    invoke-direct/range {v1 .. v7}, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    move-object p0, v0

    goto :goto_3

    .line 46
    :cond_9
    :goto_2
    new-instance p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;

    invoke-direct {p0, v2, v3, v4, v5}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_3

    :cond_a
    const/4 p0, 0x0

    :goto_3
    return-object p0
.end method

.method private static getMenuItems(Lorg/json/JSONArray;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONArray;",
            ")",
            "Ljava/util/List<",
            "Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-lez v1, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    :goto_0
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-ge v1, v2, :cond_1

    .line 20
    .line 21
    :try_start_0
    invoke-virtual {p0, v1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 22
    .line 23
    .line 24
    move-result-object v2
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    invoke-static {v2}, Lcom/hiby/music/smartlink/tools/MenuJsonUtils;->getMenuItem(Lorg/json/JSONObject;)Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    :catch_0
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    return-object v0
.end method

.method public static getMenuLayout(Ljava/lang/String;)Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;
    .locals 2

    .line 1
    new-instance v0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "id"

    .line 12
    .line 13
    invoke-static {v1, p0}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getString(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {v0, p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->setId(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string p0, "parent_id"

    .line 21
    .line 22
    invoke-static {v1, p0}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getString(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {v0, p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->setParentId(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string p0, "name"

    .line 30
    .line 31
    invoke-static {v1, p0}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getString(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {v0, p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->setName(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string p0, "type"

    .line 39
    .line 40
    invoke-static {v1, p0}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getString(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {v0, p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->setType(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const-string p0, "widgets"

    .line 48
    .line 49
    invoke-static {v1, p0}, Lcom/hiby/music/smartlink/tools/JsonUtils;->getJSONArrayList(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONArray;

    .line 50
    .line 51
    .line 52
    move-result-object p0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 53
    invoke-static {p0}, Lcom/hiby/music/smartlink/tools/MenuJsonUtils;->getMenuItems(Lorg/json/JSONArray;)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {v0, p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->setChilds(Ljava/util/List;)V

    .line 58
    .line 59
    .line 60
    sget-object p0, Lcom/hiby/music/smartlink/tools/MenuJsonUtils;->menuMap:Ljava/util/HashMap;

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->getId()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    return-object v0

    .line 70
    :catch_0
    const/4 p0, 0x0

    .line 71
    return-object p0
.end method

.method public static getMenuLayoutById(Ljava/lang/String;)Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/tools/MenuJsonUtils;->menuMap:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;

    .line 8
    .line 9
    return-object p0
.end method

.method public static toJsonObject(Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;)Lorg/json/JSONObject;
    .locals 6

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    const-string v1, "id"

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 13
    .line 14
    .line 15
    const-string v1, "parent_id"

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->getParentId()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 22
    .line 23
    .line 24
    const-string v1, "name"

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->getName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 31
    .line 32
    .line 33
    const-string v1, "type"

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->getType()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->getType()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v2, "Button"

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_0

    .line 53
    .line 54
    check-cast p0, Lcom/hiby/music/smartlink/source/menu/MenuLinkItem;

    .line 55
    .line 56
    const-string v1, "link_id"

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuLinkItem;->getLinkId()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {v0, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 63
    .line 64
    .line 65
    goto/16 :goto_4

    .line 66
    .line 67
    :catch_0
    move-exception p0

    .line 68
    goto/16 :goto_3

    .line 69
    .line 70
    :cond_0
    const-string v2, "Switch"

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v2
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    const-string v3, "data"

    .line 77
    .line 78
    const-string v4, "data_type"

    .line 79
    .line 80
    const-string v5, ""

    .line 81
    .line 82
    if-nez v2, :cond_7

    .line 83
    .line 84
    :try_start_1
    const-string v2, "CheckBox"

    .line 85
    .line 86
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_1

    .line 91
    .line 92
    goto/16 :goto_2

    .line 93
    .line 94
    :cond_1
    const-string v2, "EditText"

    .line 95
    .line 96
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_2

    .line 101
    .line 102
    check-cast p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;

    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;->getDataType()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v0, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 109
    .line 110
    .line 111
    new-instance v1, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;->getData()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-virtual {v0, v3, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 131
    .line 132
    .line 133
    goto/16 :goto_4

    .line 134
    .line 135
    :cond_2
    const-string v2, "ListBox"

    .line 136
    .line 137
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    if-eqz v2, :cond_3

    .line 142
    .line 143
    check-cast p0, Lcom/hiby/music/smartlink/source/menu/MenuListDataItem;

    .line 144
    .line 145
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;->getDataType()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v0, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 150
    .line 151
    .line 152
    new-instance v1, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;->getData()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 172
    .line 173
    .line 174
    new-instance v1, Lorg/json/JSONArray;

    .line 175
    .line 176
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuListDataItem;->getList()Ljava/util/List;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    invoke-direct {v1, p0}, Lorg/json/JSONArray;-><init>(Ljava/util/Collection;)V

    .line 181
    .line 182
    .line 183
    const-string p0, "list"

    .line 184
    .line 185
    invoke-virtual {v0, p0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 186
    .line 187
    .line 188
    goto/16 :goto_4

    .line 189
    .line 190
    :cond_3
    const-string v2, "SeekBarH"

    .line 191
    .line 192
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    if-nez v2, :cond_6

    .line 197
    .line 198
    const-string v2, "SeekBarV"

    .line 199
    .line 200
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    if-eqz v2, :cond_4

    .line 205
    .line 206
    goto :goto_1

    .line 207
    :cond_4
    const-string v2, "Menu"

    .line 208
    .line 209
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    if-eqz v1, :cond_8

    .line 214
    .line 215
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->getChilds()Ljava/util/List;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    if-eqz p0, :cond_8

    .line 220
    .line 221
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-lez v1, :cond_8

    .line 226
    .line 227
    new-instance v1, Lorg/json/JSONArray;

    .line 228
    .line 229
    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 230
    .line 231
    .line 232
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 237
    .line 238
    .line 239
    move-result v2

    .line 240
    if-eqz v2, :cond_5

    .line 241
    .line 242
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    check-cast v2, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;

    .line 247
    .line 248
    invoke-static {v2}, Lcom/hiby/music/smartlink/tools/MenuJsonUtils;->toJsonObject(Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;)Lorg/json/JSONObject;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 253
    .line 254
    .line 255
    goto :goto_0

    .line 256
    :cond_5
    const-string p0, "widgets"

    .line 257
    .line 258
    invoke-virtual {v0, p0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 259
    .line 260
    .line 261
    goto/16 :goto_4

    .line 262
    .line 263
    :cond_6
    :goto_1
    check-cast p0, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;

    .line 264
    .line 265
    const-string v1, "unit"

    .line 266
    .line 267
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->getUnit()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 272
    .line 273
    .line 274
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;->getDataType()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-virtual {v0, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 279
    .line 280
    .line 281
    new-instance v1, Ljava/lang/StringBuilder;

    .line 282
    .line 283
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 284
    .line 285
    .line 286
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;->getData()Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 301
    .line 302
    .line 303
    const-string v1, "min"

    .line 304
    .line 305
    new-instance v2, Ljava/lang/StringBuilder;

    .line 306
    .line 307
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 308
    .line 309
    .line 310
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->getMin()Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v2

    .line 324
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 325
    .line 326
    .line 327
    const-string v1, "max"

    .line 328
    .line 329
    new-instance v2, Ljava/lang/StringBuilder;

    .line 330
    .line 331
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 332
    .line 333
    .line 334
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->getMax()Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 339
    .line 340
    .line 341
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 342
    .line 343
    .line 344
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 349
    .line 350
    .line 351
    const-string v1, "step"

    .line 352
    .line 353
    new-instance v2, Ljava/lang/StringBuilder;

    .line 354
    .line 355
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 356
    .line 357
    .line 358
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;->getStep()Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object p0

    .line 362
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 366
    .line 367
    .line 368
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object p0

    .line 372
    invoke-virtual {v0, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 373
    .line 374
    .line 375
    goto :goto_4

    .line 376
    :cond_7
    :goto_2
    check-cast p0, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;

    .line 377
    .line 378
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;->getDataType()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    invoke-virtual {v0, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 383
    .line 384
    .line 385
    new-instance v1, Ljava/lang/StringBuilder;

    .line 386
    .line 387
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 388
    .line 389
    .line 390
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;->getData()Ljava/lang/Object;

    .line 391
    .line 392
    .line 393
    move-result-object p0

    .line 394
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 398
    .line 399
    .line 400
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object p0

    .line 404
    invoke-virtual {v0, v3, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 405
    .line 406
    .line 407
    goto :goto_4

    .line 408
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 409
    .line 410
    .line 411
    :cond_8
    :goto_4
    return-object v0
.end method
