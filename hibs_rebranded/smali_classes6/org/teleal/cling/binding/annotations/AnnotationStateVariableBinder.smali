.class public Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static log:Ljava/util/logging/Logger;


# instance fields
.field protected accessor:Lorg/teleal/cling/model/state/StateVariableAccessor;

.field protected annotation:Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

.field protected name:Ljava/lang/String;

.field protected stringConvertibleTypes:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Class;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lorg/teleal/cling/binding/annotations/AnnotationLocalServiceBinder;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->log:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lorg/teleal/cling/binding/annotations/UpnpStateVariable;Ljava/lang/String;Lorg/teleal/cling/model/state/StateVariableAccessor;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/teleal/cling/binding/annotations/UpnpStateVariable;",
            "Ljava/lang/String;",
            "Lorg/teleal/cling/model/state/StateVariableAccessor;",
            "Ljava/util/Set<",
            "Ljava/lang/Class;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->annotation:Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 5
    .line 6
    iput-object p2, p0, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->name:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->accessor:Lorg/teleal/cling/model/state/StateVariableAccessor;

    .line 9
    .line 10
    iput-object p4, p0, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->stringConvertibleTypes:Ljava/util/Set;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public createDatatype()Lorg/teleal/cling/model/types/Datatype;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/teleal/cling/binding/LocalServiceBindingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->datatype()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAccessor()Lorg/teleal/cling/model/state/StateVariableAccessor;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAccessor()Lorg/teleal/cling/model/state/StateVariableAccessor;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Lorg/teleal/cling/model/state/StateVariableAccessor;->getReturnType()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    sget-object v2, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->log:Ljava/util/logging/Logger;

    .line 30
    .line 31
    new-instance v3, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v4, "Using accessor return type as state variable type: "

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v2, v3}, Ljava/util/logging/Logger;->finer(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getStringConvertibleTypes()Ljava/util/Set;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-static {v2, v1}, Lorg/teleal/cling/model/ModelUtil;->isStringConvertibleType(Ljava/util/Set;Ljava/lang/Class;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_0

    .line 60
    .line 61
    sget-object v0, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->log:Ljava/util/logging/Logger;

    .line 62
    .line 63
    const-string v1, "Return type is string-convertible, using string datatype"

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->finer(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    sget-object v0, Lorg/teleal/cling/model/types/Datatype$Default;->STRING:Lorg/teleal/cling/model/types/Datatype$Default;

    .line 69
    .line 70
    invoke-virtual {v0}, Lorg/teleal/cling/model/types/Datatype$Default;->getBuiltinType()Lorg/teleal/cling/model/types/Datatype$Builtin;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v0}, Lorg/teleal/cling/model/types/Datatype$Builtin;->getDatatype()Lorg/teleal/cling/model/types/Datatype;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    return-object v0

    .line 79
    :cond_0
    invoke-static {v1}, Lorg/teleal/cling/model/types/Datatype$Default;->getByJavaType(Ljava/lang/Class;)Lorg/teleal/cling/model/types/Datatype$Default;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    if-eqz v1, :cond_1

    .line 84
    .line 85
    sget-object v0, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->log:Ljava/util/logging/Logger;

    .line 86
    .line 87
    new-instance v2, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    const-string v3, "Return type has default UPnP datatype: "

    .line 93
    .line 94
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v0, v2}, Ljava/util/logging/Logger;->finer(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1}, Lorg/teleal/cling/model/types/Datatype$Default;->getBuiltinType()Lorg/teleal/cling/model/types/Datatype$Builtin;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Lorg/teleal/cling/model/types/Datatype$Builtin;->getDatatype()Lorg/teleal/cling/model/types/Datatype;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    return-object v0

    .line 116
    :cond_1
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_3

    .line 121
    .line 122
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-interface {v1}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->allowedValues()[Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    array-length v1, v1

    .line 131
    if-gtz v1, :cond_2

    .line 132
    .line 133
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-interface {v1}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->allowedValuesEnum()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    sget-object v2, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    .line 142
    .line 143
    if-eq v1, v2, :cond_3

    .line 144
    .line 145
    :cond_2
    sget-object v0, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->log:Ljava/util/logging/Logger;

    .line 146
    .line 147
    const-string v1, "State variable has restricted allowed values, hence using \'string\' datatype"

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->finer(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    const-string v0, "string"

    .line 153
    .line 154
    :cond_3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-eqz v1, :cond_5

    .line 159
    .line 160
    sget-object v1, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->log:Ljava/util/logging/Logger;

    .line 161
    .line 162
    new-instance v2, Ljava/lang/StringBuilder;

    .line 163
    .line 164
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 165
    .line 166
    .line 167
    const-string v3, "Trying to find built-in UPnP datatype for detected name: "

    .line 168
    .line 169
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    invoke-virtual {v1, v2}, Ljava/util/logging/Logger;->finer(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-static {v0}, Lorg/teleal/cling/model/types/Datatype$Builtin;->getByDescriptorName(Ljava/lang/String;)Lorg/teleal/cling/model/types/Datatype$Builtin;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    if-eqz v0, :cond_4

    .line 187
    .line 188
    sget-object v1, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->log:Ljava/util/logging/Logger;

    .line 189
    .line 190
    new-instance v2, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 193
    .line 194
    .line 195
    const-string v3, "Found built-in UPnP datatype: "

    .line 196
    .line 197
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    invoke-virtual {v1, v2}, Ljava/util/logging/Logger;->finer(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v0}, Lorg/teleal/cling/model/types/Datatype$Builtin;->getDatatype()Lorg/teleal/cling/model/types/Datatype;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    return-object v0

    .line 215
    :cond_4
    new-instance v0, Lorg/teleal/cling/binding/LocalServiceBindingException;

    .line 216
    .line 217
    const-string v1, "No built-in UPnP datatype found, using CustomDataType (TODO: NOT IMPLEMENTED)"

    .line 218
    .line 219
    invoke-direct {v0, v1}, Lorg/teleal/cling/binding/LocalServiceBindingException;-><init>(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    throw v0

    .line 223
    :cond_5
    new-instance v0, Lorg/teleal/cling/binding/LocalServiceBindingException;

    .line 224
    .line 225
    new-instance v1, Ljava/lang/StringBuilder;

    .line 226
    .line 227
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 228
    .line 229
    .line 230
    const-string v2, "Could not detect datatype of state variable: "

    .line 231
    .line 232
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getName()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    invoke-direct {v0, v1}, Lorg/teleal/cling/binding/LocalServiceBindingException;-><init>(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    throw v0
.end method

.method public createDefaultValue(Lorg/teleal/cling/model/types/Datatype;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/teleal/cling/binding/LocalServiceBindingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->defaultValue()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->defaultValue()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {p1, v0}, Lorg/teleal/cling/model/types/Datatype;->valueOf(Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    sget-object p1, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->log:Ljava/util/logging/Logger;

    .line 27
    .line 28
    new-instance v0, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v1, "Found state variable default value: "

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v1}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->defaultValue()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p1, v0}, Ljava/util/logging/Logger;->finer(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-interface {p1}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->defaultValue()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    return-object p1

    .line 65
    :catch_0
    move-exception p1

    .line 66
    new-instance v0, Lorg/teleal/cling/binding/LocalServiceBindingException;

    .line 67
    .line 68
    new-instance v1, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v2, "Default value doesn\'t match datatype of state variable \'"

    .line 74
    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getName()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v2, "\': "

    .line 86
    .line 87
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-direct {v0, p1}, Lorg/teleal/cling/binding/LocalServiceBindingException;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw v0

    .line 105
    :cond_0
    const/4 p1, 0x0

    .line 106
    return-object p1
.end method

.method public createStateVariable()Lorg/teleal/cling/model/meta/StateVariable;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/teleal/cling/binding/LocalServiceBindingException;
        }
    .end annotation

    .line 1
    sget-object v0, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->log:Ljava/util/logging/Logger;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Creating state variable \'"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, "\' with accessor: "

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAccessor()Lorg/teleal/cling/model/state/StateVariableAccessor;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->createDatatype()Lorg/teleal/cling/model/types/Datatype;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0, v0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->createDefaultValue(Lorg/teleal/cling/model/types/Datatype;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    sget-object v2, Lorg/teleal/cling/model/types/Datatype$Builtin;->STRING:Lorg/teleal/cling/model/types/Datatype$Builtin;

    .line 48
    .line 49
    invoke-interface {v0}, Lorg/teleal/cling/model/types/Datatype;->getBuiltin()Lorg/teleal/cling/model/types/Datatype$Builtin;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    const-string v3, "Default value \'"

    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    const/4 v5, 0x0

    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-interface {v2}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->allowedValues()[Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    array-length v2, v2

    .line 72
    if-lez v2, :cond_0

    .line 73
    .line 74
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-interface {v2}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->allowedValues()[Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    goto :goto_0

    .line 83
    :cond_0
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-interface {v2}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->allowedValuesEnum()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    sget-object v6, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    .line 92
    .line 93
    if-eq v2, v6, :cond_1

    .line 94
    .line 95
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    invoke-interface {v2}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->allowedValuesEnum()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {p0, v2}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAllowedValues(Ljava/lang/Class;)[Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    goto :goto_0

    .line 108
    :cond_1
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAccessor()Lorg/teleal/cling/model/state/StateVariableAccessor;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    if-eqz v2, :cond_2

    .line 113
    .line 114
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAccessor()Lorg/teleal/cling/model/state/StateVariableAccessor;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-virtual {v2}, Lorg/teleal/cling/model/state/StateVariableAccessor;->getReturnType()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-virtual {v2}, Ljava/lang/Class;->isEnum()Z

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    if-eqz v2, :cond_2

    .line 127
    .line 128
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAccessor()Lorg/teleal/cling/model/state/StateVariableAccessor;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v2}, Lorg/teleal/cling/model/state/StateVariableAccessor;->getReturnType()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-virtual {p0, v2}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAllowedValues(Ljava/lang/Class;)[Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    goto :goto_0

    .line 141
    :cond_2
    sget-object v2, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->log:Ljava/util/logging/Logger;

    .line 142
    .line 143
    new-instance v6, Ljava/lang/StringBuilder;

    .line 144
    .line 145
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 146
    .line 147
    .line 148
    const-string v7, "Not restricting allowed values (of string typed state var): "

    .line 149
    .line 150
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getName()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v7

    .line 157
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    invoke-virtual {v2, v6}, Ljava/util/logging/Logger;->finer(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    move-object v2, v5

    .line 168
    :goto_0
    if-eqz v2, :cond_6

    .line 169
    .line 170
    if-eqz v1, :cond_6

    .line 171
    .line 172
    array-length v6, v2

    .line 173
    const/4 v7, 0x0

    .line 174
    :goto_1
    if-ge v7, v6, :cond_4

    .line 175
    .line 176
    aget-object v8, v2, v7

    .line 177
    .line 178
    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v8

    .line 182
    if-eqz v8, :cond_3

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 186
    .line 187
    goto :goto_1

    .line 188
    :cond_4
    new-instance v0, Lorg/teleal/cling/binding/LocalServiceBindingException;

    .line 189
    .line 190
    new-instance v2, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    const-string v1, "\' is not in allowed values of: "

    .line 202
    .line 203
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getName()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    invoke-direct {v0, v1}, Lorg/teleal/cling/binding/LocalServiceBindingException;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    throw v0

    .line 221
    :cond_5
    move-object v2, v5

    .line 222
    :cond_6
    :goto_2
    invoke-interface {v0}, Lorg/teleal/cling/model/types/Datatype;->getBuiltin()Lorg/teleal/cling/model/types/Datatype$Builtin;

    .line 223
    .line 224
    .line 225
    move-result-object v6

    .line 226
    invoke-static {v6}, Lorg/teleal/cling/model/types/Datatype$Builtin;->isNumeric(Lorg/teleal/cling/model/types/Datatype$Builtin;)Z

    .line 227
    .line 228
    .line 229
    move-result v6

    .line 230
    const-wide/16 v7, 0x0

    .line 231
    .line 232
    if-eqz v6, :cond_7

    .line 233
    .line 234
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 235
    .line 236
    .line 237
    move-result-object v6

    .line 238
    invoke-interface {v6}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->allowedValueMinimum()J

    .line 239
    .line 240
    .line 241
    move-result-wide v9

    .line 242
    cmp-long v6, v9, v7

    .line 243
    .line 244
    if-gtz v6, :cond_8

    .line 245
    .line 246
    :cond_7
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 247
    .line 248
    .line 249
    move-result-object v6

    .line 250
    invoke-interface {v6}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->allowedValueMaximum()J

    .line 251
    .line 252
    .line 253
    move-result-wide v9

    .line 254
    cmp-long v6, v9, v7

    .line 255
    .line 256
    if-lez v6, :cond_a

    .line 257
    .line 258
    :cond_8
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAllowedValueRange()Lorg/teleal/cling/model/meta/StateVariableAllowedValueRange;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    if-eqz v1, :cond_a

    .line 263
    .line 264
    if-eqz v5, :cond_a

    .line 265
    .line 266
    :try_start_0
    invoke-static {v1}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 267
    .line 268
    .line 269
    move-result-object v6

    .line 270
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 271
    .line 272
    .line 273
    move-result-wide v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 274
    invoke-virtual {v5, v6, v7}, Lorg/teleal/cling/model/meta/StateVariableAllowedValueRange;->isInRange(J)Z

    .line 275
    .line 276
    .line 277
    move-result v6

    .line 278
    if-eqz v6, :cond_9

    .line 279
    .line 280
    goto :goto_3

    .line 281
    :cond_9
    new-instance v0, Lorg/teleal/cling/binding/LocalServiceBindingException;

    .line 282
    .line 283
    new-instance v2, Ljava/lang/StringBuilder;

    .line 284
    .line 285
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    const-string v1, "\' is not in allowed range of: "

    .line 295
    .line 296
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getName()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    invoke-direct {v0, v1}, Lorg/teleal/cling/binding/LocalServiceBindingException;-><init>(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    throw v0

    .line 314
    :catch_0
    new-instance v0, Lorg/teleal/cling/binding/LocalServiceBindingException;

    .line 315
    .line 316
    new-instance v2, Ljava/lang/StringBuilder;

    .line 317
    .line 318
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    const-string v1, "\' is not numeric (for range checking) of: "

    .line 328
    .line 329
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getName()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-direct {v0, v1}, Lorg/teleal/cling/binding/LocalServiceBindingException;-><init>(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    throw v0

    .line 347
    :cond_a
    :goto_3
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 348
    .line 349
    .line 350
    move-result-object v3

    .line 351
    invoke-interface {v3}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->sendEvents()Z

    .line 352
    .line 353
    .line 354
    move-result v3

    .line 355
    if-eqz v3, :cond_c

    .line 356
    .line 357
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAccessor()Lorg/teleal/cling/model/state/StateVariableAccessor;

    .line 358
    .line 359
    .line 360
    move-result-object v6

    .line 361
    if-eqz v6, :cond_b

    .line 362
    .line 363
    goto :goto_4

    .line 364
    :cond_b
    new-instance v0, Lorg/teleal/cling/binding/LocalServiceBindingException;

    .line 365
    .line 366
    new-instance v1, Ljava/lang/StringBuilder;

    .line 367
    .line 368
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 369
    .line 370
    .line 371
    const-string v2, "State variable sends events but has no accessor for field or getter: "

    .line 372
    .line 373
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getName()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v1

    .line 387
    invoke-direct {v0, v1}, Lorg/teleal/cling/binding/LocalServiceBindingException;-><init>(Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    throw v0

    .line 391
    :cond_c
    :goto_4
    if-eqz v3, :cond_f

    .line 392
    .line 393
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 394
    .line 395
    .line 396
    move-result-object v6

    .line 397
    invoke-interface {v6}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->eventMaximumRateMilliseconds()I

    .line 398
    .line 399
    .line 400
    move-result v6

    .line 401
    if-lez v6, :cond_d

    .line 402
    .line 403
    sget-object v6, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->log:Ljava/util/logging/Logger;

    .line 404
    .line 405
    new-instance v7, Ljava/lang/StringBuilder;

    .line 406
    .line 407
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 408
    .line 409
    .line 410
    const-string v8, "Moderating state variable events using maximum rate (milliseconds): "

    .line 411
    .line 412
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 413
    .line 414
    .line 415
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 416
    .line 417
    .line 418
    move-result-object v8

    .line 419
    invoke-interface {v8}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->eventMaximumRateMilliseconds()I

    .line 420
    .line 421
    .line 422
    move-result v8

    .line 423
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 424
    .line 425
    .line 426
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v7

    .line 430
    invoke-virtual {v6, v7}, Ljava/util/logging/Logger;->finer(Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 434
    .line 435
    .line 436
    move-result-object v6

    .line 437
    invoke-interface {v6}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->eventMaximumRateMilliseconds()I

    .line 438
    .line 439
    .line 440
    move-result v6

    .line 441
    goto :goto_5

    .line 442
    :cond_d
    const/4 v6, 0x0

    .line 443
    :goto_5
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 444
    .line 445
    .line 446
    move-result-object v7

    .line 447
    invoke-interface {v7}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->eventMinimumDelta()I

    .line 448
    .line 449
    .line 450
    move-result v7

    .line 451
    if-lez v7, :cond_e

    .line 452
    .line 453
    invoke-interface {v0}, Lorg/teleal/cling/model/types/Datatype;->getBuiltin()Lorg/teleal/cling/model/types/Datatype$Builtin;

    .line 454
    .line 455
    .line 456
    move-result-object v7

    .line 457
    invoke-static {v7}, Lorg/teleal/cling/model/types/Datatype$Builtin;->isNumeric(Lorg/teleal/cling/model/types/Datatype$Builtin;)Z

    .line 458
    .line 459
    .line 460
    move-result v7

    .line 461
    if-eqz v7, :cond_e

    .line 462
    .line 463
    sget-object v4, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->log:Ljava/util/logging/Logger;

    .line 464
    .line 465
    new-instance v7, Ljava/lang/StringBuilder;

    .line 466
    .line 467
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 468
    .line 469
    .line 470
    const-string v8, "Moderating state variable events using minimum delta: "

    .line 471
    .line 472
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 473
    .line 474
    .line 475
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 476
    .line 477
    .line 478
    move-result-object v8

    .line 479
    invoke-interface {v8}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->eventMinimumDelta()I

    .line 480
    .line 481
    .line 482
    move-result v8

    .line 483
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 484
    .line 485
    .line 486
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v7

    .line 490
    invoke-virtual {v4, v7}, Ljava/util/logging/Logger;->finer(Ljava/lang/String;)V

    .line 491
    .line 492
    .line 493
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 494
    .line 495
    .line 496
    move-result-object v4

    .line 497
    invoke-interface {v4}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->eventMinimumDelta()I

    .line 498
    .line 499
    .line 500
    move-result v4

    .line 501
    move v11, v6

    .line 502
    move v6, v4

    .line 503
    move v4, v11

    .line 504
    goto :goto_6

    .line 505
    :cond_e
    move v4, v6

    .line 506
    :cond_f
    const/4 v6, 0x0

    .line 507
    :goto_6
    new-instance v7, Lorg/teleal/cling/model/meta/StateVariableTypeDetails;

    .line 508
    .line 509
    invoke-direct {v7, v0, v1, v2, v5}, Lorg/teleal/cling/model/meta/StateVariableTypeDetails;-><init>(Lorg/teleal/cling/model/types/Datatype;Ljava/lang/String;[Ljava/lang/String;Lorg/teleal/cling/model/meta/StateVariableAllowedValueRange;)V

    .line 510
    .line 511
    .line 512
    new-instance v0, Lorg/teleal/cling/model/meta/StateVariableEventDetails;

    .line 513
    .line 514
    invoke-direct {v0, v3, v4, v6}, Lorg/teleal/cling/model/meta/StateVariableEventDetails;-><init>(ZII)V

    .line 515
    .line 516
    .line 517
    new-instance v1, Lorg/teleal/cling/model/meta/StateVariable;

    .line 518
    .line 519
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getName()Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v2

    .line 523
    invoke-direct {v1, v2, v7, v0}, Lorg/teleal/cling/model/meta/StateVariable;-><init>(Ljava/lang/String;Lorg/teleal/cling/model/meta/StateVariableTypeDetails;Lorg/teleal/cling/model/meta/StateVariableEventDetails;)V

    .line 524
    .line 525
    .line 526
    return-object v1
.end method

.method public getAccessor()Lorg/teleal/cling/model/state/StateVariableAccessor;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->accessor:Lorg/teleal/cling/model/state/StateVariableAccessor;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAllowedValueRange()Lorg/teleal/cling/model/meta/StateVariableAllowedValueRange;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/teleal/cling/binding/LocalServiceBindingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->allowedValueMaximum()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v2}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->allowedValueMinimum()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    cmp-long v4, v0, v2

    .line 18
    .line 19
    if-ltz v4, :cond_0

    .line 20
    .line 21
    new-instance v0, Lorg/teleal/cling/model/meta/StateVariableAllowedValueRange;

    .line 22
    .line 23
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v1}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->allowedValueMinimum()J

    .line 28
    .line 29
    .line 30
    move-result-wide v6

    .line 31
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v1}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->allowedValueMaximum()J

    .line 36
    .line 37
    .line 38
    move-result-wide v8

    .line 39
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v1}, Lorg/teleal/cling/binding/annotations/UpnpStateVariable;->allowedValueStep()J

    .line 44
    .line 45
    .line 46
    move-result-wide v10

    .line 47
    move-object v5, v0

    .line 48
    invoke-direct/range {v5 .. v11}, Lorg/teleal/cling/model/meta/StateVariableAllowedValueRange;-><init>(JJJ)V

    .line 49
    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_0
    new-instance v0, Lorg/teleal/cling/binding/LocalServiceBindingException;

    .line 53
    .line 54
    new-instance v1, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v2, "Allowed value range maximum is smaller than minimum: "

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getName()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-direct {v0, v1}, Lorg/teleal/cling/binding/LocalServiceBindingException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0
.end method

.method public getAllowedValues(Ljava/lang/Class;)[Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/teleal/cling/binding/LocalServiceBindingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Class;->isEnum()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    sget-object v0, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->log:Ljava/util/logging/Logger;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "Restricting allowed values of state variable to Enum: "

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->finer(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    array-length v0, v0

    .line 38
    new-array v0, v0, [Ljava/lang/String;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    array-length v2, v2

    .line 46
    if-ge v1, v2, :cond_1

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    aget-object v2, v2, v1

    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    const/16 v4, 0x20

    .line 63
    .line 64
    if-gt v3, v4, :cond_0

    .line 65
    .line 66
    sget-object v3, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->log:Ljava/util/logging/Logger;

    .line 67
    .line 68
    new-instance v4, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v5, "Adding allowed value (converted to string): "

    .line 74
    .line 75
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    invoke-virtual {v3, v4}, Ljava/util/logging/Logger;->finer(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    aput-object v2, v0, v1

    .line 97
    .line 98
    add-int/lit8 v1, v1, 0x1

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_0
    new-instance p1, Lorg/teleal/cling/binding/LocalServiceBindingException;

    .line 102
    .line 103
    new-instance v0, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 106
    .line 107
    .line 108
    const-string v1, "Allowed value string (that is, Enum constant name) is longer than 32 characters: "

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-direct {p1, v0}, Lorg/teleal/cling/binding/LocalServiceBindingException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw p1

    .line 128
    :cond_1
    return-object v0

    .line 129
    :cond_2
    new-instance v0, Lorg/teleal/cling/binding/LocalServiceBindingException;

    .line 130
    .line 131
    new-instance v1, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    const-string v2, "Allowed values type is not an Enum: "

    .line 137
    .line 138
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-direct {v0, p1}, Lorg/teleal/cling/binding/LocalServiceBindingException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw v0
.end method

.method public getAnnotation()Lorg/teleal/cling/binding/annotations/UpnpStateVariable;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->annotation:Lorg/teleal/cling/binding/annotations/UpnpStateVariable;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStringConvertibleTypes()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Class;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/binding/annotations/AnnotationStateVariableBinder;->stringConvertibleTypes:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method
