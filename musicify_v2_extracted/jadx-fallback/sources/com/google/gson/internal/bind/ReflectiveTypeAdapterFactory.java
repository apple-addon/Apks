package com.google.gson.internal.bind;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ReflectiveTypeAdapterFactory implements com.google.gson.TypeAdapterFactory {
    private final com.google.gson.internal.ConstructorConstructor constructorConstructor;
    private final com.google.gson.internal.Excluder excluder;
    private final com.google.gson.FieldNamingStrategy fieldNamingPolicy;
    private final com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;
    private final java.util.List<com.google.gson.ReflectionAccessFilter> reflectionFilters;


    /* JADX INFO: compiled from: MusicApp */
    public static abstract class Adapter<T, A> extends com.google.gson.TypeAdapter<T> {
        final java.util.Map<java.lang.String, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField> boundFields;

        public Adapter(java.util.Map<java.lang.String, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField> r1) {
                r0 = this;
                r0.<init>()
                r0.boundFields = r1
                return
        }

        public abstract A createAccumulator();

        public abstract T finalize(A r1);

        @Override // com.google.gson.TypeAdapter
        public T read(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
                r3 = this;
                com.google.gson.stream.JsonToken r0 = r4.peek()
                com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.NULL
                if (r0 != r1) goto Ld
                r4.nextNull()
                r3 = 0
                return r3
            Ld:
                java.lang.Object r0 = r3.createAccumulator()
                r4.beginObject()     // Catch: java.lang.IllegalAccessException -> L3d java.lang.IllegalStateException -> L43
            L14:
                boolean r1 = r4.hasNext()     // Catch: java.lang.IllegalAccessException -> L3d java.lang.IllegalStateException -> L43
                if (r1 == 0) goto L35
                java.lang.String r1 = r4.nextName()     // Catch: java.lang.IllegalAccessException -> L3d java.lang.IllegalStateException -> L43
                java.util.Map<java.lang.String, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField> r2 = r3.boundFields     // Catch: java.lang.IllegalAccessException -> L3d java.lang.IllegalStateException -> L43
                java.lang.Object r1 = r2.get(r1)     // Catch: java.lang.IllegalAccessException -> L3d java.lang.IllegalStateException -> L43
                com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField r1 = (com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField) r1     // Catch: java.lang.IllegalAccessException -> L3d java.lang.IllegalStateException -> L43
                if (r1 == 0) goto L31
                boolean r2 = r1.deserialized     // Catch: java.lang.IllegalAccessException -> L3d java.lang.IllegalStateException -> L43
                if (r2 != 0) goto L2d
                goto L31
            L2d:
                r3.readField(r0, r4, r1)     // Catch: java.lang.IllegalAccessException -> L3d java.lang.IllegalStateException -> L43
                goto L14
            L31:
                r4.skipValue()     // Catch: java.lang.IllegalAccessException -> L3d java.lang.IllegalStateException -> L43
                goto L14
            L35:
                r4.endObject()
                java.lang.Object r3 = r3.finalize(r0)
                return r3
            L3d:
                r3 = move-exception
                java.lang.RuntimeException r3 = com.google.gson.internal.reflect.ReflectionHelper.createExceptionForUnexpectedIllegalAccess(r3)
                throw r3
            L43:
                r3 = move-exception
                com.google.gson.JsonSyntaxException r4 = new com.google.gson.JsonSyntaxException
                r4.<init>(r3)
                throw r4
        }

        public abstract void readField(A r1, com.google.gson.stream.JsonReader r2, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField r3) throws java.lang.IllegalAccessException, java.io.IOException;

        @Override // com.google.gson.TypeAdapter
        public void write(com.google.gson.stream.JsonWriter r2, T r3) throws java.io.IOException {
                r1 = this;
                if (r3 != 0) goto L6
                r2.nullValue()
                return
            L6:
                r2.beginObject()
                java.util.Map<java.lang.String, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField> r1 = r1.boundFields     // Catch: java.lang.IllegalAccessException -> L27
                java.util.Collection r1 = r1.values()     // Catch: java.lang.IllegalAccessException -> L27
                java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.IllegalAccessException -> L27
            L13:
                boolean r0 = r1.hasNext()     // Catch: java.lang.IllegalAccessException -> L27
                if (r0 == 0) goto L23
                java.lang.Object r0 = r1.next()     // Catch: java.lang.IllegalAccessException -> L27
                com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField r0 = (com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField) r0     // Catch: java.lang.IllegalAccessException -> L27
                r0.write(r2, r3)     // Catch: java.lang.IllegalAccessException -> L27
                goto L13
            L23:
                r2.endObject()
                return
            L27:
                r1 = move-exception
                java.lang.RuntimeException r1 = com.google.gson.internal.reflect.ReflectionHelper.createExceptionForUnexpectedIllegalAccess(r1)
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class BoundField {
        final boolean deserialized;
        final java.lang.reflect.Field field;
        final java.lang.String fieldName;
        final java.lang.String name;
        final boolean serialized;

        public BoundField(java.lang.String r1, java.lang.reflect.Field r2, boolean r3, boolean r4) {
                r0 = this;
                r0.<init>()
                r0.name = r1
                r0.field = r2
                java.lang.String r1 = r2.getName()
                r0.fieldName = r1
                r0.serialized = r3
                r0.deserialized = r4
                return
        }

        public abstract void readIntoArray(com.google.gson.stream.JsonReader r1, int r2, java.lang.Object[] r3) throws java.io.IOException, com.google.gson.JsonParseException;

        public abstract void readIntoField(com.google.gson.stream.JsonReader r1, java.lang.Object r2) throws java.io.IOException, java.lang.IllegalAccessException;

        public abstract void write(com.google.gson.stream.JsonWriter r1, java.lang.Object r2) throws java.io.IOException, java.lang.IllegalAccessException;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class FieldReflectionAdapter<T> extends com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter<T, T> {
        private final com.google.gson.internal.ObjectConstructor<T> constructor;

        public FieldReflectionAdapter(com.google.gson.internal.ObjectConstructor<T> r1, java.util.Map<java.lang.String, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField> r2) {
                r0 = this;
                r0.<init>(r2)
                r0.constructor = r1
                return
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public T createAccumulator() {
                r0 = this;
                com.google.gson.internal.ObjectConstructor<T> r0 = r0.constructor
                java.lang.Object r0 = r0.construct()
                return r0
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public T finalize(T r1) {
                r0 = this;
                return r1
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public void readField(T r1, com.google.gson.stream.JsonReader r2, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField r3) throws java.lang.IllegalAccessException, java.io.IOException {
                r0 = this;
                r3.readIntoField(r2, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class RecordAdapter<T> extends com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter<T, java.lang.Object[]> {
        static final java.util.Map<java.lang.Class<?>, java.lang.Object> PRIMITIVE_DEFAULTS = null;
        private final java.util.Map<java.lang.String, java.lang.Integer> componentIndices;
        private final java.lang.reflect.Constructor<T> constructor;
        private final java.lang.Object[] constructorArgsDefaults;

        static {
                java.util.Map r0 = primitiveDefaults()
                com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.RecordAdapter.PRIMITIVE_DEFAULTS = r0
                return
        }

        public RecordAdapter(java.lang.Class<T> r4, java.util.Map<java.lang.String, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField> r5, boolean r6) {
                r3 = this;
                r3.<init>(r5)
                java.util.HashMap r5 = new java.util.HashMap
                r5.<init>()
                r3.componentIndices = r5
                java.lang.reflect.Constructor r5 = com.google.gson.internal.reflect.ReflectionHelper.getCanonicalRecordConstructor(r4)
                r3.constructor = r5
                if (r6 == 0) goto L17
                r6 = 0
                com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.access$000(r6, r5)
                goto L1a
            L17:
                com.google.gson.internal.reflect.ReflectionHelper.makeAccessible(r5)
            L1a:
                java.lang.String[] r4 = com.google.gson.internal.reflect.ReflectionHelper.getRecordComponentNames(r4)
                r5 = 0
                r6 = r5
            L20:
                int r0 = r4.length
                if (r6 >= r0) goto L31
                java.util.Map<java.lang.String, java.lang.Integer> r0 = r3.componentIndices
                r1 = r4[r6]
                java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
                r0.put(r1, r2)
                int r6 = r6 + 1
                goto L20
            L31:
                java.lang.reflect.Constructor<T> r4 = r3.constructor
                java.lang.Class[] r4 = r4.getParameterTypes()
                int r6 = r4.length
                java.lang.Object[] r6 = new java.lang.Object[r6]
                r3.constructorArgsDefaults = r6
            L3c:
                int r6 = r4.length
                if (r5 >= r6) goto L4e
                java.lang.Object[] r6 = r3.constructorArgsDefaults
                java.util.Map<java.lang.Class<?>, java.lang.Object> r0 = com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.RecordAdapter.PRIMITIVE_DEFAULTS
                r1 = r4[r5]
                java.lang.Object r0 = r0.get(r1)
                r6[r5] = r0
                int r5 = r5 + 1
                goto L3c
            L4e:
                return
        }

        private static java.util.Map<java.lang.Class<?>, java.lang.Object> primitiveDefaults() {
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r1 = 0
                java.lang.Byte r2 = java.lang.Byte.valueOf(r1)
                java.lang.Class r3 = java.lang.Byte.TYPE
                r0.put(r3, r2)
                java.lang.Short r2 = java.lang.Short.valueOf(r1)
                java.lang.Class r3 = java.lang.Short.TYPE
                r0.put(r3, r2)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
                java.lang.Class r3 = java.lang.Integer.TYPE
                r0.put(r3, r2)
                r2 = 0
                java.lang.Long r2 = java.lang.Long.valueOf(r2)
                java.lang.Class r3 = java.lang.Long.TYPE
                r0.put(r3, r2)
                r2 = 0
                java.lang.Float r2 = java.lang.Float.valueOf(r2)
                java.lang.Class r3 = java.lang.Float.TYPE
                r0.put(r3, r2)
                r2 = 0
                java.lang.Double r2 = java.lang.Double.valueOf(r2)
                java.lang.Class r3 = java.lang.Double.TYPE
                r0.put(r3, r2)
                java.lang.Character r1 = java.lang.Character.valueOf(r1)
                java.lang.Class r2 = java.lang.Character.TYPE
                r0.put(r2, r1)
                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                java.lang.Class r2 = java.lang.Boolean.TYPE
                r0.put(r2, r1)
                return r0
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public /* bridge */ /* synthetic */ java.lang.Object[] createAccumulator() {
                r0 = this;
                java.lang.Object[] r0 = r0.createAccumulator2()
                return r0
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* JADX INFO: renamed from: createAccumulator, reason: avoid collision after fix types in other method */
        public java.lang.Object[] createAccumulator2() {
                r0 = this;
                java.lang.Object[] r0 = r0.constructorArgsDefaults
                java.lang.Object r0 = r0.clone()
                java.lang.Object[] r0 = (java.lang.Object[]) r0
                return r0
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public /* bridge */ /* synthetic */ java.lang.Object finalize(java.lang.Object[] r1) {
                r0 = this;
                java.lang.Object[] r1 = (java.lang.Object[]) r1
                java.lang.Object r0 = r0.finalize2(r1)
                return r0
        }

        /* JADX INFO: renamed from: finalize, reason: avoid collision after fix types in other method */
        public T finalize2(java.lang.Object[] r6) {
                r5 = this;
                java.lang.String r0 = "' with args "
                java.lang.String r1 = "Failed to invoke constructor '"
                java.lang.reflect.Constructor<T> r2 = r5.constructor     // Catch: java.lang.reflect.InvocationTargetException -> Lb java.lang.Throwable -> Ld java.lang.IllegalAccessException -> L57
                java.lang.Object r5 = r2.newInstance(r6)     // Catch: java.lang.reflect.InvocationTargetException -> Lb java.lang.Throwable -> Ld java.lang.IllegalAccessException -> L57
                return r5
            Lb:
                r2 = move-exception
                goto Lf
            Ld:
                r2 = move-exception
                goto L35
            Lf:
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>(r1)
                java.lang.reflect.Constructor<T> r5 = r5.constructor
                java.lang.String r5 = com.google.gson.internal.reflect.ReflectionHelper.constructorToString(r5)
                r4.append(r5)
                r4.append(r0)
                java.lang.String r5 = java.util.Arrays.toString(r6)
                r4.append(r5)
                java.lang.String r5 = r4.toString()
                java.lang.Throwable r6 = r2.getCause()
                r3.<init>(r5, r6)
                throw r3
            L35:
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>(r1)
                java.lang.reflect.Constructor<T> r5 = r5.constructor
                java.lang.String r5 = com.google.gson.internal.reflect.ReflectionHelper.constructorToString(r5)
                r4.append(r5)
                r4.append(r0)
                java.lang.String r5 = java.util.Arrays.toString(r6)
                r4.append(r5)
                java.lang.String r5 = r4.toString()
                r3.<init>(r5, r2)
                throw r3
            L57:
                r5 = move-exception
                java.lang.RuntimeException r5 = com.google.gson.internal.reflect.ReflectionHelper.createExceptionForUnexpectedIllegalAccess(r5)
                throw r5
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public /* bridge */ /* synthetic */ void readField(java.lang.Object[] r1, com.google.gson.stream.JsonReader r2, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField r3) throws java.lang.IllegalAccessException, java.io.IOException {
                r0 = this;
                java.lang.Object[] r1 = (java.lang.Object[]) r1
                r0.readField2(r1, r2, r3)
                return
        }

        /* JADX INFO: renamed from: readField, reason: avoid collision after fix types in other method */
        public void readField2(java.lang.Object[] r3, com.google.gson.stream.JsonReader r4, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField r5) throws java.io.IOException {
                r2 = this;
                java.util.Map<java.lang.String, java.lang.Integer> r0 = r2.componentIndices
                java.lang.String r1 = r5.fieldName
                java.lang.Object r0 = r0.get(r1)
                java.lang.Integer r0 = (java.lang.Integer) r0
                if (r0 == 0) goto L14
                int r2 = r0.intValue()
                r5.readIntoArray(r4, r2, r3)
                return
            L14:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r0 = "Could not find the index in the constructor '"
                r4.<init>(r0)
                java.lang.reflect.Constructor<T> r2 = r2.constructor
                java.lang.String r2 = com.google.gson.internal.reflect.ReflectionHelper.constructorToString(r2)
                r4.append(r2)
                java.lang.String r2 = "' for field with name '"
                r4.append(r2)
                java.lang.String r2 = r5.fieldName
                java.lang.String r5 = "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters."
                java.lang.String r2 = J3.B.a(r4, r2, r5)
                r3.<init>(r2)
                throw r3
        }
    }

    public ReflectiveTypeAdapterFactory(com.google.gson.internal.ConstructorConstructor r1, com.google.gson.FieldNamingStrategy r2, com.google.gson.internal.Excluder r3, com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory r4, java.util.List<com.google.gson.ReflectionAccessFilter> r5) {
            r0 = this;
            r0.<init>()
            r0.constructorConstructor = r1
            r0.fieldNamingPolicy = r2
            r0.excluder = r3
            r0.jsonAdapterFactory = r4
            r0.reflectionFilters = r5
            return
    }

    public static /* synthetic */ void access$000(java.lang.Object r0, java.lang.reflect.AccessibleObject r1) {
            checkAccessible(r0, r1)
            return
    }

    private static <M extends java.lang.reflect.AccessibleObject & java.lang.reflect.Member> void checkAccessible(java.lang.Object r1, M r2) {
            r0 = r2
            java.lang.reflect.Member r0 = (java.lang.reflect.Member) r0
            int r0 = r0.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isStatic(r0)
            if (r0 == 0) goto Le
            r1 = 0
        Le:
            boolean r1 = com.google.gson.internal.ReflectionAccessFilterHelper.canAccess(r2, r1)
            if (r1 == 0) goto L15
            return
        L15:
            r1 = 1
            java.lang.String r1 = com.google.gson.internal.reflect.ReflectionHelper.getAccessibleObjectDescription(r2, r1)
            com.google.gson.JsonIOException r2 = new com.google.gson.JsonIOException
            java.lang.String r0 = " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."
            java.lang.String r1 = A.c.d(r1, r0)
            r2.<init>(r1)
            throw r2
    }

    private com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField createBoundField(com.google.gson.Gson r15, java.lang.reflect.Field r16, java.lang.reflect.Method r17, java.lang.String r18, com.google.gson.reflect.TypeToken<?> r19, boolean r20, boolean r21, boolean r22) {
            r14 = this;
            r11 = r19
            java.lang.Class r0 = r11.getRawType()
            boolean r12 = com.google.gson.internal.Primitives.isPrimitive(r0)
            int r0 = r16.getModifiers()
            boolean r1 = java.lang.reflect.Modifier.isStatic(r0)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1e
            boolean r0 = java.lang.reflect.Modifier.isFinal(r0)
            if (r0 == 0) goto L1e
            r13 = r3
            goto L1f
        L1e:
            r13 = r2
        L1f:
            java.lang.Class<com.google.gson.annotations.JsonAdapter> r0 = com.google.gson.annotations.JsonAdapter.class
            r1 = r16
            java.lang.annotation.Annotation r0 = r1.getAnnotation(r0)
            com.google.gson.annotations.JsonAdapter r0 = (com.google.gson.annotations.JsonAdapter) r0
            if (r0 == 0) goto L34
            com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory r4 = r14.jsonAdapterFactory
            com.google.gson.internal.ConstructorConstructor r5 = r14.constructorConstructor
            com.google.gson.TypeAdapter r0 = r4.getTypeAdapter(r5, r15, r11, r0)
            goto L35
        L34:
            r0 = 0
        L35:
            if (r0 == 0) goto L39
            r8 = r3
            goto L3a
        L39:
            r8 = r2
        L3a:
            if (r0 != 0) goto L40
            com.google.gson.TypeAdapter r0 = r15.getAdapter(r11)
        L40:
            r9 = r0
            com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1 r0 = new com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1
            r10 = r15
            r7 = r17
            r2 = r18
            r4 = r20
            r5 = r21
            r6 = r22
            r3 = r1
            r1 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
    }

    private java.util.Map<java.lang.String, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField> getBoundFields(com.google.gson.Gson r23, com.google.gson.reflect.TypeToken<?> r24, java.lang.Class<?> r25, boolean r26, boolean r27) {
            r22 = this;
            r0 = r22
            r9 = r25
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            boolean r1 = r9.isInterface()
            if (r1 == 0) goto L11
            goto L172
        L11:
            r11 = r24
            r1 = r26
            r12 = r9
        L16:
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            if (r12 == r2) goto L172
            java.lang.reflect.Field[] r13 = r12.getDeclaredFields()
            r14 = 1
            r15 = 0
            if (r12 == r9) goto L36
            int r2 = r13.length
            if (r2 <= 0) goto L36
            java.util.List<com.google.gson.ReflectionAccessFilter> r1 = r0.reflectionFilters
            com.google.gson.ReflectionAccessFilter$FilterResult r1 = com.google.gson.internal.ReflectionAccessFilterHelper.getFilterResult(r1, r12)
            com.google.gson.ReflectionAccessFilter$FilterResult r2 = com.google.gson.ReflectionAccessFilter.FilterResult.BLOCK_ALL
            if (r1 == r2) goto L38
            com.google.gson.ReflectionAccessFilter$FilterResult r2 = com.google.gson.ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE
            if (r1 != r2) goto L35
            r1 = r14
            goto L36
        L35:
            r1 = r15
        L36:
            r8 = r1
            goto L59
        L38:
            com.google.gson.JsonIOException r0 = new com.google.gson.JsonIOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ReflectionAccessFilter does not permit using reflection for "
            r1.<init>(r2)
            r1.append(r12)
            java.lang.String r2 = " (supertype of "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r2 = "). Register a TypeAdapter for this type or adjust the access filter."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L59:
            int r1 = r13.length
            r2 = r15
        L5b:
            if (r2 >= r1) goto L157
            r3 = r2
            r2 = r13[r3]
            boolean r4 = r0.includeField(r2, r14)
            boolean r5 = r0.includeField(r2, r15)
            if (r4 != 0) goto L76
            if (r5 != 0) goto L76
            r18 = r1
            r19 = r3
            r24 = r11
            r17 = r13
            goto L114
        L76:
            if (r27 == 0) goto Lb7
            int r7 = r2.getModifiers()
            boolean r7 = java.lang.reflect.Modifier.isStatic(r7)
            if (r7 == 0) goto L86
            r5 = r3
            r7 = r15
        L84:
            r3 = 0
            goto Lba
        L86:
            java.lang.reflect.Method r7 = com.google.gson.internal.reflect.ReflectionHelper.getAccessor(r12, r2)
            if (r8 != 0) goto L8f
            com.google.gson.internal.reflect.ReflectionHelper.makeAccessible(r7)
        L8f:
            java.lang.Class<com.google.gson.annotations.SerializedName> r6 = com.google.gson.annotations.SerializedName.class
            java.lang.annotation.Annotation r16 = r7.getAnnotation(r6)
            if (r16 == 0) goto Lb0
            java.lang.annotation.Annotation r6 = r2.getAnnotation(r6)
            if (r6 == 0) goto L9e
            goto Lb0
        L9e:
            java.lang.String r0 = com.google.gson.internal.reflect.ReflectionHelper.getAccessibleObjectDescription(r7, r15)
            com.google.gson.JsonIOException r1 = new com.google.gson.JsonIOException
            java.lang.String r2 = "@SerializedName on "
            java.lang.String r3 = " is not supported"
            java.lang.String r0 = F9.j.c(r2, r0, r3)
            r1.<init>(r0)
            throw r1
        Lb0:
            r21 = r5
            r5 = r3
            r3 = r7
            r7 = r21
            goto Lba
        Lb7:
            r7 = r5
            r5 = r3
            goto L84
        Lba:
            if (r8 != 0) goto Lc1
            if (r3 != 0) goto Lc1
            com.google.gson.internal.reflect.ReflectionHelper.makeAccessible(r2)
        Lc1:
            java.lang.reflect.Type r6 = r11.getType()
            java.lang.reflect.Type r14 = r2.getGenericType()
            java.lang.reflect.Type r14 = com.google.gson.internal.C$Gson$Types.resolve(r6, r12, r14)
            java.util.List r6 = r0.getFieldNames(r2)
            int r15 = r6.size()
            r24 = r11
            r17 = r13
            r11 = 0
            r13 = 0
        Ldb:
            if (r13 >= r15) goto L10e
            java.lang.Object r18 = r6.get(r13)
            java.lang.String r18 = (java.lang.String) r18
            if (r13 == 0) goto Le6
            r4 = 0
        Le6:
            r19 = r5
            com.google.gson.reflect.TypeToken r5 = com.google.gson.reflect.TypeToken.get(r14)
            r20 = r6
            r6 = r4
            r4 = r18
            r18 = r1
            r1 = r23
            com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField r5 = r0.createBoundField(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r0 = r10.put(r4, r5)
            com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField r0 = (com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField) r0
            if (r11 != 0) goto L102
            r11 = r0
        L102:
            int r13 = r13 + 1
            r0 = r22
            r4 = r6
            r1 = r18
            r5 = r19
            r6 = r20
            goto Ldb
        L10e:
            r18 = r1
            r19 = r5
            if (r11 != 0) goto L122
        L114:
            int r2 = r19 + 1
            r14 = 1
            r15 = 0
            r0 = r22
            r11 = r24
            r13 = r17
            r1 = r18
            goto L5b
        L122:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Class "
            r1.<init>(r3)
            java.lang.String r3 = " declares multiple JSON fields named '"
            J3.I.b(r9, r1, r3)
            java.lang.String r3 = r11.name
            r1.append(r3)
            java.lang.String r3 = "'; conflict is caused by fields "
            r1.append(r3)
            java.lang.reflect.Field r3 = r11.field
            java.lang.String r3 = com.google.gson.internal.reflect.ReflectionHelper.fieldToString(r3)
            r1.append(r3)
            java.lang.String r3 = " and "
            r1.append(r3)
            java.lang.String r2 = com.google.gson.internal.reflect.ReflectionHelper.fieldToString(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L157:
            r24 = r11
            java.lang.reflect.Type r0 = r24.getType()
            java.lang.reflect.Type r1 = r12.getGenericSuperclass()
            java.lang.reflect.Type r0 = com.google.gson.internal.C$Gson$Types.resolve(r0, r12, r1)
            com.google.gson.reflect.TypeToken r11 = com.google.gson.reflect.TypeToken.get(r0)
            java.lang.Class r12 = r11.getRawType()
            r0 = r22
            r1 = r8
            goto L16
        L172:
            return r10
    }

    private java.util.List<java.lang.String> getFieldNames(java.lang.reflect.Field r3) {
            r2 = this;
            java.lang.Class<com.google.gson.annotations.SerializedName> r0 = com.google.gson.annotations.SerializedName.class
            java.lang.annotation.Annotation r0 = r3.getAnnotation(r0)
            com.google.gson.annotations.SerializedName r0 = (com.google.gson.annotations.SerializedName) r0
            if (r0 != 0) goto L15
            com.google.gson.FieldNamingStrategy r2 = r2.fieldNamingPolicy
            java.lang.String r2 = r2.translateName(r3)
            java.util.List r2 = java.util.Collections.singletonList(r2)
            return r2
        L15:
            java.lang.String r2 = r0.value()
            java.lang.String[] r3 = r0.alternate()
            int r0 = r3.length
            if (r0 != 0) goto L25
            java.util.List r2 = java.util.Collections.singletonList(r2)
            return r2
        L25:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r3.length
            int r1 = r1 + 1
            r0.<init>(r1)
            r0.add(r2)
            java.util.Collections.addAll(r0, r3)
            return r0
    }

    private boolean includeField(java.lang.reflect.Field r3, boolean r4) {
            r2 = this;
            com.google.gson.internal.Excluder r0 = r2.excluder
            java.lang.Class r1 = r3.getType()
            boolean r0 = r0.excludeClass(r1, r4)
            if (r0 != 0) goto L16
            com.google.gson.internal.Excluder r2 = r2.excluder
            boolean r2 = r2.excludeField(r3, r4)
            if (r2 != 0) goto L16
            r2 = 1
            return r2
        L16:
            r2 = 0
            return r2
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson r8, com.google.gson.reflect.TypeToken<T> r9) {
            r7 = this;
            java.lang.Class r3 = r9.getRawType()
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 != 0) goto Le
            r7 = 0
            return r7
        Le:
            java.util.List<com.google.gson.ReflectionAccessFilter> r0 = r7.reflectionFilters
            com.google.gson.ReflectionAccessFilter$FilterResult r0 = com.google.gson.internal.ReflectionAccessFilterHelper.getFilterResult(r0, r3)
            com.google.gson.ReflectionAccessFilter$FilterResult r1 = com.google.gson.ReflectionAccessFilter.FilterResult.BLOCK_ALL
            if (r0 == r1) goto L49
            com.google.gson.ReflectionAccessFilter$FilterResult r1 = com.google.gson.ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE
            if (r0 != r1) goto L1f
            r0 = 1
        L1d:
            r4 = r0
            goto L21
        L1f:
            r0 = 0
            goto L1d
        L21:
            boolean r0 = com.google.gson.internal.reflect.ReflectionHelper.isRecord(r3)
            if (r0 == 0) goto L35
            com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$RecordAdapter r6 = new com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$RecordAdapter
            r5 = 1
            r0 = r7
            r1 = r8
            r2 = r9
            java.util.Map r7 = r0.getBoundFields(r1, r2, r3, r4, r5)
            r6.<init>(r3, r7, r4)
            return r6
        L35:
            r0 = r7
            r1 = r8
            r2 = r9
            com.google.gson.internal.ConstructorConstructor r7 = r0.constructorConstructor
            com.google.gson.internal.ObjectConstructor r7 = r7.get(r2)
            com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$FieldReflectionAdapter r8 = new com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$FieldReflectionAdapter
            r5 = 0
            java.util.Map r9 = r0.getBoundFields(r1, r2, r3, r4, r5)
            r8.<init>(r7, r9)
            return r8
        L49:
            com.google.gson.JsonIOException r7 = new com.google.gson.JsonIOException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "ReflectionAccessFilter does not permit using reflection for "
            r8.<init>(r9)
            r8.append(r3)
            java.lang.String r9 = ". Register a TypeAdapter for this type or adjust the access filter."
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
    }
}
