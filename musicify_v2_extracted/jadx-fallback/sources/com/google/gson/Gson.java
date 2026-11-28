package com.google.gson;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Gson {
    static final boolean DEFAULT_COMPLEX_MAP_KEYS = false;
    static final java.lang.String DEFAULT_DATE_PATTERN = null;
    static final boolean DEFAULT_ESCAPE_HTML = true;
    static final com.google.gson.FieldNamingStrategy DEFAULT_FIELD_NAMING_STRATEGY = null;
    static final boolean DEFAULT_JSON_NON_EXECUTABLE = false;
    static final boolean DEFAULT_LENIENT = false;
    static final com.google.gson.ToNumberStrategy DEFAULT_NUMBER_TO_NUMBER_STRATEGY = null;
    static final com.google.gson.ToNumberStrategy DEFAULT_OBJECT_TO_NUMBER_STRATEGY = null;
    static final boolean DEFAULT_PRETTY_PRINT = false;
    static final boolean DEFAULT_SERIALIZE_NULLS = false;
    static final boolean DEFAULT_SPECIALIZE_FLOAT_VALUES = false;
    static final boolean DEFAULT_USE_JDK_UNSAFE = true;
    private static final java.lang.String JSON_NON_EXECUTABLE_PREFIX = ")]}'\n";
    final java.util.List<com.google.gson.TypeAdapterFactory> builderFactories;
    final java.util.List<com.google.gson.TypeAdapterFactory> builderHierarchyFactories;
    final boolean complexMapKeySerialization;
    private final com.google.gson.internal.ConstructorConstructor constructorConstructor;
    final java.lang.String datePattern;
    final int dateStyle;
    final com.google.gson.internal.Excluder excluder;
    final java.util.List<com.google.gson.TypeAdapterFactory> factories;
    final com.google.gson.FieldNamingStrategy fieldNamingStrategy;
    final boolean generateNonExecutableJson;
    final boolean htmlSafe;
    final java.util.Map<java.lang.reflect.Type, com.google.gson.InstanceCreator<?>> instanceCreators;
    private final com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;
    final boolean lenient;
    final com.google.gson.LongSerializationPolicy longSerializationPolicy;
    final com.google.gson.ToNumberStrategy numberToNumberStrategy;
    final com.google.gson.ToNumberStrategy objectToNumberStrategy;
    final boolean prettyPrinting;
    final java.util.List<com.google.gson.ReflectionAccessFilter> reflectionFilters;
    final boolean serializeNulls;
    final boolean serializeSpecialFloatingPointValues;
    private final java.lang.ThreadLocal<java.util.Map<com.google.gson.reflect.TypeToken<?>, com.google.gson.TypeAdapter<?>>> threadLocalAdapterResults;
    final int timeStyle;
    private final java.util.concurrent.ConcurrentMap<com.google.gson.reflect.TypeToken<?>, com.google.gson.TypeAdapter<?>> typeTokenCache;
    final boolean useJdkUnsafe;






    /* JADX INFO: compiled from: MusicApp */
    public static class FutureTypeAdapter<T> extends com.google.gson.internal.bind.SerializationDelegatingTypeAdapter<T> {
        private com.google.gson.TypeAdapter<T> delegate;

        public FutureTypeAdapter() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.delegate = r0
                return
        }

        private com.google.gson.TypeAdapter<T> delegate() {
                r1 = this;
                com.google.gson.TypeAdapter<T> r1 = r1.delegate
                if (r1 == 0) goto L5
                return r1
            L5:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "Adapter for type with cyclic dependency has been used before dependency has been resolved"
                r1.<init>(r0)
                throw r1
        }

        @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
        public com.google.gson.TypeAdapter<T> getSerializationDelegate() {
                r0 = this;
                com.google.gson.TypeAdapter r0 = r0.delegate()
                return r0
        }

        @Override // com.google.gson.TypeAdapter
        public T read(com.google.gson.stream.JsonReader r1) throws java.io.IOException {
                r0 = this;
                com.google.gson.TypeAdapter r0 = r0.delegate()
                java.lang.Object r0 = r0.read(r1)
                return r0
        }

        public void setDelegate(com.google.gson.TypeAdapter<T> r2) {
                r1 = this;
                com.google.gson.TypeAdapter<T> r0 = r1.delegate
                if (r0 != 0) goto L7
                r1.delegate = r2
                return
            L7:
                java.lang.AssertionError r1 = new java.lang.AssertionError
                java.lang.String r2 = "Delegate is already set"
                r1.<init>(r2)
                throw r1
        }

        @Override // com.google.gson.TypeAdapter
        public void write(com.google.gson.stream.JsonWriter r1, T r2) throws java.io.IOException {
                r0 = this;
                com.google.gson.TypeAdapter r0 = r0.delegate()
                r0.write(r1, r2)
                return
        }
    }

    static {
            com.google.gson.FieldNamingPolicy r0 = com.google.gson.FieldNamingPolicy.IDENTITY
            com.google.gson.Gson.DEFAULT_FIELD_NAMING_STRATEGY = r0
            com.google.gson.ToNumberPolicy r0 = com.google.gson.ToNumberPolicy.DOUBLE
            com.google.gson.Gson.DEFAULT_OBJECT_TO_NUMBER_STRATEGY = r0
            com.google.gson.ToNumberPolicy r0 = com.google.gson.ToNumberPolicy.LAZILY_PARSED_NUMBER
            com.google.gson.Gson.DEFAULT_NUMBER_TO_NUMBER_STRATEGY = r0
            return
    }

    public Gson() {
            r22 = this;
            com.google.gson.internal.Excluder r1 = com.google.gson.internal.Excluder.DEFAULT
            com.google.gson.FieldNamingStrategy r2 = com.google.gson.Gson.DEFAULT_FIELD_NAMING_STRATEGY
            java.util.Map r3 = java.util.Collections.EMPTY_MAP
            com.google.gson.LongSerializationPolicy r12 = com.google.gson.LongSerializationPolicy.DEFAULT
            java.lang.String r13 = com.google.gson.Gson.DEFAULT_DATE_PATTERN
            java.util.List r16 = java.util.Collections.EMPTY_LIST
            com.google.gson.ToNumberStrategy r19 = com.google.gson.Gson.DEFAULT_OBJECT_TO_NUMBER_STRATEGY
            com.google.gson.ToNumberStrategy r20 = com.google.gson.Gson.DEFAULT_NUMBER_TO_NUMBER_STRATEGY
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 1
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 1
            r14 = 2
            r15 = 2
            r17 = r16
            r18 = r16
            r21 = r16
            r0 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return
    }

    public Gson(com.google.gson.internal.Excluder r10, com.google.gson.FieldNamingStrategy r11, java.util.Map<java.lang.reflect.Type, com.google.gson.InstanceCreator<?>> r12, boolean r13, boolean r14, boolean r15, boolean r16, boolean r17, boolean r18, boolean r19, boolean r20, com.google.gson.LongSerializationPolicy r21, java.lang.String r22, int r23, int r24, java.util.List<com.google.gson.TypeAdapterFactory> r25, java.util.List<com.google.gson.TypeAdapterFactory> r26, java.util.List<com.google.gson.TypeAdapterFactory> r27, com.google.gson.ToNumberStrategy r28, com.google.gson.ToNumberStrategy r29, java.util.List<com.google.gson.ReflectionAccessFilter> r30) {
            r9 = this;
            r1 = r19
            r2 = r20
            r3 = r30
            r9.<init>()
            java.lang.ThreadLocal r4 = new java.lang.ThreadLocal
            r4.<init>()
            r9.threadLocalAdapterResults = r4
            java.util.concurrent.ConcurrentHashMap r4 = new java.util.concurrent.ConcurrentHashMap
            r4.<init>()
            r9.typeTokenCache = r4
            r9.excluder = r10
            r9.fieldNamingStrategy = r11
            r9.instanceCreators = r12
            com.google.gson.internal.ConstructorConstructor r4 = new com.google.gson.internal.ConstructorConstructor
            r4.<init>(r12, r2, r3)
            r9.constructorConstructor = r4
            r9.serializeNulls = r13
            r9.complexMapKeySerialization = r14
            r9.generateNonExecutableJson = r15
            r12 = r16
            r9.htmlSafe = r12
            r12 = r17
            r9.prettyPrinting = r12
            r12 = r18
            r9.lenient = r12
            r9.serializeSpecialFloatingPointValues = r1
            r9.useJdkUnsafe = r2
            r12 = r21
            r9.longSerializationPolicy = r12
            r2 = r22
            r9.datePattern = r2
            r2 = r23
            r9.dateStyle = r2
            r2 = r24
            r9.timeStyle = r2
            r2 = r25
            r9.builderFactories = r2
            r2 = r26
            r9.builderHierarchyFactories = r2
            r2 = r28
            r9.objectToNumberStrategy = r2
            r5 = r29
            r9.numberToNumberStrategy = r5
            r9.reflectionFilters = r3
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            com.google.gson.TypeAdapterFactory r7 = com.google.gson.internal.bind.TypeAdapters.JSON_ELEMENT_FACTORY
            r6.add(r7)
            com.google.gson.TypeAdapterFactory r2 = com.google.gson.internal.bind.ObjectTypeAdapter.getFactory(r2)
            r6.add(r2)
            r6.add(r10)
            r2 = r27
            r6.addAll(r2)
            com.google.gson.TypeAdapterFactory r2 = com.google.gson.internal.bind.TypeAdapters.STRING_FACTORY
            r6.add(r2)
            com.google.gson.TypeAdapterFactory r2 = com.google.gson.internal.bind.TypeAdapters.INTEGER_FACTORY
            r6.add(r2)
            com.google.gson.TypeAdapterFactory r2 = com.google.gson.internal.bind.TypeAdapters.BOOLEAN_FACTORY
            r6.add(r2)
            com.google.gson.TypeAdapterFactory r2 = com.google.gson.internal.bind.TypeAdapters.BYTE_FACTORY
            r6.add(r2)
            com.google.gson.TypeAdapterFactory r2 = com.google.gson.internal.bind.TypeAdapters.SHORT_FACTORY
            r6.add(r2)
            com.google.gson.TypeAdapter r12 = longAdapter(r12)
            java.lang.Class r2 = java.lang.Long.TYPE
            java.lang.Class<java.lang.Long> r7 = java.lang.Long.class
            com.google.gson.TypeAdapterFactory r2 = com.google.gson.internal.bind.TypeAdapters.newFactory(r2, r7, r12)
            r6.add(r2)
            java.lang.Class<java.lang.Double> r2 = java.lang.Double.class
            com.google.gson.TypeAdapter r7 = r9.doubleAdapter(r1)
            java.lang.Class r8 = java.lang.Double.TYPE
            com.google.gson.TypeAdapterFactory r2 = com.google.gson.internal.bind.TypeAdapters.newFactory(r8, r2, r7)
            r6.add(r2)
            java.lang.Class<java.lang.Float> r2 = java.lang.Float.class
            com.google.gson.TypeAdapter r1 = r9.floatAdapter(r1)
            java.lang.Class r7 = java.lang.Float.TYPE
            com.google.gson.TypeAdapterFactory r1 = com.google.gson.internal.bind.TypeAdapters.newFactory(r7, r2, r1)
            r6.add(r1)
            com.google.gson.TypeAdapterFactory r1 = com.google.gson.internal.bind.NumberTypeAdapter.getFactory(r5)
            r6.add(r1)
            com.google.gson.TypeAdapterFactory r1 = com.google.gson.internal.bind.TypeAdapters.ATOMIC_INTEGER_FACTORY
            r6.add(r1)
            com.google.gson.TypeAdapterFactory r1 = com.google.gson.internal.bind.TypeAdapters.ATOMIC_BOOLEAN_FACTORY
            r6.add(r1)
            java.lang.Class<java.util.concurrent.atomic.AtomicLong> r1 = java.util.concurrent.atomic.AtomicLong.class
            com.google.gson.TypeAdapter r2 = atomicLongAdapter(r12)
            com.google.gson.TypeAdapterFactory r1 = com.google.gson.internal.bind.TypeAdapters.newFactory(r1, r2)
            r6.add(r1)
            java.lang.Class<java.util.concurrent.atomic.AtomicLongArray> r1 = java.util.concurrent.atomic.AtomicLongArray.class
            com.google.gson.TypeAdapter r12 = atomicLongArrayAdapter(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.newFactory(r1, r12)
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.ATOMIC_INTEGER_ARRAY_FACTORY
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.CHARACTER_FACTORY
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.STRING_BUILDER_FACTORY
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.STRING_BUFFER_FACTORY
            r6.add(r12)
            java.lang.Class<java.math.BigDecimal> r12 = java.math.BigDecimal.class
            com.google.gson.TypeAdapter<java.math.BigDecimal> r1 = com.google.gson.internal.bind.TypeAdapters.BIG_DECIMAL
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.newFactory(r12, r1)
            r6.add(r12)
            java.lang.Class<java.math.BigInteger> r12 = java.math.BigInteger.class
            com.google.gson.TypeAdapter<java.math.BigInteger> r1 = com.google.gson.internal.bind.TypeAdapters.BIG_INTEGER
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.newFactory(r12, r1)
            r6.add(r12)
            java.lang.Class<com.google.gson.internal.LazilyParsedNumber> r12 = com.google.gson.internal.LazilyParsedNumber.class
            com.google.gson.TypeAdapter<com.google.gson.internal.LazilyParsedNumber> r1 = com.google.gson.internal.bind.TypeAdapters.LAZILY_PARSED_NUMBER
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.newFactory(r12, r1)
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.URL_FACTORY
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.URI_FACTORY
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.UUID_FACTORY
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.CURRENCY_FACTORY
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.LOCALE_FACTORY
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.INET_ADDRESS_FACTORY
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.BIT_SET_FACTORY
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.DateTypeAdapter.FACTORY
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.CALENDAR_FACTORY
            r6.add(r12)
            boolean r12 = com.google.gson.internal.sql.SqlTypesSupport.SUPPORTS_SQL_TYPES
            if (r12 == 0) goto L15b
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.sql.SqlTypesSupport.TIME_FACTORY
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.sql.SqlTypesSupport.DATE_FACTORY
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.sql.SqlTypesSupport.TIMESTAMP_FACTORY
            r6.add(r12)
        L15b:
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.ArrayTypeAdapter.FACTORY
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r12 = com.google.gson.internal.bind.TypeAdapters.CLASS_FACTORY
            r6.add(r12)
            com.google.gson.internal.bind.CollectionTypeAdapterFactory r12 = new com.google.gson.internal.bind.CollectionTypeAdapterFactory
            r12.<init>(r4)
            r6.add(r12)
            com.google.gson.internal.bind.MapTypeAdapterFactory r12 = new com.google.gson.internal.bind.MapTypeAdapterFactory
            r12.<init>(r4, r14)
            r6.add(r12)
            com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory r12 = new com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory
            r12.<init>(r4)
            r9.jsonAdapterFactory = r12
            r6.add(r12)
            com.google.gson.TypeAdapterFactory r0 = com.google.gson.internal.bind.TypeAdapters.ENUM_FACTORY
            r6.add(r0)
            com.google.gson.internal.bind.ReflectiveTypeAdapterFactory r0 = new com.google.gson.internal.bind.ReflectiveTypeAdapterFactory
            r15 = r10
            r14 = r11
            r16 = r12
            r12 = r0
            r17 = r3
            r13 = r4
            r12.<init>(r13, r14, r15, r16, r17)
            r6.add(r12)
            java.util.List r10 = java.util.Collections.unmodifiableList(r6)
            r9.factories = r10
            return
    }

    private static void assertFullConsumption(java.lang.Object r0, com.google.gson.stream.JsonReader r1) {
            if (r0 == 0) goto L21
            com.google.gson.stream.JsonToken r0 = r1.peek()     // Catch: java.io.IOException -> L13 com.google.gson.stream.MalformedJsonException -> L1a
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.END_DOCUMENT     // Catch: java.io.IOException -> L13 com.google.gson.stream.MalformedJsonException -> L1a
            if (r0 != r1) goto Lb
            goto L21
        Lb:
            com.google.gson.JsonSyntaxException r0 = new com.google.gson.JsonSyntaxException     // Catch: java.io.IOException -> L13 com.google.gson.stream.MalformedJsonException -> L1a
            java.lang.String r1 = "JSON document was not fully consumed."
            r0.<init>(r1)     // Catch: java.io.IOException -> L13 com.google.gson.stream.MalformedJsonException -> L1a
            throw r0     // Catch: java.io.IOException -> L13 com.google.gson.stream.MalformedJsonException -> L1a
        L13:
            r0 = move-exception
            com.google.gson.JsonIOException r1 = new com.google.gson.JsonIOException
            r1.<init>(r0)
            throw r1
        L1a:
            r0 = move-exception
            com.google.gson.JsonSyntaxException r1 = new com.google.gson.JsonSyntaxException
            r1.<init>(r0)
            throw r1
        L21:
            return
    }

    private static com.google.gson.TypeAdapter<java.util.concurrent.atomic.AtomicLong> atomicLongAdapter(com.google.gson.TypeAdapter<java.lang.Number> r1) {
            com.google.gson.Gson$4 r0 = new com.google.gson.Gson$4
            r0.<init>(r1)
            com.google.gson.TypeAdapter r1 = r0.nullSafe()
            return r1
    }

    private static com.google.gson.TypeAdapter<java.util.concurrent.atomic.AtomicLongArray> atomicLongArrayAdapter(com.google.gson.TypeAdapter<java.lang.Number> r1) {
            com.google.gson.Gson$5 r0 = new com.google.gson.Gson$5
            r0.<init>(r1)
            com.google.gson.TypeAdapter r1 = r0.nullSafe()
            return r1
    }

    public static void checkValidFloatingPoint(double r2) {
            boolean r0 = java.lang.Double.isNaN(r2)
            if (r0 != 0) goto Ld
            boolean r0 = java.lang.Double.isInfinite(r2)
            if (r0 != 0) goto Ld
            return
        Ld:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            java.lang.String r2 = " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method."
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            r0.<init>(r2)
            throw r0
    }

    private com.google.gson.TypeAdapter<java.lang.Number> doubleAdapter(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L5
            com.google.gson.TypeAdapter<java.lang.Number> r0 = com.google.gson.internal.bind.TypeAdapters.DOUBLE
            return r0
        L5:
            com.google.gson.Gson$1 r1 = new com.google.gson.Gson$1
            r1.<init>(r0)
            return r1
    }

    private com.google.gson.TypeAdapter<java.lang.Number> floatAdapter(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L5
            com.google.gson.TypeAdapter<java.lang.Number> r0 = com.google.gson.internal.bind.TypeAdapters.FLOAT
            return r0
        L5:
            com.google.gson.Gson$2 r1 = new com.google.gson.Gson$2
            r1.<init>(r0)
            return r1
    }

    private static com.google.gson.TypeAdapter<java.lang.Number> longAdapter(com.google.gson.LongSerializationPolicy r1) {
            com.google.gson.LongSerializationPolicy r0 = com.google.gson.LongSerializationPolicy.DEFAULT
            if (r1 != r0) goto L7
            com.google.gson.TypeAdapter<java.lang.Number> r1 = com.google.gson.internal.bind.TypeAdapters.LONG
            return r1
        L7:
            com.google.gson.Gson$3 r1 = new com.google.gson.Gson$3
            r1.<init>()
            return r1
    }

    @java.lang.Deprecated
    public com.google.gson.internal.Excluder excluder() {
            r0 = this;
            com.google.gson.internal.Excluder r0 = r0.excluder
            return r0
    }

    public com.google.gson.FieldNamingStrategy fieldNamingStrategy() {
            r0 = this;
            com.google.gson.FieldNamingStrategy r0 = r0.fieldNamingStrategy
            return r0
    }

    public <T> T fromJson(com.google.gson.JsonElement r2, com.google.gson.reflect.TypeToken<T> r3) throws com.google.gson.JsonSyntaxException {
            r1 = this;
            if (r2 != 0) goto L4
            r1 = 0
            return r1
        L4:
            com.google.gson.internal.bind.JsonTreeReader r0 = new com.google.gson.internal.bind.JsonTreeReader
            r0.<init>(r2)
            java.lang.Object r1 = r1.fromJson(r0, r3)
            return r1
    }

    public <T> T fromJson(com.google.gson.JsonElement r2, java.lang.Class<T> r3) throws com.google.gson.JsonSyntaxException {
            r1 = this;
            com.google.gson.reflect.TypeToken r0 = com.google.gson.reflect.TypeToken.get(r3)
            java.lang.Object r1 = r1.fromJson(r2, r0)
            java.lang.Class r2 = com.google.gson.internal.Primitives.wrap(r3)
            java.lang.Object r1 = r2.cast(r1)
            return r1
    }

    public <T> T fromJson(com.google.gson.JsonElement r1, java.lang.reflect.Type r2) throws com.google.gson.JsonSyntaxException {
            r0 = this;
            com.google.gson.reflect.TypeToken r2 = com.google.gson.reflect.TypeToken.get(r2)
            java.lang.Object r0 = r0.fromJson(r1, r2)
            return r0
    }

    public <T> T fromJson(com.google.gson.stream.JsonReader r4, com.google.gson.reflect.TypeToken<T> r5) throws com.google.gson.JsonIOException, com.google.gson.JsonSyntaxException {
            r3 = this;
            java.lang.String r0 = "AssertionError (GSON 2.10.1): "
            boolean r1 = r4.isLenient()
            r2 = 1
            r4.setLenient(r2)
            r4.peek()     // Catch: java.lang.Throwable -> L1a java.lang.AssertionError -> L1c java.io.IOException -> L1e java.lang.IllegalStateException -> L20 java.io.EOFException -> L22
            r2 = 0
            com.google.gson.TypeAdapter r3 = r3.getAdapter(r5)     // Catch: java.lang.Throwable -> L1a java.lang.AssertionError -> L1c java.io.IOException -> L1e java.lang.IllegalStateException -> L20 java.io.EOFException -> L22
            java.lang.Object r3 = r3.read(r4)     // Catch: java.lang.Throwable -> L1a java.lang.AssertionError -> L1c java.io.IOException -> L1e java.lang.IllegalStateException -> L20 java.io.EOFException -> L22
            r4.setLenient(r1)
            return r3
        L1a:
            r3 = move-exception
            goto L53
        L1c:
            r3 = move-exception
            goto L24
        L1e:
            r3 = move-exception
            goto L3a
        L20:
            r3 = move-exception
            goto L40
        L22:
            r3 = move-exception
            goto L46
        L24:
            java.lang.AssertionError r5 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L1a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1a
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r0 = r3.getMessage()     // Catch: java.lang.Throwable -> L1a
            r2.append(r0)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L1a
            r5.<init>(r0, r3)     // Catch: java.lang.Throwable -> L1a
            throw r5     // Catch: java.lang.Throwable -> L1a
        L3a:
            com.google.gson.JsonSyntaxException r5 = new com.google.gson.JsonSyntaxException     // Catch: java.lang.Throwable -> L1a
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L1a
            throw r5     // Catch: java.lang.Throwable -> L1a
        L40:
            com.google.gson.JsonSyntaxException r5 = new com.google.gson.JsonSyntaxException     // Catch: java.lang.Throwable -> L1a
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L1a
            throw r5     // Catch: java.lang.Throwable -> L1a
        L46:
            if (r2 == 0) goto L4d
            r4.setLenient(r1)
            r3 = 0
            return r3
        L4d:
            com.google.gson.JsonSyntaxException r5 = new com.google.gson.JsonSyntaxException     // Catch: java.lang.Throwable -> L1a
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L1a
            throw r5     // Catch: java.lang.Throwable -> L1a
        L53:
            r4.setLenient(r1)
            throw r3
    }

    public <T> T fromJson(com.google.gson.stream.JsonReader r1, java.lang.reflect.Type r2) throws com.google.gson.JsonIOException, com.google.gson.JsonSyntaxException {
            r0 = this;
            com.google.gson.reflect.TypeToken r2 = com.google.gson.reflect.TypeToken.get(r2)
            java.lang.Object r0 = r0.fromJson(r1, r2)
            return r0
    }

    public <T> T fromJson(java.io.Reader r1, com.google.gson.reflect.TypeToken<T> r2) throws com.google.gson.JsonIOException, com.google.gson.JsonSyntaxException {
            r0 = this;
            com.google.gson.stream.JsonReader r1 = r0.newJsonReader(r1)
            java.lang.Object r0 = r0.fromJson(r1, r2)
            assertFullConsumption(r0, r1)
            return r0
    }

    public <T> T fromJson(java.io.Reader r2, java.lang.Class<T> r3) throws com.google.gson.JsonSyntaxException, com.google.gson.JsonIOException {
            r1 = this;
            com.google.gson.reflect.TypeToken r0 = com.google.gson.reflect.TypeToken.get(r3)
            java.lang.Object r1 = r1.fromJson(r2, r0)
            java.lang.Class r2 = com.google.gson.internal.Primitives.wrap(r3)
            java.lang.Object r1 = r2.cast(r1)
            return r1
    }

    public <T> T fromJson(java.io.Reader r1, java.lang.reflect.Type r2) throws com.google.gson.JsonIOException, com.google.gson.JsonSyntaxException {
            r0 = this;
            com.google.gson.reflect.TypeToken r2 = com.google.gson.reflect.TypeToken.get(r2)
            java.lang.Object r0 = r0.fromJson(r1, r2)
            return r0
    }

    public <T> T fromJson(java.lang.String r2, com.google.gson.reflect.TypeToken<T> r3) throws com.google.gson.JsonSyntaxException {
            r1 = this;
            if (r2 != 0) goto L4
            r1 = 0
            return r1
        L4:
            java.io.StringReader r0 = new java.io.StringReader
            r0.<init>(r2)
            java.lang.Object r1 = r1.fromJson(r0, r3)
            return r1
    }

    public <T> T fromJson(java.lang.String r2, java.lang.Class<T> r3) throws com.google.gson.JsonSyntaxException {
            r1 = this;
            com.google.gson.reflect.TypeToken r0 = com.google.gson.reflect.TypeToken.get(r3)
            java.lang.Object r1 = r1.fromJson(r2, r0)
            java.lang.Class r2 = com.google.gson.internal.Primitives.wrap(r3)
            java.lang.Object r1 = r2.cast(r1)
            return r1
    }

    public <T> T fromJson(java.lang.String r1, java.lang.reflect.Type r2) throws com.google.gson.JsonSyntaxException {
            r0 = this;
            com.google.gson.reflect.TypeToken r2 = com.google.gson.reflect.TypeToken.get(r2)
            java.lang.Object r0 = r0.fromJson(r1, r2)
            return r0
    }

    public <T> com.google.gson.TypeAdapter<T> getAdapter(com.google.gson.reflect.TypeToken<T> r7) {
            r6 = this;
            java.lang.String r0 = "type must not be null"
            java.util.Objects.requireNonNull(r7, r0)
            java.util.concurrent.ConcurrentMap<com.google.gson.reflect.TypeToken<?>, com.google.gson.TypeAdapter<?>> r0 = r6.typeTokenCache
            java.lang.Object r0 = r0.get(r7)
            com.google.gson.TypeAdapter r0 = (com.google.gson.TypeAdapter) r0
            if (r0 == 0) goto L10
            return r0
        L10:
            java.lang.ThreadLocal<java.util.Map<com.google.gson.reflect.TypeToken<?>, com.google.gson.TypeAdapter<?>>> r0 = r6.threadLocalAdapterResults
            java.lang.Object r0 = r0.get()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L26
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.ThreadLocal<java.util.Map<com.google.gson.reflect.TypeToken<?>, com.google.gson.TypeAdapter<?>>> r1 = r6.threadLocalAdapterResults
            r1.set(r0)
            r1 = 1
            goto L30
        L26:
            java.lang.Object r1 = r0.get(r7)
            com.google.gson.TypeAdapter r1 = (com.google.gson.TypeAdapter) r1
            if (r1 == 0) goto L2f
            return r1
        L2f:
            r1 = 0
        L30:
            com.google.gson.Gson$FutureTypeAdapter r2 = new com.google.gson.Gson$FutureTypeAdapter     // Catch: java.lang.Throwable -> L58
            r2.<init>()     // Catch: java.lang.Throwable -> L58
            r0.put(r7, r2)     // Catch: java.lang.Throwable -> L58
            java.util.List<com.google.gson.TypeAdapterFactory> r3 = r6.factories     // Catch: java.lang.Throwable -> L58
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L58
            r4 = 0
        L3f:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto L5a
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L58
            com.google.gson.TypeAdapterFactory r4 = (com.google.gson.TypeAdapterFactory) r4     // Catch: java.lang.Throwable -> L58
            com.google.gson.TypeAdapter r4 = r4.create(r6, r7)     // Catch: java.lang.Throwable -> L58
            if (r4 == 0) goto L3f
            r2.setDelegate(r4)     // Catch: java.lang.Throwable -> L58
            r0.put(r7, r4)     // Catch: java.lang.Throwable -> L58
            goto L5a
        L58:
            r7 = move-exception
            goto L7f
        L5a:
            if (r1 == 0) goto L61
            java.lang.ThreadLocal<java.util.Map<com.google.gson.reflect.TypeToken<?>, com.google.gson.TypeAdapter<?>>> r2 = r6.threadLocalAdapterResults
            r2.remove()
        L61:
            if (r4 == 0) goto L6b
            if (r1 == 0) goto L6a
            java.util.concurrent.ConcurrentMap<com.google.gson.reflect.TypeToken<?>, com.google.gson.TypeAdapter<?>> r6 = r6.typeTokenCache
            r6.putAll(r0)
        L6a:
            return r4
        L6b:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GSON (2.10.1) cannot handle "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r6.<init>(r7)
            throw r6
        L7f:
            if (r1 == 0) goto L86
            java.lang.ThreadLocal<java.util.Map<com.google.gson.reflect.TypeToken<?>, com.google.gson.TypeAdapter<?>>> r6 = r6.threadLocalAdapterResults
            r6.remove()
        L86:
            throw r7
    }

    public <T> com.google.gson.TypeAdapter<T> getAdapter(java.lang.Class<T> r1) {
            r0 = this;
            com.google.gson.reflect.TypeToken r1 = com.google.gson.reflect.TypeToken.get(r1)
            com.google.gson.TypeAdapter r0 = r0.getAdapter(r1)
            return r0
    }

    public <T> com.google.gson.TypeAdapter<T> getDelegateAdapter(com.google.gson.TypeAdapterFactory r4, com.google.gson.reflect.TypeToken<T> r5) {
            r3 = this;
            java.util.List<com.google.gson.TypeAdapterFactory> r0 = r3.factories
            boolean r0 = r0.contains(r4)
            if (r0 != 0) goto La
            com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory r4 = r3.jsonAdapterFactory
        La:
            java.util.List<com.google.gson.TypeAdapterFactory> r0 = r3.factories
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L11:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2a
            java.lang.Object r2 = r0.next()
            com.google.gson.TypeAdapterFactory r2 = (com.google.gson.TypeAdapterFactory) r2
            if (r1 != 0) goto L23
            if (r2 != r4) goto L11
            r1 = 1
            goto L11
        L23:
            com.google.gson.TypeAdapter r2 = r2.create(r3, r5)
            if (r2 == 0) goto L11
            return r2
        L2a:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "GSON cannot serialize "
            r4.<init>(r0)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public boolean htmlSafe() {
            r0 = this;
            boolean r0 = r0.htmlSafe
            return r0
    }

    public com.google.gson.GsonBuilder newBuilder() {
            r1 = this;
            com.google.gson.GsonBuilder r0 = new com.google.gson.GsonBuilder
            r0.<init>(r1)
            return r0
    }

    public com.google.gson.stream.JsonReader newJsonReader(java.io.Reader r2) {
            r1 = this;
            com.google.gson.stream.JsonReader r0 = new com.google.gson.stream.JsonReader
            r0.<init>(r2)
            boolean r1 = r1.lenient
            r0.setLenient(r1)
            return r0
    }

    public com.google.gson.stream.JsonWriter newJsonWriter(java.io.Writer r2) throws java.io.IOException {
            r1 = this;
            boolean r0 = r1.generateNonExecutableJson
            if (r0 == 0) goto L9
            java.lang.String r0 = ")]}'\n"
            r2.write(r0)
        L9:
            com.google.gson.stream.JsonWriter r0 = new com.google.gson.stream.JsonWriter
            r0.<init>(r2)
            boolean r2 = r1.prettyPrinting
            if (r2 == 0) goto L17
            java.lang.String r2 = "  "
            r0.setIndent(r2)
        L17:
            boolean r2 = r1.htmlSafe
            r0.setHtmlSafe(r2)
            boolean r2 = r1.lenient
            r0.setLenient(r2)
            boolean r1 = r1.serializeNulls
            r0.setSerializeNulls(r1)
            return r0
    }

    public boolean serializeNulls() {
            r0 = this;
            boolean r0 = r0.serializeNulls
            return r0
    }

    public java.lang.String toJson(com.google.gson.JsonElement r2) {
            r1 = this;
            java.io.StringWriter r0 = new java.io.StringWriter
            r0.<init>()
            r1.toJson(r2, r0)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public java.lang.String toJson(java.lang.Object r2) {
            r1 = this;
            if (r2 != 0) goto L9
            com.google.gson.JsonNull r2 = com.google.gson.JsonNull.INSTANCE
            java.lang.String r1 = r1.toJson(r2)
            return r1
        L9:
            java.lang.Class r0 = r2.getClass()
            java.lang.String r1 = r1.toJson(r2, r0)
            return r1
    }

    public java.lang.String toJson(java.lang.Object r2, java.lang.reflect.Type r3) {
            r1 = this;
            java.io.StringWriter r0 = new java.io.StringWriter
            r0.<init>()
            r1.toJson(r2, r3, r0)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public void toJson(com.google.gson.JsonElement r6, com.google.gson.stream.JsonWriter r7) throws com.google.gson.JsonIOException {
            r5 = this;
            java.lang.String r0 = "AssertionError (GSON 2.10.1): "
            boolean r1 = r7.isLenient()
            r2 = 1
            r7.setLenient(r2)
            boolean r2 = r7.isHtmlSafe()
            boolean r3 = r5.htmlSafe
            r7.setHtmlSafe(r3)
            boolean r3 = r7.getSerializeNulls()
            boolean r5 = r5.serializeNulls
            r7.setSerializeNulls(r5)
            com.google.gson.internal.Streams.write(r6, r7)     // Catch: java.lang.Throwable -> L29 java.lang.AssertionError -> L2b java.io.IOException -> L42
            r7.setLenient(r1)
            r7.setHtmlSafe(r2)
            r7.setSerializeNulls(r3)
            return
        L29:
            r5 = move-exception
            goto L49
        L2b:
            r5 = move-exception
            java.lang.AssertionError r6 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L29
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L29
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.String r0 = r5.getMessage()     // Catch: java.lang.Throwable -> L29
            r4.append(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L29
            r6.<init>(r0, r5)     // Catch: java.lang.Throwable -> L29
            throw r6     // Catch: java.lang.Throwable -> L29
        L42:
            r5 = move-exception
            com.google.gson.JsonIOException r6 = new com.google.gson.JsonIOException     // Catch: java.lang.Throwable -> L29
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L29
            throw r6     // Catch: java.lang.Throwable -> L29
        L49:
            r7.setLenient(r1)
            r7.setHtmlSafe(r2)
            r7.setSerializeNulls(r3)
            throw r5
    }

    public void toJson(com.google.gson.JsonElement r1, java.lang.Appendable r2) throws com.google.gson.JsonIOException {
            r0 = this;
            java.io.Writer r2 = com.google.gson.internal.Streams.writerForAppendable(r2)     // Catch: java.io.IOException -> Lc
            com.google.gson.stream.JsonWriter r2 = r0.newJsonWriter(r2)     // Catch: java.io.IOException -> Lc
            r0.toJson(r1, r2)     // Catch: java.io.IOException -> Lc
            return
        Lc:
            r0 = move-exception
            com.google.gson.JsonIOException r1 = new com.google.gson.JsonIOException
            r1.<init>(r0)
            throw r1
    }

    public void toJson(java.lang.Object r2, java.lang.Appendable r3) throws com.google.gson.JsonIOException {
            r1 = this;
            if (r2 == 0) goto La
            java.lang.Class r0 = r2.getClass()
            r1.toJson(r2, r0, r3)
            return
        La:
            com.google.gson.JsonNull r2 = com.google.gson.JsonNull.INSTANCE
            r1.toJson(r2, r3)
            return
    }

    public void toJson(java.lang.Object r5, java.lang.reflect.Type r6, com.google.gson.stream.JsonWriter r7) throws com.google.gson.JsonIOException {
            r4 = this;
            java.lang.String r0 = "AssertionError (GSON 2.10.1): "
            com.google.gson.reflect.TypeToken r6 = com.google.gson.reflect.TypeToken.get(r6)
            com.google.gson.TypeAdapter r6 = r4.getAdapter(r6)
            boolean r1 = r7.isLenient()
            r2 = 1
            r7.setLenient(r2)
            boolean r2 = r7.isHtmlSafe()
            boolean r3 = r4.htmlSafe
            r7.setHtmlSafe(r3)
            boolean r3 = r7.getSerializeNulls()
            boolean r4 = r4.serializeNulls
            r7.setSerializeNulls(r4)
            r6.write(r7, r5)     // Catch: java.lang.Throwable -> L31 java.lang.AssertionError -> L33 java.io.IOException -> L4a
            r7.setLenient(r1)
            r7.setHtmlSafe(r2)
            r7.setSerializeNulls(r3)
            return
        L31:
            r4 = move-exception
            goto L51
        L33:
            r4 = move-exception
            java.lang.AssertionError r5 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L31
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L31
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L31
            java.lang.String r0 = r4.getMessage()     // Catch: java.lang.Throwable -> L31
            r6.append(r0)     // Catch: java.lang.Throwable -> L31
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L31
            r5.<init>(r6, r4)     // Catch: java.lang.Throwable -> L31
            throw r5     // Catch: java.lang.Throwable -> L31
        L4a:
            r4 = move-exception
            com.google.gson.JsonIOException r5 = new com.google.gson.JsonIOException     // Catch: java.lang.Throwable -> L31
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L31
            throw r5     // Catch: java.lang.Throwable -> L31
        L51:
            r7.setLenient(r1)
            r7.setHtmlSafe(r2)
            r7.setSerializeNulls(r3)
            throw r4
    }

    public void toJson(java.lang.Object r1, java.lang.reflect.Type r2, java.lang.Appendable r3) throws com.google.gson.JsonIOException {
            r0 = this;
            java.io.Writer r3 = com.google.gson.internal.Streams.writerForAppendable(r3)     // Catch: java.io.IOException -> Lc
            com.google.gson.stream.JsonWriter r3 = r0.newJsonWriter(r3)     // Catch: java.io.IOException -> Lc
            r0.toJson(r1, r2, r3)     // Catch: java.io.IOException -> Lc
            return
        Lc:
            r0 = move-exception
            com.google.gson.JsonIOException r1 = new com.google.gson.JsonIOException
            r1.<init>(r0)
            throw r1
    }

    public com.google.gson.JsonElement toJsonTree(java.lang.Object r2) {
            r1 = this;
            if (r2 != 0) goto L5
            com.google.gson.JsonNull r1 = com.google.gson.JsonNull.INSTANCE
            return r1
        L5:
            java.lang.Class r0 = r2.getClass()
            com.google.gson.JsonElement r1 = r1.toJsonTree(r2, r0)
            return r1
    }

    public com.google.gson.JsonElement toJsonTree(java.lang.Object r2, java.lang.reflect.Type r3) {
            r1 = this;
            com.google.gson.internal.bind.JsonTreeWriter r0 = new com.google.gson.internal.bind.JsonTreeWriter
            r0.<init>()
            r1.toJson(r2, r3, r0)
            com.google.gson.JsonElement r1 = r0.get()
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "{serializeNulls:"
            r0.<init>(r1)
            boolean r1 = r2.serializeNulls
            r0.append(r1)
            java.lang.String r1 = ",factories:"
            r0.append(r1)
            java.util.List<com.google.gson.TypeAdapterFactory> r1 = r2.factories
            r0.append(r1)
            java.lang.String r1 = ",instanceCreators:"
            r0.append(r1)
            com.google.gson.internal.ConstructorConstructor r2 = r2.constructorConstructor
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
