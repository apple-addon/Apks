package com.google.gson.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Excluder implements com.google.gson.TypeAdapterFactory, java.lang.Cloneable {
    public static final com.google.gson.internal.Excluder DEFAULT = null;
    private static final double IGNORE_VERSIONS = -1.0d;
    private java.util.List<com.google.gson.ExclusionStrategy> deserializationStrategies;
    private int modifiers;
    private boolean requireExpose;
    private java.util.List<com.google.gson.ExclusionStrategy> serializationStrategies;
    private boolean serializeInnerClasses;
    private double version;


    static {
            com.google.gson.internal.Excluder r0 = new com.google.gson.internal.Excluder
            r0.<init>()
            com.google.gson.internal.Excluder.DEFAULT = r0
            return
    }

    public Excluder() {
            r2 = this;
            r2.<init>()
            r0 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            r2.version = r0
            r0 = 136(0x88, float:1.9E-43)
            r2.modifiers = r0
            r0 = 1
            r2.serializeInnerClasses = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r2.serializationStrategies = r0
            r2.deserializationStrategies = r0
            return
    }

    private boolean excludeClassChecks(java.lang.Class<?> r5) {
            r4 = this;
            double r0 = r4.version
            r2 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto L20
            java.lang.Class<com.google.gson.annotations.Since> r0 = com.google.gson.annotations.Since.class
            java.lang.annotation.Annotation r0 = r5.getAnnotation(r0)
            com.google.gson.annotations.Since r0 = (com.google.gson.annotations.Since) r0
            java.lang.Class<com.google.gson.annotations.Until> r2 = com.google.gson.annotations.Until.class
            java.lang.annotation.Annotation r2 = r5.getAnnotation(r2)
            com.google.gson.annotations.Until r2 = (com.google.gson.annotations.Until) r2
            boolean r0 = r4.isValidVersion(r0, r2)
            if (r0 != 0) goto L20
            return r1
        L20:
            boolean r0 = r4.serializeInnerClasses
            if (r0 != 0) goto L2b
            boolean r0 = r4.isInnerClass(r5)
            if (r0 == 0) goto L2b
            return r1
        L2b:
            boolean r4 = r4.isAnonymousOrNonStaticLocal(r5)
            return r4
    }

    private boolean excludeClassInStrategy(java.lang.Class<?> r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto L5
            java.util.List<com.google.gson.ExclusionStrategy> r0 = r0.serializationStrategies
            goto L7
        L5:
            java.util.List<com.google.gson.ExclusionStrategy> r0 = r0.deserializationStrategies
        L7:
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1f
            java.lang.Object r2 = r0.next()
            com.google.gson.ExclusionStrategy r2 = (com.google.gson.ExclusionStrategy) r2
            boolean r2 = r2.shouldSkipClass(r1)
            if (r2 == 0) goto Lb
            r0 = 1
            return r0
        L1f:
            r0 = 0
            return r0
    }

    private boolean isAnonymousOrNonStaticLocal(java.lang.Class<?> r2) {
            r1 = this;
            java.lang.Class<java.lang.Enum> r0 = java.lang.Enum.class
            boolean r0 = r0.isAssignableFrom(r2)
            if (r0 != 0) goto L1c
            boolean r1 = r1.isStatic(r2)
            if (r1 != 0) goto L1c
            boolean r1 = r2.isAnonymousClass()
            if (r1 != 0) goto L1a
            boolean r1 = r2.isLocalClass()
            if (r1 == 0) goto L1c
        L1a:
            r1 = 1
            return r1
        L1c:
            r1 = 0
            return r1
    }

    private boolean isInnerClass(java.lang.Class<?> r2) {
            r1 = this;
            boolean r0 = r2.isMemberClass()
            if (r0 == 0) goto Le
            boolean r1 = r1.isStatic(r2)
            if (r1 != 0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    private boolean isStatic(java.lang.Class<?> r1) {
            r0 = this;
            int r0 = r1.getModifiers()
            r0 = r0 & 8
            if (r0 == 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    private boolean isValidSince(com.google.gson.annotations.Since r4) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L10
            double r1 = r4.value()
            double r3 = r3.version
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 < 0) goto Le
            return r0
        Le:
            r3 = 0
            return r3
        L10:
            return r0
    }

    private boolean isValidUntil(com.google.gson.annotations.Until r4) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L10
            double r1 = r4.value()
            double r3 = r3.version
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 >= 0) goto Le
            return r0
        Le:
            r3 = 0
            return r3
        L10:
            return r0
    }

    private boolean isValidVersion(com.google.gson.annotations.Since r1, com.google.gson.annotations.Until r2) {
            r0 = this;
            boolean r1 = r0.isValidSince(r1)
            if (r1 == 0) goto Le
            boolean r0 = r0.isValidUntil(r2)
            if (r0 == 0) goto Le
            r0 = 1
            return r0
        Le:
            r0 = 0
            return r0
    }

    public com.google.gson.internal.Excluder clone() {
            r1 = this;
            java.lang.Object r1 = super.clone()     // Catch: java.lang.CloneNotSupportedException -> L7
            com.google.gson.internal.Excluder r1 = (com.google.gson.internal.Excluder) r1     // Catch: java.lang.CloneNotSupportedException -> L7
            return r1
        L7:
            r1 = move-exception
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>(r1)
            throw r0
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m539clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            com.google.gson.internal.Excluder r0 = r0.clone()
            return r0
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson r12, com.google.gson.reflect.TypeToken<T> r13) {
            r11 = this;
            java.lang.Class r0 = r13.getRawType()
            boolean r1 = r11.excludeClassChecks(r0)
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L15
            boolean r4 = r11.excludeClassInStrategy(r0, r3)
            if (r4 == 0) goto L13
            goto L15
        L13:
            r8 = r2
            goto L16
        L15:
            r8 = r3
        L16:
            if (r1 != 0) goto L21
            boolean r0 = r11.excludeClassInStrategy(r0, r2)
            if (r0 == 0) goto L1f
            goto L21
        L1f:
            r7 = r2
            goto L22
        L21:
            r7 = r3
        L22:
            if (r8 != 0) goto L28
            if (r7 != 0) goto L28
            r11 = 0
            return r11
        L28:
            com.google.gson.internal.Excluder$1 r5 = new com.google.gson.internal.Excluder$1
            r6 = r11
            r9 = r12
            r10 = r13
            r5.<init>(r6, r7, r8, r9, r10)
            return r5
    }

    public com.google.gson.internal.Excluder disableInnerClassSerialization() {
            r1 = this;
            com.google.gson.internal.Excluder r1 = r1.clone()
            r0 = 0
            r1.serializeInnerClasses = r0
            return r1
    }

    public boolean excludeClass(java.lang.Class<?> r2, boolean r3) {
            r1 = this;
            boolean r0 = r1.excludeClassChecks(r2)
            if (r0 != 0) goto Lf
            boolean r1 = r1.excludeClassInStrategy(r2, r3)
            if (r1 == 0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public boolean excludeField(java.lang.reflect.Field r7, boolean r8) {
            r6 = this;
            int r0 = r6.modifiers
            int r1 = r7.getModifiers()
            r0 = r0 & r1
            r1 = 1
            if (r0 == 0) goto Lb
            return r1
        Lb:
            double r2 = r6.version
            r4 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L2a
            java.lang.Class<com.google.gson.annotations.Since> r0 = com.google.gson.annotations.Since.class
            java.lang.annotation.Annotation r0 = r7.getAnnotation(r0)
            com.google.gson.annotations.Since r0 = (com.google.gson.annotations.Since) r0
            java.lang.Class<com.google.gson.annotations.Until> r2 = com.google.gson.annotations.Until.class
            java.lang.annotation.Annotation r2 = r7.getAnnotation(r2)
            com.google.gson.annotations.Until r2 = (com.google.gson.annotations.Until) r2
            boolean r0 = r6.isValidVersion(r0, r2)
            if (r0 != 0) goto L2a
            return r1
        L2a:
            boolean r0 = r7.isSynthetic()
            if (r0 == 0) goto L31
            return r1
        L31:
            boolean r0 = r6.requireExpose
            if (r0 == 0) goto L4f
            java.lang.Class<com.google.gson.annotations.Expose> r0 = com.google.gson.annotations.Expose.class
            java.lang.annotation.Annotation r0 = r7.getAnnotation(r0)
            com.google.gson.annotations.Expose r0 = (com.google.gson.annotations.Expose) r0
            if (r0 == 0) goto L4e
            if (r8 == 0) goto L48
            boolean r0 = r0.serialize()
            if (r0 != 0) goto L4f
            goto L4e
        L48:
            boolean r0 = r0.deserialize()
            if (r0 != 0) goto L4f
        L4e:
            return r1
        L4f:
            boolean r0 = r6.serializeInnerClasses
            if (r0 != 0) goto L5e
            java.lang.Class r0 = r7.getType()
            boolean r0 = r6.isInnerClass(r0)
            if (r0 == 0) goto L5e
            return r1
        L5e:
            java.lang.Class r0 = r7.getType()
            boolean r0 = r6.isAnonymousOrNonStaticLocal(r0)
            if (r0 == 0) goto L69
            return r1
        L69:
            if (r8 == 0) goto L6e
            java.util.List<com.google.gson.ExclusionStrategy> r6 = r6.serializationStrategies
            goto L70
        L6e:
            java.util.List<com.google.gson.ExclusionStrategy> r6 = r6.deserializationStrategies
        L70:
            boolean r8 = r6.isEmpty()
            if (r8 != 0) goto L92
            com.google.gson.FieldAttributes r8 = new com.google.gson.FieldAttributes
            r8.<init>(r7)
            java.util.Iterator r6 = r6.iterator()
        L7f:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L92
            java.lang.Object r7 = r6.next()
            com.google.gson.ExclusionStrategy r7 = (com.google.gson.ExclusionStrategy) r7
            boolean r7 = r7.shouldSkipField(r8)
            if (r7 == 0) goto L7f
            return r1
        L92:
            r6 = 0
            return r6
    }

    public com.google.gson.internal.Excluder excludeFieldsWithoutExposeAnnotation() {
            r1 = this;
            com.google.gson.internal.Excluder r1 = r1.clone()
            r0 = 1
            r1.requireExpose = r0
            return r1
    }

    public com.google.gson.internal.Excluder withExclusionStrategy(com.google.gson.ExclusionStrategy r3, boolean r4, boolean r5) {
            r2 = this;
            com.google.gson.internal.Excluder r0 = r2.clone()
            if (r4 == 0) goto L12
            java.util.ArrayList r4 = new java.util.ArrayList
            java.util.List<com.google.gson.ExclusionStrategy> r1 = r2.serializationStrategies
            r4.<init>(r1)
            r0.serializationStrategies = r4
            r4.add(r3)
        L12:
            if (r5 == 0) goto L20
            java.util.ArrayList r4 = new java.util.ArrayList
            java.util.List<com.google.gson.ExclusionStrategy> r2 = r2.deserializationStrategies
            r4.<init>(r2)
            r0.deserializationStrategies = r4
            r4.add(r3)
        L20:
            return r0
    }

    public com.google.gson.internal.Excluder withModifiers(int... r5) {
            r4 = this;
            com.google.gson.internal.Excluder r4 = r4.clone()
            r0 = 0
            r4.modifiers = r0
            int r1 = r5.length
        L8:
            if (r0 >= r1) goto L14
            r2 = r5[r0]
            int r3 = r4.modifiers
            r2 = r2 | r3
            r4.modifiers = r2
            int r0 = r0 + 1
            goto L8
        L14:
            return r4
    }

    public com.google.gson.internal.Excluder withVersion(double r1) {
            r0 = this;
            com.google.gson.internal.Excluder r0 = r0.clone()
            r0.version = r1
            return r0
    }
}
